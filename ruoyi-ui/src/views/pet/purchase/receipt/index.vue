<template>
  <div class="app-container pet-page">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="88px">
      <el-form-item label="入库单号" prop="receiptNo">
        <el-input v-model="queryParams.receiptNo" placeholder="请输入入库单号" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="采购单号" prop="purchaseOrderNo">
        <el-input v-model="queryParams.purchaseOrderNo" placeholder="请输入采购单号" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="供应商" prop="supplierName">
        <el-input v-model="queryParams.supplierName" placeholder="请输入供应商名称" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="单据状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择单据状态" clearable>
          <el-option v-for="item in statusOptions" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="入库日期">
        <el-date-picker
          v-model="daterangeReceiptDate"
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
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['pet:purchaseReceipt:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['pet:purchaseReceipt:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['pet:purchaseReceipt:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['pet:purchaseReceipt:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="purchaseReceiptList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <!-- <el-table-column label="入库单ID" align="center" prop="receiptId" width="100" /> -->
      <el-table-column label="入库单号" align="center" prop="receiptNo" width="180" />
      <el-table-column label="采购单号" align="center" prop="purchaseOrderNo" width="180" />
      <el-table-column label="供应商名称" align="center" prop="supplierName" min-width="160" :show-overflow-tooltip="true" />
      <el-table-column label="入库仓库" align="center" prop="warehouseName" width="140" />
      <el-table-column label="入库日期" align="center" prop="receiptDate" width="120">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.receiptDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="合计数量" align="center" prop="totalQty" min-width="80" />
      <el-table-column label="入库金额" align="center" prop="totalAmount" min-width="80" />
      <el-table-column label="单据状态" align="center" prop="status" min-width="80">
        <template slot-scope="scope">
          <el-tag size="mini" :type="statusTagType(scope.row.status)">{{ getOptionLabel(statusOptions, scope.row.status) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="完成时间" align="center" prop="finishTime" min-width="100">
        <template slot-scope="scope">
          <span>{{ scope.row.finishTime ? parseTime(scope.row.finishTime, '{y}-{m}-{d}') : '-' }}</span>
        </template>
      </el-table-column>
      <el-table-column label="创建时间" align="center" prop="createTime" min-width="100">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" min-width="160">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-view" @click="handleDetail(scope.row)" v-hasPermi="['pet:purchaseReceipt:query']">详情</el-button>
          <el-button v-if="canEdit(scope.row)" size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['pet:purchaseReceipt:edit']">修改</el-button>
          <el-button v-if="canEdit(scope.row)" size="mini" type="text" icon="el-icon-finished" @click="handleInbound(scope.row)" v-hasPermi="['pet:purchaseReceipt:inbound']">执行入库</el-button>
          <el-button v-if="canEdit(scope.row)" size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['pet:purchaseReceipt:remove']">删除</el-button>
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

    <el-dialog :title="title" :visible.sync="open" width="1320px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="92px">
        <el-row :gutter="16">
          <el-col :span="8">
            <el-form-item label="入库单号" prop="receiptNo">
              <el-input v-model="form.receiptNo" disabled placeholder="保存后自动生成或可手工填写" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="来源采购单" prop="purchaseOrderId">
              <el-select v-model="form.purchaseOrderId" :disabled="formReadonly" filterable placeholder="请选择已审核采购单" style="width: 100%" @change="handleSourceOrderChange">
                <el-option v-for="item in purchaseOrderOptions" :key="item.orderId" :label="purchaseOrderOptionLabel(item)" :value="item.orderId" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="入库日期" prop="receiptDate">
              <el-date-picker
                v-model="form.receiptDate"
                :disabled="formReadonly"
                type="date"
                value-format="yyyy-MM-dd"
                placeholder="请选择入库日期"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="供应商">
              <el-input v-model="form.supplierName" disabled placeholder="选择来源采购单后自动带出" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="入库仓库">
              <el-input v-model="form.warehouseName" disabled placeholder="选择来源采购单后自动带出" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="操作人">
              <el-input v-model="form.operatorName" disabled placeholder="保存时自动带出当前登录人" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" :disabled="formReadonly" type="textarea" :rows="2" placeholder="请输入备注" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-divider content-position="center">采购入库明细</el-divider>
        <el-table :data="form.itemList" border size="mini">
          <el-table-column label="序号" align="center" min-width="70">
            <template slot-scope="scope">
              <span>{{ scope.row.lineNo || scope.$index + 1 }}</span>
            </template>
          </el-table-column>
          <el-table-column label="商品编码" prop="productCode" min-width="90" />
          <el-table-column label="商品名称" prop="productName" min-width="90" :show-overflow-tooltip="true" />
          <el-table-column label="规格" prop="specModel" min-width="80" :show-overflow-tooltip="true" />
          <el-table-column label="单位" prop="unit" min-width="70" />
          <el-table-column label="剩余可入库" min-width="80">
            <template slot-scope="scope">
              <span>{{ formatAmount(scope.row.remainingQty, 3) }}</span>
            </template>
          </el-table-column>
          <el-table-column label="本次入库数量" min-width="90">
            <template slot-scope="scope">
              <el-input-number
                v-model="scope.row.qty"
                :disabled="formReadonly"
                :min="0.001"
                :max="Number(scope.row.remainingQty || 999999)"
                :precision="3"
                controls-position="right"
                style="width: 100%"
                @change="recalculateForm"
              />
            </template>
          </el-table-column>
          <el-table-column label="采购单价" min-width="80">
            <template slot-scope="scope">
              <span>{{ formatAmount(scope.row.unitPrice) }}</span>
            </template>
          </el-table-column>
          <el-table-column label="行金额" min-width="80">
            <template slot-scope="scope">
              <span>{{ formatAmount(scope.row.lineAmount) }}</span>
            </template>
          </el-table-column>
          <el-table-column label="备注" min-width="90">
            <template slot-scope="scope">
              <el-input v-model="scope.row.remark" :disabled="formReadonly" placeholder="明细备注" />
            </template>
          </el-table-column>
        </el-table>

        <div class="order-summary">
          <div>来源采购单：{{ form.purchaseOrderNo || "-" }}</div>
          <div>合计数量：{{ formatAmount(form.totalQty, 3) }}</div>
          <div>入库金额：{{ formatAmount(form.totalAmount) }}</div>
          <div>应付金额：{{ formatAmount(form.apAmount) }}</div>
          <div v-if="form.status">单据状态：{{ getOptionLabel(statusOptions, form.status) }}</div>
        </div>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button v-if="!formReadonly" type="primary" @click="submitForm">保 存</el-button>
        <el-button v-if="!formReadonly && form.receiptId && form.status === 'draft'" type="success" @click="submitInbound">保存并入库</el-button>
        <el-button @click="cancel">{{ formReadonly ? '关 闭' : '取 消' }}</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listPurchaseReceipt, getPurchaseReceipt, delPurchaseReceipt, addPurchaseReceipt, updatePurchaseReceipt, inboundPurchaseReceipt } from "@/api/pet/purchaseReceipt"
import { listPurchaseOrder, getPurchaseOrder } from "@/api/pet/purchaseOrder"
import { getPositiveQuantityError, hasNonNegativeNumber, hasPositiveNumber, normalizeFixedNumber } from "@/utils/petFormNumber"

export default {
  name: "PetPurchaseReceipt",
  watch: {
    '$route.query.action': {
      handler(action) {
        if (action === "add") {
          this.handleAdd(this.$route.query.sourceOrderId)
          this.clearRouteAction()
        }
      },
      immediate: true
    }
  },
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      purchaseReceiptList: [],
      purchaseOrderOptions: [],
      daterangeReceiptDate: [],
      title: "",
      open: false,
      formReadonly: false,
      statusOptions: [
        { value: "draft", label: "草稿" },
        { value: "completed", label: "已完成" }
      ],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        receiptNo: undefined,
        purchaseOrderNo: undefined,
        supplierName: undefined,
        status: undefined
      },
      form: {},
      rules: {
        purchaseOrderId: [
          { required: true, message: "来源采购单不能为空", trigger: "change" }
        ],
        receiptDate: [
          { required: true, message: "入库日期不能为空", trigger: "change" }
        ]
      }
    }
  },
  created() {
    this.loadSourceOrders()
    this.getList()
  },
  methods: {
    loadSourceOrders() {
      listPurchaseOrder({ pageNum: 1, pageSize: 1000, approvalStatus: "approved" }).then(response => {
        this.purchaseOrderOptions = (response.rows || []).filter(item => item.receiptStatus !== "completed")
      })
    },
    getList() {
      this.loading = true
      listPurchaseReceipt(this.addDateRange(this.queryParams, this.daterangeReceiptDate, "ReceiptDate")).then(response => {
        this.purchaseReceiptList = response.rows
        this.total = response.total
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
        receiptId: undefined,
        receiptNo: undefined,
        purchaseOrderId: undefined,
        purchaseOrderNo: undefined,
        supplierId: undefined,
        supplierName: undefined,
        warehouseId: undefined,
        warehouseName: undefined,
        receiptDate: this.parseTime(new Date(), '{y}-{m}-{d}'),
        status: "draft",
        totalQty: 0,
        totalAmount: 0,
        apAmount: 0,
        operatorId: undefined,
        operatorName: undefined,
        remark: undefined,
        itemList: []
      }
      this.formReadonly = false
      this.resetForm("form")
    },
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    resetQuery() {
      this.daterangeReceiptDate = []
      this.resetForm("queryForm")
      this.handleQuery()
    },
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.receiptId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    handleAdd(sourceOrderId) {
      this.reset()
      this.open = true
      this.title = "新增采购入库单"
      if (sourceOrderId) {
        this.handleSourceOrderChange(Number(sourceOrderId))
      }
    },
    clearRouteAction() {
      const query = { ...this.$route.query }
      delete query.action
      delete query.sourceOrderId
      this.$router.replace({ path: this.$route.path, query }).catch(() => {})
    },
    handleDetail(row) {
      this.openForm(row.receiptId, "采购入库单详情", true)
    },
    handleUpdate(row) {
      const receiptId = row && row.receiptId ? row.receiptId : this.ids[0]
      if (!receiptId) {
        return
      }
      this.openForm(receiptId, "修改采购入库单", false)
    },
    openForm(receiptId, title, readonly) {
      this.reset()
      getPurchaseReceipt(receiptId).then(response => {
        this.form = response.data
        if (!this.form.itemList) {
          this.form.itemList = []
        }
        this.ensurePurchaseOrderOption({
          orderId: this.form.purchaseOrderId,
          orderNo: this.form.purchaseOrderNo,
          supplierName: this.form.supplierName,
          receiptStatus: "partial"
        })
        this.decorateSourceItems(this.form.purchaseOrderId, true)
        this.recalculateForm()
        this.formReadonly = readonly
        this.open = true
        this.title = title
      })
    },
    handleSourceOrderChange(orderId) {
      if (!orderId) {
        this.form.purchaseOrderNo = undefined
        this.form.supplierId = undefined
        this.form.supplierName = undefined
        this.form.warehouseId = undefined
        this.form.warehouseName = undefined
        this.form.itemList = []
        this.recalculateForm()
        return
      }
      this.decorateSourceItems(orderId, false)
    },
    decorateSourceItems(orderId, preserveCurrent) {
      getPurchaseOrder(orderId).then(response => {
        const order = response.data || {}
        this.ensurePurchaseOrderOption(order)
        this.form.purchaseOrderId = order.orderId
        this.form.purchaseOrderNo = order.orderNo
        this.form.supplierId = order.supplierId
        this.form.supplierName = order.supplierName
        this.form.warehouseId = order.warehouseId
        this.form.warehouseName = order.warehouseName
        this.form.operatorName = this.form.operatorName || undefined
        const currentMap = {}
        if (preserveCurrent) {
          ;(this.form.itemList || []).forEach(item => {
            currentMap[item.purchaseOrderItemId] = item
          })
        }
        const nextItems = (order.itemList || []).map(item => {
          const remainingQty = Number((Number(item.qty || 0) - Number(item.receivedQty || 0)).toFixed(3))
          const current = currentMap[item.itemId]
          const qty = current ? current.qty : remainingQty
          return {
            itemId: current ? current.itemId : undefined,
            receiptId: current ? current.receiptId : undefined,
            lineNo: current ? current.lineNo : undefined,
            purchaseOrderItemId: item.itemId,
            productId: item.productId,
            productCode: item.productCode,
            productName: item.productName,
            specModel: item.specModel,
            unit: item.unit,
            remainingQty: remainingQty,
            qty: qty,
            unitPrice: item.unitPrice,
            lineAmount: current ? current.lineAmount : Number((remainingQty * Number(item.unitPrice || 0)).toFixed(2)),
            remark: current ? current.remark : undefined
          }
        }).filter(item => item.remainingQty > 0 || currentMap[item.purchaseOrderItemId])
        this.form.itemList = nextItems
        if (!nextItems.length) {
          this.$modal.msgError("来源采购订单已没有可入库数量")
        }
        this.recalculateForm()
      })
    },
    ensurePurchaseOrderOption(order) {
      if (!order || !order.orderId) {
        return
      }
      const exists = this.purchaseOrderOptions.some(item => item.orderId === order.orderId)
      if (!exists) {
        this.purchaseOrderOptions.push({
          orderId: order.orderId,
          orderNo: order.orderNo,
          supplierName: order.supplierName,
          receiptStatus: order.receiptStatus
        })
      }
    },
    submitForm() {
      if (!this.hasValidItems()) {
        this.$modal.msgError("请至少保留一条有效的采购入库明细")
        return
      }
      this.$refs["form"].validate(valid => {
        if (!valid || !this.validateItems()) {
          return
        }
        this.recalculateForm()
        const request = this.form.receiptId !== undefined ? updatePurchaseReceipt(this.form) : addPurchaseReceipt(this.form)
        request.then(() => {
          this.$modal.msgSuccess(this.form.receiptId !== undefined ? "修改成功" : "新增成功")
          this.open = false
          this.getList()
          this.loadSourceOrders()
        })
      })
    },
    submitInbound() {
      this.submitAndExecute(inboundPurchaseReceipt, "保存并执行入库成功")
    },
    submitAndExecute(executor, successMessage) {
      if (!this.hasValidItems()) {
        this.$modal.msgError("请至少保留一条有效的采购入库明细")
        return
      }
      this.$refs["form"].validate(valid => {
        if (!valid || !this.validateItems()) {
          return
        }
        this.recalculateForm()
        const request = this.form.receiptId !== undefined ? updatePurchaseReceipt(this.form) : addPurchaseReceipt(this.form)
        request.then(() => {
          if (this.form.receiptId !== undefined) {
            return this.form.receiptId
          }
          return listPurchaseReceipt({ pageNum: 1, pageSize: 1, receiptNo: this.form.receiptNo }).then(response => {
            const row = (response.rows || [])[0]
            return row ? row.receiptId : undefined
          })
        }).then(receiptId => {
          if (!receiptId) {
            this.$modal.msgError("未找到刚保存的入库单")
            return Promise.reject(new Error("missing receipt id"))
          }
          return executor(receiptId)
        }).then(() => {
          this.$modal.msgSuccess(successMessage)
          this.open = false
          this.getList()
          this.loadSourceOrders()
        }).catch(() => {})
      })
    },
    handleDelete(row) {
      const receiptIds = row.receiptId || this.ids
      this.$modal.confirm('是否确认删除采购入库单编号为"' + receiptIds + '"的数据项？').then(() => {
        return delPurchaseReceipt(receiptIds)
      }).then(() => {
        this.getList()
        this.loadSourceOrders()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    handleInbound(row) {
      this.$modal.confirm('是否确认执行采购入库单"' + row.receiptNo + '"？').then(() => {
        return inboundPurchaseReceipt(row.receiptId)
      }).then(() => {
        this.getList()
        this.loadSourceOrders()
        this.$modal.msgSuccess("入库成功")
      }).catch(() => {})
    },
    handleExport() {
      this.download('pet/purchaseReceipt/export', {
        ...this.addDateRange(this.queryParams, this.daterangeReceiptDate, "ReceiptDate")
      }, `purchase_receipt_${new Date().getTime()}.xlsx`)
    },
    validateItems() {
      if (!this.form.itemList || this.form.itemList.length === 0) {
        this.$modal.msgError("请至少保留一条有效的采购入库明细")
        return false
      }
      for (const [index, item] of (this.form.itemList || []).entries()) {
        const rowNo = item.lineNo || index + 1
        if (!item.productId) {
          this.$modal.msgError(`第${rowNo}行未选择商品`)
          return false
        }
        const qtyError = getPositiveQuantityError(item.qty, `第${rowNo}行入库数量`)
        if (qtyError) {
          this.$modal.msgError(qtyError)
          return false
        }
        if (!hasNonNegativeNumber(item.unitPrice)) {
          this.$modal.msgError(`第${rowNo}行单价必须为大于等于0的数字`)
          return false
        }
      }
      return true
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
      this.form.apAmount = normalizeFixedNumber(totalAmount, 2)
    },
    hasValidItems() {
      return (this.form.itemList || []).some(item => hasPositiveNumber(item.qty))
    },
    canEdit(row) {
      return row.status === "draft"
    },
    purchaseOrderOptionLabel(order) {
      return `${order.orderNo} - ${order.supplierName || '未指定供应商'}`
    },
    getOptionLabel(options, value) {
      const match = options.find(item => item.value === value)
      return match ? match.label : value || "-"
    },
    statusTagType(value) {
      return {
        draft: "info",
        completed: "success"
      }[value] || "info"
    },
    formatAmount(value, scale = 2) {
      const amount = Number(value || 0)
      return amount.toFixed(scale)
    }
  }
}
</script>

<style scoped>
.order-summary {
  display: flex;
  flex-wrap: wrap;
  gap: 18px;
  margin-top: 16px;
  padding: 12px 16px;
  background: #f8fafc;
  border: 1px solid #ebeef5;
  border-radius: 4px;
  color: #606266;
}
</style>
