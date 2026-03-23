<template>
  <div class="app-container pet-page">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="80px">
      <el-form-item label="销售单号" prop="orderNo">
        <el-input v-model="queryParams.orderNo" placeholder="请输入销售单号" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="客户名称" prop="customerName">
        <el-input v-model="queryParams.customerName" placeholder="请输入客户名称" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="单据状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择单据状态" clearable>
          <el-option
            v-for="item in statusOptions"
            :key="item.value"
            :label="item.label"
            :value="item.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="审批状态" prop="approvalStatus">
        <el-select v-model="queryParams.approvalStatus" placeholder="请选择审批状态" clearable>
          <el-option
            v-for="item in approvalStatusOptions"
            :key="item.value"
            :label="item.label"
            :value="item.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="订单日期">
        <el-date-picker
          v-model="daterangeOrderDate"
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
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['pet:saleOrder:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['pet:saleOrder:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['pet:saleOrder:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['pet:saleOrder:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="saleOrderList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <!-- <el-table-column label="订单ID" align="center" prop="orderId" width="100" /> -->
      <el-table-column label="销售单号" align="center" prop="orderNo" width="180" />
      <el-table-column label="客户名称" align="center" prop="customerName" min-width="160" :show-overflow-tooltip="true" />
      <el-table-column label="发货仓库" align="center" prop="warehouseName" width="140" />
      <el-table-column label="业务员" align="center" prop="salespersonName" width="120" />
      <el-table-column label="订单日期" align="center" prop="orderDate" width="120">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.orderDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="合计数量" align="center" prop="totalQty" min-width="80" />
      <el-table-column label="应收金额" align="center" prop="receivableAmount" min-width="80" />
      <el-table-column label="单据状态" align="center" prop="status" min-width="80">
        <template slot-scope="scope">
          <el-tag size="mini" :type="statusTagType(scope.row.status)">{{ getOptionLabel(statusOptions, scope.row.status) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="审批状态" align="center" prop="approvalStatus" min-width="80">
        <template slot-scope="scope">
          <el-tag size="mini" :type="approvalTagType(scope.row.approvalStatus)">{{ getOptionLabel(approvalStatusOptions, scope.row.approvalStatus) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="出库状态" align="center" prop="outboundStatus" min-width="80">
        <template slot-scope="scope">
          <el-tag size="mini" :type="outboundTagType(scope.row.outboundStatus)">{{ getOptionLabel(outboundStatusOptions, scope.row.outboundStatus) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="创建时间" align="center" prop="createTime" min-width="100">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" min-width="180">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-view" @click="handleDetail(scope.row)" v-hasPermi="['pet:saleOrder:query']">详情</el-button>
          <el-button v-if="canEdit(scope.row)" size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['pet:saleOrder:edit']">修改</el-button>
          <el-button v-if="canSubmit(scope.row)" size="mini" type="text" icon="el-icon-upload2" @click="handleSubmit(scope.row)" v-hasPermi="['pet:saleOrder:submit']">提交</el-button>
          <el-button v-if="canApprove(scope.row)" size="mini" type="text" icon="el-icon-circle-check" @click="handleApprove(scope.row)" v-hasPermi="['pet:saleOrder:approve']">通过</el-button>
          <el-button v-if="canApprove(scope.row)" size="mini" type="text" icon="el-icon-circle-close" @click="handleReject(scope.row)" v-hasPermi="['pet:saleOrder:reject']">驳回</el-button>
          <el-button v-if="canCreateOutbound(scope.row)" size="mini" type="text" icon="el-icon-upload2" @click="handleCreateOutbound(scope.row)" v-hasPermi="['pet:saleOutbound:add']">去出库</el-button>
          <el-button v-if="canCreateReturn(scope.row)" size="mini" type="text" icon="el-icon-refresh" @click="handleCreateReturn(scope.row)" v-hasPermi="['pet:saleReturn:add']">去退货</el-button>
          <el-button v-if="canEdit(scope.row)" size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['pet:saleOrder:remove']">删除</el-button>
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
            <el-form-item label="销售单号" prop="orderNo">
              <el-input v-model="form.orderNo" :disabled="true" placeholder="保存后自动生成或可手工填写" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="客户" prop="customerId">
              <el-select v-model="form.customerId" :disabled="formReadonly" filterable placeholder="请选择客户" style="width: 100%">
                <el-option
                  v-for="item in customerOptions"
                  :key="item.customerId"
                  :label="item.customerName"
                  :value="item.customerId"
                >
                  <span>{{ item.customerCode }} - {{ item.customerName }}</span>
                </el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="发货仓库" prop="warehouseId">
              <el-select v-model="form.warehouseId" :disabled="formReadonly" clearable filterable placeholder="请选择发货仓库" style="width: 100%">
                <el-option
                  v-for="item in warehouseOptions"
                  :key="item.warehouseId"
                  :label="item.warehouseName"
                  :value="item.warehouseId"
                >
                  <span>{{ item.warehouseCode }} - {{ item.warehouseName }}</span>
                </el-option>
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="订单日期" prop="orderDate">
              <el-date-picker
                v-model="form.orderDate"
                :disabled="formReadonly"
                type="date"
                value-format="yyyy-MM-dd"
                placeholder="请选择订单日期"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="业务员" prop="salespersonName">
              <el-input v-model="form.salespersonName" disabled placeholder="保存时自动带出当前登录人" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="整单优惠" prop="discountAmount">
              <el-input-number
                v-model="form.discountAmount"
                :disabled="formReadonly"
                :min="0"
                :precision="2"
                controls-position="right"
                style="width: 100%"
                @change="recalculateOrderAmount"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" :disabled="formReadonly" type="textarea" :rows="2" placeholder="请输入备注" />
            </el-form-item>
          </el-col>
        </el-row>

        <el-divider content-position="center">销售订单明细</el-divider>
        <el-row :gutter="10" class="mb8" v-if="!formReadonly">
          <el-col :span="1.5">
            <el-button type="primary" icon="el-icon-plus" size="mini" @click="handleAddItem">添加明细</el-button>
          </el-col>
          <el-col :span="1.5">
            <el-button type="danger" icon="el-icon-delete" size="mini" @click="handleDeleteItem">删除明细</el-button>
          </el-col>
        </el-row>

        <el-table :data="form.itemList" border size="mini" @selection-change="handleItemSelectionChange">
          <el-table-column v-if="!formReadonly" type="selection" width="50" align="center" />
          <el-table-column label="序号" align="center" min-width="70">
            <template slot-scope="scope">
              <span>{{ scope.row.lineNo || scope.$index + 1 }}</span>
            </template>
          </el-table-column>
          <el-table-column label="商品" min-width="130">
            <template slot-scope="scope">
              <el-select
                v-model="scope.row.productId"
                :disabled="formReadonly"
                filterable
                placeholder="请选择商品"
                style="width: 100%"
                @change="handleProductChange(scope.row)"
              >
                <el-option
                  v-for="item in productOptions"
                  :key="item.productId"
                  :label="productOptionLabel(item)"
                  :value="item.productId"
                />
              </el-select>
            </template>
          </el-table-column>
          <el-table-column label="商品编码" prop="productCode" min-width="90" />
          <el-table-column label="商品名称" prop="productName" min-width="90" :show-overflow-tooltip="true" />
          <el-table-column label="规格" prop="specModel" min-width="80" :show-overflow-tooltip="true" />
          <el-table-column label="单位" prop="unit" min-width="70" />
          <el-table-column label="数量" min-width="80">
            <template slot-scope="scope">
              <el-input-number
                v-model="scope.row.qty"
                :disabled="formReadonly"
                :min="0.001"
                :precision="3"
                controls-position="right"
                style="width: 100%"
                @change="recalculateLine(scope.row)"
              />
            </template>
          </el-table-column>
          <el-table-column label="单价" min-width="80">
            <template slot-scope="scope">
              <el-input-number
                v-model="scope.row.unitPrice"
                :disabled="formReadonly"
                :min="0"
                :precision="2"
                controls-position="right"
                style="width: 100%"
                @change="recalculateLine(scope.row)"
              />
            </template>
          </el-table-column>
          <el-table-column label="优惠" min-width="80">
            <template slot-scope="scope">
              <el-input-number
                v-model="scope.row.discountAmount"
                :disabled="formReadonly"
                :min="0"
                :precision="2"
                controls-position="right"
                style="width: 100%"
                @change="recalculateLine(scope.row)"
              />
            </template>
          </el-table-column>
          <el-table-column label="税额" min-width="80">
            <template slot-scope="scope">
              <el-input-number
                v-model="scope.row.taxAmount"
                :disabled="formReadonly"
                :min="0"
                :precision="2"
                controls-position="right"
                style="width: 100%"
                @change="recalculateLine(scope.row)"
              />
            </template>
          </el-table-column>
          <el-table-column label="行金额" prop="lineAmount" min-width="80" />
          <el-table-column label="备注" min-width="90">
            <template slot-scope="scope">
              <el-input v-model="scope.row.remark" :disabled="formReadonly" placeholder="请输入备注" />
            </template>
          </el-table-column>
        </el-table>

        <div class="order-summary">
          <div>合计数量：{{ formatAmount(form.totalQty, 3) }}</div>
          <div>合计金额：{{ formatAmount(form.totalAmount) }}</div>
          <div>整单优惠：{{ formatAmount(form.discountAmount) }}</div>
          <div>应收金额：{{ formatAmount(form.receivableAmount) }}</div>
          <div v-if="form.approvalStatus">审批状态：{{ getOptionLabel(approvalStatusOptions, form.approvalStatus) }}</div>
          <div v-if="form.reviewByName">最近审核人：{{ form.reviewByName }}</div>
          <div v-if="form.reviewTime">最近审核时间：{{ parseTime(form.reviewTime, '{y}-{m}-{d}') }}</div>
        </div>

        <el-alert
          v-if="latestRejectOpinion()"
          class="approval-alert"
          type="error"
          :closable="false"
          :title="'最近驳回原因：' + latestRejectOpinion()"
        />

        <div v-if="form.approvalLogList && form.approvalLogList.length" class="approval-history">
          <el-divider content-position="left">审批记录</el-divider>
          <el-table :data="form.approvalLogList" border size="mini">
            <el-table-column label="步骤" align="center" prop="stepNo" min-width="70" />
            <el-table-column label="动作" align="center" min-width="75">
              <template slot-scope="scope">
                <el-tag size="mini" :type="approvalActionTagType(scope.row.action)">{{ approvalActionLabel(scope.row.action) }}</el-tag>
              </template>
            </el-table-column>
            <el-table-column label="状态变化" min-width="100">
              <template slot-scope="scope">
                <span>{{ approvalStatusLabel(scope.row.fromStatus) }} -> {{ approvalStatusLabel(scope.row.toStatus) }}</span>
              </template>
            </el-table-column>
            <el-table-column label="审批人" align="center" prop="approverName" min-width="80" />
            <el-table-column label="审批时间" align="center" prop="actionTime" min-width="100">
              <template slot-scope="scope">
                <span>{{ parseTime(scope.row.actionTime, '{y}-{m}-{d}') }}</span>
              </template>
            </el-table-column>
            <el-table-column label="审批意见" prop="opinion" min-width="130" :show-overflow-tooltip="true">
              <template slot-scope="scope">
                <span>{{ scope.row.opinion || "-" }}</span>
              </template>
            </el-table-column>
          </el-table>
        </div>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button v-if="!formReadonly" type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">{{ formReadonly ? '关 闭' : '取 消' }}</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listSaleOrder, getSaleOrder, delSaleOrder, addSaleOrder, updateSaleOrder, submitSaleOrder, approveSaleOrder, rejectSaleOrder } from "@/api/pet/saleOrder"
import { listCustomer } from "@/api/pet/customer"
import { listWarehouse } from "@/api/pet/warehouse"
import { listProduct } from "@/api/pet/product"
import { getPositiveQuantityError, hasNonNegativeNumber, hasPositiveNumber, normalizeFixedNumber } from "@/utils/petFormNumber"

export default {
  name: "PetSaleOrder",
  watch: {
    '$route.query.action': {
      handler(action) {
        if (action === "add") {
          this.handleAdd()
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
      checkedItemRows: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      saleOrderList: [],
      customerOptions: [],
      warehouseOptions: [],
      productOptions: [],
      daterangeOrderDate: [],
      title: "",
      open: false,
      formReadonly: false,
      statusOptions: [
        { value: "draft", label: "草稿" },
        { value: "submitted", label: "已提交" },
        { value: "approved", label: "已审核" },
        { value: "rejected", label: "已驳回" }
      ],
      approvalStatusOptions: [
        { value: "draft", label: "草稿" },
        { value: "pending", label: "待审批" },
        { value: "approved", label: "已通过" },
        { value: "rejected", label: "已驳回" }
      ],
      outboundStatusOptions: [
        { value: "pending", label: "待出库" },
        { value: "partial", label: "部分出库" },
        { value: "completed", label: "已完成" }
      ],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        orderNo: undefined,
        customerName: undefined,
        status: undefined,
        approvalStatus: undefined
      },
      form: {},
      rules: {
        customerId: [
          { required: true, message: "客户不能为空", trigger: "change" }
        ],
        orderDate: [
          { required: true, message: "订单日期不能为空", trigger: "change" }
        ]
      }
    }
  },
  created() {
    this.loadFormOptions()
    this.getList()
  },
  methods: {
    loadFormOptions() {
      Promise.all([
        listCustomer({ pageNum: 1, pageSize: 1000, status: "0" }),
        listWarehouse({ pageNum: 1, pageSize: 1000, status: "0" }),
        listProduct({ pageNum: 1, pageSize: 1000, status: "0" })
      ]).then(([customerRes, warehouseRes, productRes]) => {
        this.customerOptions = customerRes.rows || []
        this.warehouseOptions = warehouseRes.rows || []
        this.productOptions = productRes.rows || []
      })
    },
    getList() {
      this.loading = true
      listSaleOrder(this.addDateRange(this.queryParams, this.daterangeOrderDate, "OrderDate")).then(response => {
        this.saleOrderList = response.rows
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
        orderId: undefined,
        orderNo: undefined,
        customerId: undefined,
        warehouseId: undefined,
        salespersonId: undefined,
        salespersonName: undefined,
        orderDate: this.parseTime(new Date(), '{y}-{m}-{d}'),
        status: "draft",
        approvalStatus: "draft",
        outboundStatus: "pending",
        totalQty: 0,
        totalAmount: 0,
        discountAmount: 0,
        receivableAmount: 0,
        paidAmount: 0,
        remark: undefined,
        itemList: [],
        approvalLogList: []
      }
      this.checkedItemRows = []
      this.formReadonly = false
      this.resetForm("form")
    },
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    resetQuery() {
      this.daterangeOrderDate = []
      this.resetForm("queryForm")
      this.handleQuery()
    },
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.orderId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "新增销售订单"
    },
    clearRouteAction() {
      const query = { ...this.$route.query }
      delete query.action
      this.$router.replace({ path: this.$route.path, query }).catch(() => {})
    },
    handleDetail(row) {
      this.openForm(row.orderId, "销售订单详情", true)
    },
    handleUpdate(row) {
      const orderId = row && row.orderId ? row.orderId : this.ids[0]
      if (!orderId) {
        return
      }
      this.openForm(orderId, "修改销售订单", false)
    },
    openForm(orderId, title, readonly) {
      this.reset()
      getSaleOrder(orderId).then(response => {
        this.form = response.data
        if (!this.form.itemList) {
          this.form.itemList = []
        }
        if (!this.form.approvalLogList) {
          this.form.approvalLogList = []
        }
        this.repairItemLines()
        this.recalculateOrderAmount()
        this.formReadonly = readonly
        this.open = true
        this.title = title
      })
    },
    submitForm() {
      if (!this.form.itemList || this.form.itemList.length === 0) {
        this.$modal.msgError("请至少添加一条销售订单明细")
        return
      }
      this.$refs["form"].validate(valid => {
        if (!valid || !this.validateItemNumbers()) {
          return
        }
        this.recalculateOrderAmount()
        const request = this.form.orderId !== undefined ? updateSaleOrder(this.form) : addSaleOrder(this.form)
        request.then(() => {
          this.$modal.msgSuccess(this.form.orderId !== undefined ? "修改成功" : "新增成功")
          this.open = false
          this.getList()
        })
      })
    },
    validateItemNumbers() {
      if (!hasNonNegativeNumber(this.form.discountAmount)) {
        this.$modal.msgError("整单优惠必须为大于等于0的数字")
        return false
      }
      for (const [index, item] of (this.form.itemList || []).entries()) {
        const rowNo = item.lineNo || index + 1
        if (!item.productId) {
          this.$modal.msgError(`第${rowNo}行未选择商品`)
          return false
        }
        const qtyError = getPositiveQuantityError(item.qty, `第${rowNo}行销售数量`)
        if (qtyError) {
          this.$modal.msgError(qtyError)
          return false
        }
        if (!hasNonNegativeNumber(item.unitPrice)) {
          this.$modal.msgError(`第${rowNo}行销售单价必须为大于等于0的数字`)
          return false
        }
        if (!hasNonNegativeNumber(item.discountAmount)) {
          this.$modal.msgError(`第${rowNo}行优惠金额必须为大于等于0的数字`)
          return false
        }
        if (!hasNonNegativeNumber(item.taxAmount)) {
          this.$modal.msgError(`第${rowNo}行税额必须为大于等于0的数字`)
          return false
        }
      }
      return true
    },
    handleDelete(row) {
      const orderIds = row.orderId || this.ids
      this.$modal.confirm('是否确认删除销售订单编号为"' + orderIds + '"的数据项？').then(() => {
        return delSaleOrder(orderIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    handleSubmit(row) {
      this.$modal.confirm('是否确认提交销售订单"' + row.orderNo + '"？').then(() => {
        return submitSaleOrder(row.orderId)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("提交成功")
      }).catch(() => {})
    },
    handleApprove(row) {
      this.$prompt('请输入审批意见（可选）', '审批通过销售订单', {
        confirmButtonText: '通 过',
        cancelButtonText: '取 消',
        inputPlaceholder: '可填写本次审批说明',
        inputValidator: (value) => {
          if (value && value.trim().length > 500) {
            return '审批意见不能超过500个字符'
          }
          return true
        }
      }).then(({ value }) => {
        return approveSaleOrder(row.orderId, { opinion: value ? value.trim() : "" })
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("审批通过")
      }).catch(() => {})
    },
    handleReject(row) {
      this.$prompt('请输入驳回原因', '驳回销售订单', {
        confirmButtonText: '驳 回',
        cancelButtonText: '取 消',
        inputPlaceholder: '驳回原因将进入审批记录',
        inputValidator: (value) => {
          if (!value || !value.trim()) {
            return '驳回原因不能为空'
          }
          if (value.trim().length > 500) {
            return '驳回原因不能超过500个字符'
          }
          return true
        }
      }).then(({ value }) => {
        return rejectSaleOrder(row.orderId, { opinion: value.trim() })
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("已驳回")
      }).catch(() => {})
    },
    handleCreateOutbound(row) {
      this.$router.push({
        path: "/pet/sale/outbound",
        query: {
          action: "add",
          sourceOrderId: row.orderId
        }
      }).catch(() => {})
    },
    handleCreateReturn(row) {
      this.$router.push({
        path: "/pet/sale/return",
        query: {
          action: "add",
          sourceOrderId: row.orderId
        }
      }).catch(() => {})
    },
    handleExport() {
      this.download('pet/saleOrder/export', {
        ...this.addDateRange(this.queryParams, this.daterangeOrderDate, "OrderDate")
      }, `sale_order_${new Date().getTime()}.xlsx`)
    },
    handleAddItem() {
      this.form.itemList.push({
        lineNo: this.form.itemList.length + 1,
        productId: undefined,
        productCode: undefined,
        productName: undefined,
        specModel: undefined,
        unit: undefined,
        qty: 1,
        unitPrice: 0,
        discountAmount: 0,
        taxAmount: 0,
        lineAmount: 0,
        remark: undefined
      })
    },
    handleDeleteItem() {
      if (!this.checkedItemRows.length) {
        this.$modal.msgError("请先选择要删除的明细数据")
        return
      }
      this.form.itemList = this.form.itemList.filter(item => !this.checkedItemRows.includes(item))
      this.checkedItemRows = []
      this.repairItemLines()
      this.recalculateOrderAmount()
    },
    handleItemSelectionChange(selection) {
      this.checkedItemRows = selection
    },
    handleProductChange(row) {
      const product = this.productOptions.find(item => item.productId === row.productId)
      if (!product) {
        row.productCode = undefined
        row.productName = undefined
        row.specModel = undefined
        row.unit = undefined
        row.unitPrice = 0
      } else {
        row.productCode = product.productCode
        row.productName = product.productName
        row.specModel = product.specModel
        row.unit = product.unit
        row.unitPrice = product.wholesalePrice || product.retailPrice || 0
      }
      this.recalculateLine(row)
    },
    recalculateLine(row) {
      const qty = normalizeFixedNumber(row.qty, 3)
      const unitPrice = normalizeFixedNumber(row.unitPrice, 2)
      const discountAmount = normalizeFixedNumber(row.discountAmount, 2)
      const taxAmount = normalizeFixedNumber(row.taxAmount, 2)
      row.qty = qty
      row.unitPrice = unitPrice
      row.discountAmount = discountAmount
      row.taxAmount = taxAmount
      row.lineAmount = normalizeFixedNumber(qty * unitPrice - discountAmount + taxAmount, 2)
      this.recalculateOrderAmount()
    },
    recalculateOrderAmount() {
      let totalQty = 0
      let totalAmount = 0
      ;(this.form.itemList || []).forEach((item, index) => {
        item.lineNo = index + 1
        item.qty = normalizeFixedNumber(item.qty, 3)
        item.unitPrice = normalizeFixedNumber(item.unitPrice, 2)
        item.discountAmount = normalizeFixedNumber(item.discountAmount, 2)
        item.taxAmount = normalizeFixedNumber(item.taxAmount, 2)
        item.lineAmount = normalizeFixedNumber(item.qty * item.unitPrice - item.discountAmount + item.taxAmount, 2)
        totalQty += item.qty
        totalAmount += item.lineAmount
      })
      const orderDiscount = normalizeFixedNumber(this.form.discountAmount, 2)
      this.form.discountAmount = orderDiscount
      this.form.totalQty = normalizeFixedNumber(totalQty, 3)
      this.form.totalAmount = normalizeFixedNumber(totalAmount, 2)
      this.form.receivableAmount = normalizeFixedNumber(totalAmount - orderDiscount, 2)
    },
    repairItemLines() {
      ;(this.form.itemList || []).forEach((item, index) => {
        item.lineNo = index + 1
      })
    },
    canEdit(row) {
      return row.approvalStatus === "draft" || row.approvalStatus === "rejected"
    },
    canSubmit(row) {
      return this.canEdit(row)
    },
    canApprove(row) {
      return row.approvalStatus === "pending"
    },
    canCreateOutbound(row) {
      return row.approvalStatus === "approved" && row.outboundStatus !== "completed"
    },
    canCreateReturn(row) {
      return row.approvalStatus === "approved" && row.outboundStatus !== "pending"
    },
    productOptionLabel(product) {
      return product.productCode + " - " + product.productName
    },
    approvalActionLabel(action) {
      return {
        submit: "提交",
        approve: "通过",
        reject: "驳回"
      }[action] || action || "-"
    },
    approvalActionTagType(action) {
      return {
        submit: "warning",
        approve: "success",
        reject: "danger"
      }[action] || "info"
    },
    approvalStatusLabel(value) {
      return this.getOptionLabel(this.approvalStatusOptions, value)
    },
    latestRejectOpinion() {
      const logs = this.form.approvalLogList || []
      const latestRejectLog = logs.find(item => item.action === "reject" && item.opinion)
      return latestRejectLog ? latestRejectLog.opinion : ""
    },
    getOptionLabel(options, value) {
      const match = options.find(item => item.value === value)
      return match ? match.label : value || "-"
    },
    statusTagType(value) {
      return {
        draft: "info",
        submitted: "warning",
        approved: "success",
        rejected: "danger"
      }[value] || "info"
    },
    approvalTagType(value) {
      return {
        draft: "info",
        pending: "warning",
        approved: "success",
        rejected: "danger"
      }[value] || "info"
    },
    outboundTagType(value) {
      return {
        pending: "warning",
        partial: "info",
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

.approval-alert {
  margin-top: 16px;
}

.approval-history {
  margin-top: 16px;
}
</style>
