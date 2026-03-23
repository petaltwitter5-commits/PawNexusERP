<template>
  <div class="app-container pet-page">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="88px">
      <el-form-item label="出库单号" prop="outboundNo">
        <el-input v-model="queryParams.outboundNo" placeholder="请输入出库单号" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="销售单号" prop="saleOrderNo">
        <el-input v-model="queryParams.saleOrderNo" placeholder="请输入销售单号" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="客户名称" prop="customerName">
        <el-input v-model="queryParams.customerName" placeholder="请输入客户名称" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="单据状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择单据状态" clearable>
          <el-option v-for="item in statusOptions" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="出库日期">
        <el-date-picker
          v-model="daterangeOutboundDate"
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
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['pet:saleOutbound:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['pet:saleOutbound:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['pet:saleOutbound:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['pet:saleOutbound:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="saleOutboundList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <!-- <el-table-column label="出库单ID" align="center" prop="outboundId" width="100" /> -->
      <el-table-column label="出库单号" align="center" prop="outboundNo" width="180" />
      <el-table-column label="销售单号" align="center" prop="saleOrderNo" width="180" />
      <el-table-column label="客户名称" align="center" prop="customerName" min-width="160" :show-overflow-tooltip="true" />
      <el-table-column label="出库仓库" align="center" prop="warehouseName" width="140" />
      <el-table-column label="出库日期" align="center" prop="outboundDate" width="120">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.outboundDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="合计数量" align="center" prop="totalQty" min-width="80" />
      <el-table-column label="出库金额" align="center" prop="totalAmount" min-width="80" />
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
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" min-width="180">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-view" @click="handleDetail(scope.row)" v-hasPermi="['pet:saleOutbound:query']">详情</el-button>
          <el-button v-if="canEdit(scope.row)" size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['pet:saleOutbound:edit']">修改</el-button>
          <el-button v-if="canEdit(scope.row)" size="mini" type="text" icon="el-icon-upload2" @click="handleOutbound(scope.row)" v-hasPermi="['pet:saleOutbound:outbound']">执行出库</el-button>
          <el-button v-if="canEdit(scope.row)" size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['pet:saleOutbound:remove']">删除</el-button>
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
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-row :gutter="16">
          <el-col :span="8">
            <el-form-item label="出库单号" prop="outboundNo">
              <el-input v-model="form.outboundNo" disabled placeholder="保存后自动生成或可手工填写" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="来源销售单" prop="saleOrderId">
              <el-select v-model="form.saleOrderId" :disabled="formReadonly" filterable placeholder="请选择已审核销售单" style="width: 100%" @change="handleSourceOrderChange">
                <el-option v-for="item in saleOrderOptions" :key="item.orderId" :label="saleOrderOptionLabel(item)" :value="item.orderId" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="出库日期" prop="outboundDate">
              <el-date-picker
                v-model="form.outboundDate"
                :disabled="formReadonly"
                type="date"
                value-format="yyyy-MM-dd"
                placeholder="请选择出库日期"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="客户名称">
              <el-input v-model="form.customerName" disabled placeholder="选择来源销售单后自动带出" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="出库仓库">
              <el-input v-model="form.warehouseName" disabled placeholder="选择来源销售单后自动带出" />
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

        <el-divider content-position="center">销售出库明细</el-divider>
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
          <el-table-column label="剩余可出库" min-width="80">
            <template slot-scope="scope">
              <span>{{ formatAmount(scope.row.remainingQty, 3) }}</span>
            </template>
          </el-table-column>
          <el-table-column label="本次出库数量" min-width="90">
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
          <el-table-column label="销售单价" min-width="80">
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
          <div>来源销售单：{{ form.saleOrderNo || "-" }}</div>
          <div>合计数量：{{ formatAmount(form.totalQty, 3) }}</div>
          <div>出库金额：{{ formatAmount(form.totalAmount) }}</div>
          <div v-if="form.status">单据状态：{{ getOptionLabel(statusOptions, form.status) }}</div>
        </div>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button v-if="!formReadonly" type="primary" @click="submitForm">保 存</el-button>
        <el-button v-if="!formReadonly && form.outboundId && form.status === 'draft'" type="success" @click="submitOutbound">保存并出库</el-button>
        <el-button @click="cancel">{{ formReadonly ? '关 闭' : '取 消' }}</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listSaleOutbound, getSaleOutbound, delSaleOutbound, addSaleOutbound, updateSaleOutbound, executeSaleOutbound } from "@/api/pet/saleOutbound"
import { listSaleOrder, getSaleOrder } from "@/api/pet/saleOrder"
import { getPositiveQuantityError, hasNonNegativeNumber, hasPositiveNumber, normalizeFixedNumber } from "@/utils/petFormNumber"

export default {
  name: "PetSaleOutbound",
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
      saleOutboundList: [],
      saleOrderOptions: [],
      daterangeOutboundDate: [],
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
        outboundNo: undefined,
        saleOrderNo: undefined,
        customerName: undefined,
        status: undefined
      },
      form: {},
      rules: {
        saleOrderId: [
          { required: true, message: "来源销售单不能为空", trigger: "change" }
        ],
        outboundDate: [
          { required: true, message: "出库日期不能为空", trigger: "change" }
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
      listSaleOrder({ pageNum: 1, pageSize: 1000, approvalStatus: "approved" }).then(response => {
        this.saleOrderOptions = (response.rows || []).filter(item => item.outboundStatus !== "completed")
      })
    },
    getList() {
      this.loading = true
      listSaleOutbound(this.addDateRange(this.queryParams, this.daterangeOutboundDate, "OutboundDate")).then(response => {
        this.saleOutboundList = response.rows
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
        outboundId: undefined,
        outboundNo: undefined,
        saleOrderId: undefined,
        saleOrderNo: undefined,
        customerId: undefined,
        customerName: undefined,
        warehouseId: undefined,
        warehouseName: undefined,
        outboundDate: this.parseTime(new Date(), '{y}-{m}-{d}'),
        status: "draft",
        totalQty: 0,
        totalAmount: 0,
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
      this.daterangeOutboundDate = []
      this.resetForm("queryForm")
      this.handleQuery()
    },
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.outboundId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    handleAdd(sourceOrderId) {
      this.reset()
      this.open = true
      this.title = "新增销售出库单"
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
      this.openForm(row.outboundId, "销售出库单详情", true)
    },
    handleUpdate(row) {
      const outboundId = row && row.outboundId ? row.outboundId : this.ids[0]
      if (!outboundId) {
        return
      }
      this.openForm(outboundId, "修改销售出库单", false)
    },
    openForm(outboundId, title, readonly) {
      this.reset()
      getSaleOutbound(outboundId).then(response => {
        this.form = response.data
        if (!this.form.itemList) {
          this.form.itemList = []
        }
        this.ensureSaleOrderOption({
          orderId: this.form.saleOrderId,
          orderNo: this.form.saleOrderNo,
          customerName: this.form.customerName,
          outboundStatus: "partial"
        })
        this.decorateSourceItems(this.form.saleOrderId, true)
        this.recalculateForm()
        this.formReadonly = readonly
        this.open = true
        this.title = title
      })
    },
    handleSourceOrderChange(orderId) {
      if (!orderId) {
        this.form.saleOrderNo = undefined
        this.form.customerId = undefined
        this.form.customerName = undefined
        this.form.warehouseId = undefined
        this.form.warehouseName = undefined
        this.form.itemList = []
        this.recalculateForm()
        return
      }
      this.decorateSourceItems(orderId, false)
    },
    decorateSourceItems(orderId, preserveCurrent) {
      getSaleOrder(orderId).then(response => {
        const order = response.data || {}
        this.ensureSaleOrderOption(order)
        this.form.saleOrderId = order.orderId
        this.form.saleOrderNo = order.orderNo
        this.form.customerId = order.customerId
        this.form.customerName = order.customerName
        this.form.warehouseId = order.warehouseId
        this.form.warehouseName = order.warehouseName
        const currentMap = {}
        if (preserveCurrent) {
          ;(this.form.itemList || []).forEach(item => {
            currentMap[item.saleOrderItemId] = item
          })
        }
        const nextItems = (order.itemList || []).map(item => {
          const remainingQty = Number((Number(item.qty || 0) - Number(item.shippedQty || 0)).toFixed(3))
          const current = currentMap[item.itemId]
          const qty = current ? current.qty : remainingQty
          return {
            itemId: current ? current.itemId : undefined,
            outboundId: current ? current.outboundId : undefined,
            lineNo: current ? current.lineNo : undefined,
            saleOrderItemId: item.itemId,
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
        }).filter(item => item.remainingQty > 0 || currentMap[item.saleOrderItemId])
        this.form.itemList = nextItems
        if (!nextItems.length) {
          this.$modal.msgError("来源销售订单已没有可出库数量")
        }
        this.recalculateForm()
      })
    },
    ensureSaleOrderOption(order) {
      if (!order || !order.orderId) {
        return
      }
      const exists = this.saleOrderOptions.some(item => item.orderId === order.orderId)
      if (!exists) {
        this.saleOrderOptions.push({
          orderId: order.orderId,
          orderNo: order.orderNo,
          customerName: order.customerName,
          outboundStatus: order.outboundStatus
        })
      }
    },
    submitForm() {
      if (!this.hasValidItems()) {
        this.$modal.msgError("请至少保留一条有效的销售出库明细")
        return
      }
      this.$refs["form"].validate(valid => {
        if (!valid || !this.validateItems()) {
          return
        }
        this.recalculateForm()
        const request = this.form.outboundId !== undefined ? updateSaleOutbound(this.form) : addSaleOutbound(this.form)
        request.then(() => {
          this.$modal.msgSuccess(this.form.outboundId !== undefined ? "修改成功" : "新增成功")
          this.open = false
          this.getList()
          this.loadSourceOrders()
        })
      })
    },
    submitOutbound() {
      if (!this.hasValidItems()) {
        this.$modal.msgError("请至少保留一条有效的销售出库明细")
        return
      }
      this.$refs["form"].validate(valid => {
        if (!valid || !this.validateItems()) {
          return
        }
        this.recalculateForm()
        updateSaleOutbound(this.form).then(() => {
          return executeSaleOutbound(this.form.outboundId)
        }).then(() => {
          this.$modal.msgSuccess("保存并执行出库成功")
          this.open = false
          this.getList()
          this.loadSourceOrders()
        }).catch(() => {})
      })
    },
    handleDelete(row) {
      const outboundIds = row.outboundId || this.ids
      this.$modal.confirm('是否确认删除销售出库单编号为"' + outboundIds + '"的数据项？').then(() => {
        return delSaleOutbound(outboundIds)
      }).then(() => {
        this.getList()
        this.loadSourceOrders()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    handleOutbound(row) {
      this.$modal.confirm('是否确认执行销售出库单"' + row.outboundNo + '"？').then(() => {
        return executeSaleOutbound(row.outboundId)
      }).then(() => {
        this.getList()
        this.loadSourceOrders()
        this.$modal.msgSuccess("出库成功")
      }).catch(() => {})
    },
    handleExport() {
      this.download('pet/saleOutbound/export', {
        ...this.addDateRange(this.queryParams, this.daterangeOutboundDate, "OutboundDate")
      }, `sale_outbound_${new Date().getTime()}.xlsx`)
    },
    validateItems() {
      if (!this.form.itemList || this.form.itemList.length === 0) {
        this.$modal.msgError("请至少保留一条有效的销售出库明细")
        return false
      }
      for (const [index, item] of (this.form.itemList || []).entries()) {
        const rowNo = item.lineNo || index + 1
        if (!item.productId) {
          this.$modal.msgError(`第${rowNo}行未选择商品`)
          return false
        }
        const qtyError = getPositiveQuantityError(item.qty, `第${rowNo}行出库数量`)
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
    },
    hasValidItems() {
      return (this.form.itemList || []).some(item => hasPositiveNumber(item.qty))
    },
    canEdit(row) {
      return row.status === "draft"
    },
    saleOrderOptionLabel(order) {
      return `${order.orderNo} - ${order.customerName || '未指定客户'}`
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
