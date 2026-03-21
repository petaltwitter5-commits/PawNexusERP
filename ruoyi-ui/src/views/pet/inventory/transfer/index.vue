<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="88px">
      <el-form-item label="调拨单号" prop="transferNo">
        <el-input v-model="queryParams.transferNo" placeholder="请输入调拨单号" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="调出仓" prop="outWarehouseName">
        <el-input v-model="queryParams.outWarehouseName" placeholder="请输入调出仓" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="调入仓" prop="inWarehouseName">
        <el-input v-model="queryParams.inWarehouseName" placeholder="请输入调入仓" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="单据状态" prop="status">
        <el-select v-model="queryParams.status" clearable placeholder="请选择单据状态" style="width: 150px">
          <el-option v-for="item in statusOptions" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="审批状态" prop="approvalStatus">
        <el-select v-model="queryParams.approvalStatus" clearable placeholder="请选择审批状态" style="width: 150px">
          <el-option v-for="item in approvalOptions" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="调拨日期">
        <el-date-picker
          v-model="daterangeTransferDate"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
<!--        问题在此 按钮无效，问题100号：已修复-->
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['pet:transfer:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['pet:transfer:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['pet:transfer:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['pet:transfer:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="transferList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="调拨单ID" align="center" prop="transferId" width="100" />
      <el-table-column label="调拨单号" align="center" prop="transferNo" width="180" />
      <el-table-column label="调出仓" align="center" prop="outWarehouseName" width="140" />
      <el-table-column label="调入仓" align="center" prop="inWarehouseName" width="140" />
      <el-table-column label="调拨日期" align="center" prop="transferDate" width="120">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.transferDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="合计数量" align="center" prop="totalQty" width="110" />
      <el-table-column label="合计金额" align="center" prop="totalAmount" width="120" />
      <el-table-column label="单据状态" align="center" prop="status" width="110">
        <template slot-scope="scope">
          <el-tag size="mini" :type="statusTagType(scope.row.status)">{{ getOptionLabel(statusOptions, scope.row.status) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="审批状态" align="center" prop="approvalStatus" width="110">
        <template slot-scope="scope">
          <el-tag size="mini" :type="approvalTagType(scope.row.approvalStatus)">{{ getOptionLabel(approvalOptions, scope.row.approvalStatus) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="审核时间" align="center" prop="reviewTime" width="180">
        <template slot-scope="scope">
          <span>{{ scope.row.reviewTime ? parseTime(scope.row.reviewTime) : '-' }}</span>
        </template>
      </el-table-column>
      <el-table-column label="调出时间" align="center" prop="outboundTime" width="180">
        <template slot-scope="scope">
          <span>{{ scope.row.outboundTime ? parseTime(scope.row.outboundTime) : '-' }}</span>
        </template>
      </el-table-column>
      <el-table-column label="调入时间" align="center" prop="inboundTime" width="180">
        <template slot-scope="scope">
          <span>{{ scope.row.inboundTime ? parseTime(scope.row.inboundTime) : '-' }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="340">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-view" @click="handleDetail(scope.row)" v-hasPermi="['pet:transfer:query']">详情</el-button>
          <el-button v-if="canEdit(scope.row)" size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['pet:transfer:edit']">修改</el-button>
          <el-button v-if="canApprove(scope.row)" size="mini" type="text" icon="el-icon-finished" @click="handleApprove(scope.row)" v-hasPermi="['pet:transfer:approve']">审核</el-button>
          <el-button v-if="canOutbound(scope.row)" size="mini" type="text" icon="el-icon-upload2" @click="handleOutbound(scope.row)" v-hasPermi="['pet:transfer:outbound']">调出</el-button>
          <el-button v-if="canInbound(scope.row)" size="mini" type="text" icon="el-icon-download" @click="handleInbound(scope.row)" v-hasPermi="['pet:transfer:inbound']">调入</el-button>
          <el-button v-if="canEdit(scope.row)" size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['pet:transfer:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total > 0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <el-dialog :title="title" :visible.sync="open" width="1380px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="92px">
        <el-row :gutter="16">
          <el-col :span="8">
            <el-form-item label="调拨单号" prop="transferNo">
              <el-input v-model="form.transferNo" disabled placeholder="保存后自动生成或可手工填写" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="调出仓" prop="outWarehouseId">
              <el-select v-model="form.outWarehouseId" :disabled="formReadonly" filterable placeholder="请选择调出仓" style="width: 100%" @change="handleOutWarehouseChange">
                <el-option v-for="item in warehouseOptions" :key="item.warehouseId" :label="item.warehouseName" :value="item.warehouseId" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="调入仓" prop="inWarehouseId">
              <el-select v-model="form.inWarehouseId" :disabled="formReadonly" filterable placeholder="请选择调入仓" style="width: 100%">
                <el-option v-for="item in warehouseOptions" :key="item.warehouseId" :label="item.warehouseName" :value="item.warehouseId" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="调拨日期" prop="transferDate">
              <el-date-picker
                v-model="form.transferDate"
                :disabled="formReadonly"
                type="date"
                value-format="yyyy-MM-dd"
                placeholder="请选择调拨日期"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="审核人">
              <el-input v-model="form.reviewByName" disabled placeholder="审核后自动带出" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="审核时间">
              <el-input :value="form.reviewTime ? parseTime(form.reviewTime) : ''" disabled placeholder="审核后自动带出" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" :disabled="formReadonly" type="textarea" :rows="2" placeholder="请输入备注" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-divider content-position="center">调拨明细</el-divider>
        <div v-if="!formReadonly" class="item-toolbar">
          <el-button size="mini" type="primary" plain icon="el-icon-plus" @click="addItemRow">添加商品</el-button>
          <el-button size="mini" icon="el-icon-delete" @click="clearItems">清空明细</el-button>
        </div>
        <el-table :data="form.itemList" border size="mini">
          <el-table-column label="序号" align="center" width="60">
            <template slot-scope="scope">
              <span>{{ scope.row.lineNo || scope.$index + 1 }}</span>
            </template>
          </el-table-column>
          <el-table-column label="商品名称" min-width="220">
            <template slot-scope="scope">
              <el-select
                v-if="!formReadonly"
                v-model="scope.row.productId"
                filterable
                placeholder="请选择商品"
                style="width: 100%"
                @change="handleProductChange($event, scope.row)"
              >
                <el-option v-for="item in selectableProductOptions" :key="item.productId" :label="productOptionLabel(item)" :value="item.productId" />
              </el-select>
              <span v-else>{{ scope.row.productName || '-' }}</span>
            </template>
          </el-table-column>
          <el-table-column label="商品编码" prop="productCode" min-width="140" />
          <el-table-column label="规格" prop="specModel" min-width="120" :show-overflow-tooltip="true" />
          <el-table-column label="单位" prop="unit" width="70" />
          <el-table-column label="可用库存" width="110">
            <template slot-scope="scope">
              <span>{{ formatAmount(scope.row.availableQty, 3) }}</span>
            </template>
          </el-table-column>
          <el-table-column label="调拨数量" width="150">
            <template slot-scope="scope">
              <el-input-number
                v-model="scope.row.qty"
                :disabled="formReadonly"
                :min="0.001"
                :precision="3"
                controls-position="right"
                style="width: 100%"
                @change="recalculateForm"
              />
            </template>
          </el-table-column>
          <el-table-column label="单位成本" width="110">
            <template slot-scope="scope">
              <span>{{ formatAmount(scope.row.unitPrice) }}</span>
            </template>
          </el-table-column>
          <el-table-column label="行金额" width="110">
            <template slot-scope="scope">
              <span>{{ formatAmount(scope.row.lineAmount) }}</span>
            </template>
          </el-table-column>
          <el-table-column label="备注" min-width="160">
            <template slot-scope="scope">
              <el-input v-model="scope.row.remark" :disabled="formReadonly" placeholder="明细备注" />
            </template>
          </el-table-column>
          <el-table-column v-if="!formReadonly" label="操作" align="center" width="90">
            <template slot-scope="scope">
              <el-button size="mini" type="text" icon="el-icon-delete" @click="removeItemRow(scope.$index)">删除</el-button>
            </template>
          </el-table-column>
        </el-table>

        <div class="order-summary">
          <div>调出仓：{{ form.outWarehouseName || transferWarehouseName(form.outWarehouseId) || "-" }}</div>
          <div>调入仓：{{ form.inWarehouseName || transferWarehouseName(form.inWarehouseId) || "-" }}</div>
          <div>合计数量：{{ formatAmount(form.totalQty, 3) }}</div>
          <div>合计金额：{{ formatAmount(form.totalAmount) }}</div>
          <div v-if="form.status">单据状态：{{ getOptionLabel(statusOptions, form.status) }}</div>
          <div v-if="form.approvalStatus">审批状态：{{ getOptionLabel(approvalOptions, form.approvalStatus) }}</div>
        </div>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button v-if="!formReadonly" type="primary" @click="submitForm">保 存</el-button>
        <el-button @click="cancel">{{ formReadonly ? '关 闭' : '取 消' }}</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listTransfer, getTransfer, delTransfer, addTransfer, updateTransfer, approveTransfer, outboundTransfer, inboundTransfer } from "@/api/pet/transfer"
import { listWarehouse } from "@/api/pet/warehouse"
import { listProduct } from "@/api/pet/product"
import { listStock } from "@/api/pet/stock"
import { getPositiveQuantityError, hasNonNegativeNumber, normalizeFixedNumber } from "@/utils/petFormNumber"

export default {
  name: "PetInventoryTransfer",
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      transferList: [],
      warehouseOptions: [],
      productOptions: [],
      stockOptions: [],
      stockMap: {},
      daterangeTransferDate: [],
      title: "",
      open: false,
      formReadonly: false,
      statusOptions: [
        { value: "draft", label: "草稿" },
        { value: "approved", label: "已审核" },
        { value: "outbound", label: "已调出" },
        { value: "completed", label: "已完成" }
      ],
      approvalOptions: [
        { value: "draft", label: "未审核" },
        { value: "approved", label: "已审核" }
      ],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        transferNo: undefined,
        outWarehouseName: undefined,
        inWarehouseName: undefined,
        status: undefined,
        approvalStatus: undefined
      },
      form: {},
      rules: {
        outWarehouseId: [
          { required: true, message: "调出仓不能为空", trigger: "change" }
        ],
        inWarehouseId: [
          { required: true, message: "调入仓不能为空", trigger: "change" }
        ],
        transferDate: [
          { required: true, message: "调拨日期不能为空", trigger: "change" }
        ]
      }
    }
  },
  computed: {
    selectableProductOptions() {
      const map = {}
      const baseList = this.form.outWarehouseId ? this.stockOptions.map(item => this.findProduct(item.productId)).filter(Boolean) : this.productOptions
      baseList.forEach(item => {
        map[item.productId] = item
      })
      ;(this.form.itemList || []).forEach(row => {
        const product = this.findProduct(row.productId)
        if (product) {
          map[product.productId] = product
        }
      })
      return Object.values(map)
    }
  },
  created() {
    this.loadWarehouses()
    this.loadProducts()
    this.getList()
  },
  methods: {
    loadWarehouses() {
      listWarehouse({ pageNum: 1, pageSize: 1000, status: "0" }).then(response => {
        this.warehouseOptions = response.rows || []
      })
    },
    loadProducts() {
      listProduct({ pageNum: 1, pageSize: 1000, status: "0" }).then(response => {
        this.productOptions = response.rows || []
      })
    },
    loadWarehouseStocks(warehouseId) {
      if (!warehouseId) {
        this.stockOptions = []
        this.stockMap = {}
        this.syncItemSnapshots()
        return Promise.resolve()
      }
      return listStock({ pageNum: 1, pageSize: 1000, warehouseId }).then(response => {
        const rows = response.rows || []
        const stockMap = {}
        rows.forEach(item => {
          stockMap[item.productId] = item
        })
        this.stockOptions = rows
        this.stockMap = stockMap
        this.syncItemSnapshots()
      })
    },
    getList() {
      this.loading = true
      listTransfer(this.addDateRange(this.queryParams, this.daterangeTransferDate, "TransferDate")).then(response => {
        this.transferList = response.rows || []
        this.total = response.total || 0
        this.loading = false
      }).catch(() => {
        this.loading = false
      })
    },
    cancel() {
      this.open = false
      this.reset()
    },
    reset() {
      this.form = {
        transferId: undefined,
        transferNo: undefined,
        outWarehouseId: undefined,
        outWarehouseName: undefined,
        inWarehouseId: undefined,
        inWarehouseName: undefined,
        transferDate: this.parseTime(new Date(), '{y}-{m}-{d}'),
        status: "draft",
        approvalStatus: "draft",
        totalQty: 0,
        totalAmount: 0,
        reviewById: undefined,
        reviewByName: undefined,
        reviewTime: undefined,
        remark: undefined,
        itemList: []
      }
      this.formReadonly = false
      this.stockOptions = []
      this.stockMap = {}
      this.resetForm("form")
    },
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    resetQuery() {
      this.daterangeTransferDate = []
      this.resetForm("queryForm")
      this.handleQuery()
    },
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.transferId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "新增库存调拨单"
    },
    handleDetail(row) {
      this.openForm(row.transferId, "库存调拨单详情", true)
    },
    handleUpdate(row) {
      const transferId = row && row.transferId ? row.transferId : this.ids[0]
      if (!transferId) {
        return
      }
      this.openForm(transferId, "修改库存调拨单", false)
    },
    openForm(transferId, title, readonly) {
      this.reset()
      getTransfer(transferId).then(response => {
        this.form = response.data || {}
        if (!this.form.itemList) {
          this.form.itemList = []
        }
        this.open = true
        this.title = title
        this.formReadonly = readonly
        this.loadWarehouseStocks(this.form.outWarehouseId)
      })
    },
    handleDelete(row) {
      const transferIds = row && row.transferId ? row.transferId : this.ids.join(",")
      if (!transferIds) {
        return
      }
      this.$modal.confirm("是否确认删除库存调拨单？").then(() => {
        return delTransfer(transferIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    handleApprove(row) {
      this.$modal.confirm(`确认审核调拨单“${row.transferNo}”吗？`).then(() => {
        return approveTransfer(row.transferId)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("审核成功")
      }).catch(() => {})
    },
    handleOutbound(row) {
      this.$modal.confirm(`确认执行调拨调出“${row.transferNo}”吗？`).then(() => {
        return outboundTransfer(row.transferId)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("调出成功")
      }).catch(() => {})
    },
    handleInbound(row) {
      this.$modal.confirm(`确认执行调拨调入“${row.transferNo}”吗？`).then(() => {
        return inboundTransfer(row.transferId)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("调入成功")
      }).catch(() => {})
    },
    handleExport() {
      this.download('pet/transfer/export', {
        ...this.addDateRange(this.queryParams, this.daterangeTransferDate, "TransferDate")
      }, `inventory_transfer_${new Date().getTime()}.xlsx`)
    },
    handleOutWarehouseChange() {
      this.form.outWarehouseName = this.transferWarehouseName(this.form.outWarehouseId)
      this.loadWarehouseStocks(this.form.outWarehouseId)
    },
    addItemRow() {
      this.form.itemList.push({
        productId: undefined,
        productCode: undefined,
        productName: undefined,
        specModel: undefined,
        unit: undefined,
        qty: 1,
        unitPrice: 0,
        lineAmount: 0,
        availableQty: 0,
        remark: undefined
      })
    },
    removeItemRow(index) {
      this.form.itemList.splice(index, 1)
      this.recalculateForm()
    },
    clearItems() {
      this.form.itemList = []
      this.recalculateForm()
    },
    handleProductChange(productId, row) {
      const product = this.findProduct(productId)
      if (!product) {
        row.productId = undefined
        row.productCode = undefined
        row.productName = undefined
        row.specModel = undefined
        row.unit = undefined
        row.unitPrice = 0
        row.lineAmount = 0
        row.availableQty = 0
        this.recalculateForm()
        return
      }
      const stock = this.stockMap[productId]
      row.productId = product.productId
      row.productCode = product.productCode
      row.productName = product.productName
      row.specModel = product.specModel
      row.unit = product.unit
      row.availableQty = Number(stock && stock.availableQty ? stock.availableQty : 0)
      row.unitPrice = Number(stock && stock.avgCost != null ? stock.avgCost : product.costPrice || 0)
      if (!row.qty || Number(row.qty) <= 0) {
        row.qty = row.availableQty > 0 ? Math.min(row.availableQty, 1) : 1
      }
      this.recalculateForm()
    },
    syncItemSnapshots() {
      ;(this.form.itemList || []).forEach(row => {
        if (!row.productId) {
          row.availableQty = 0
          return
        }
        const product = this.findProduct(row.productId)
        const stock = this.stockMap[row.productId]
        row.availableQty = Number(stock && stock.availableQty ? stock.availableQty : 0)
        if (product) {
          row.productCode = product.productCode
          row.productName = product.productName
          row.specModel = product.specModel
          row.unit = product.unit
          if (this.form.status === "draft" || this.form.status === "approved") {
            row.unitPrice = Number(stock && stock.avgCost != null ? stock.avgCost : product.costPrice || 0)
          }
        }
        row.lineAmount = Number((Number(row.qty || 0) * Number(row.unitPrice || 0)).toFixed(2))
      })
      this.recalculateForm()
    },
    validateItems() {
      if (!this.form.itemList || this.form.itemList.length === 0) {
        this.$modal.msgError("调拨明细不能为空")
        return false
      }
      if (this.form.outWarehouseId && this.form.inWarehouseId && this.form.outWarehouseId === this.form.inWarehouseId) {
        this.$modal.msgError("调出仓和调入仓不能相同")
        return false
      }
      const productIds = []
      for (const [index, item] of this.form.itemList.entries()) {
        const rowNo = item.lineNo || index + 1
        if (!item.productId) {
          this.$modal.msgError("调拨明细存在未选择商品的行")
          return false
        }
        if (productIds.includes(item.productId)) {
          this.$modal.msgError("调拨明细中存在重复商品")
          return false
        }
        const qtyError = getPositiveQuantityError(item.qty, `第${rowNo}行调拨数量`)
        if (qtyError) {
          this.$modal.msgError(qtyError)
          return false
        }
        const availableQty = normalizeFixedNumber(item.availableQty, 3)
        const transferQty = normalizeFixedNumber(item.qty, 3)
        if (this.form.outWarehouseId && transferQty > availableQty) {
          this.$modal.msgError(`第${rowNo}行商品可用库存不足，当前可用库存为 ${availableQty.toFixed(3)}`)
          return false
        }
        if (!hasNonNegativeNumber(item.unitPrice)) {
          this.$modal.msgError("调拨单价必须为大于等于0的数字")
          return false
        }
        productIds.push(item.productId)
      }
      return true
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (!valid || !this.validateItems()) {
          return
        }
        const payload = {
          ...this.form,
          itemList: (this.form.itemList || []).map((item, index) => ({
            itemId: item.itemId,
            lineNo: index + 1,
            productId: item.productId,
            qty: item.qty,
            remark: item.remark
          }))
        }
        const request = payload.transferId ? updateTransfer(payload) : addTransfer(payload)
        request.then(() => {
          this.$modal.msgSuccess(payload.transferId ? "修改成功" : "新增成功")
          this.open = false
          this.getList()
        })
      })
    },
    recalculateForm() {
      let totalQty = 0
      let totalAmount = 0
      ;(this.form.itemList || []).forEach((item, index) => {
        item.lineNo = index + 1
        item.qty = normalizeFixedNumber(item.qty, 3)
        item.unitPrice = normalizeFixedNumber(item.unitPrice, 2)
        item.lineAmount = normalizeFixedNumber(item.qty * item.unitPrice, 2)
        totalQty += item.qty
        totalAmount += item.lineAmount
      })
      this.form.totalQty = normalizeFixedNumber(totalQty, 3)
      this.form.totalAmount = normalizeFixedNumber(totalAmount, 2)
    },
    findProduct(productId) {
      return (this.productOptions || []).find(item => item.productId === productId)
    },
    productOptionLabel(item) {
      return `${item.productCode} / ${item.productName}`
    },
    transferWarehouseName(warehouseId) {
      const warehouse = (this.warehouseOptions || []).find(item => item.warehouseId === warehouseId)
      return warehouse ? warehouse.warehouseName : ""
    },
    canEdit(row) {
      return row.status === "draft"
    },
    canApprove(row) {
      return row.status === "draft" && row.approvalStatus === "draft"
    },
    canOutbound(row) {
      return row.status === "approved" && row.approvalStatus === "approved"
    },
    canInbound(row) {
      return row.status === "outbound" && row.approvalStatus === "approved"
    },
    formatAmount(value, precision = 2) {
      return Number(value || 0).toFixed(precision)
    },
    statusTagType(value) {
      return {
        draft: "info",
        approved: "warning",
        outbound: "danger",
        completed: "success"
      }[value] || "info"
    },
    approvalTagType(value) {
      return {
        draft: "info",
        approved: "success"
      }[value] || "info"
    },
    //根据value获取label
    getOptionLabel(options, value) {
      const match = options.find(item => item.value === value)
      return match ? match.label : value || "-"
    }
  }
}
</script>

<style scoped>
.item-toolbar {
  display: flex;
  gap: 8px;
  margin-bottom: 12px;
}

.order-summary {
  display: grid;
  grid-template-columns: repeat(3, minmax(0, 1fr));
  gap: 12px;
  margin-top: 16px;
  padding: 16px 18px;
  background: linear-gradient(135deg, #f8fbf9 0%, #eef5f1 100%);
  border: 1px solid #d9e8df;
  border-radius: 12px;
  color: #30473d;
  font-size: 13px;
}

@media (max-width: 992px) {
  .order-summary {
    grid-template-columns: 1fr;
  }
}
</style>
