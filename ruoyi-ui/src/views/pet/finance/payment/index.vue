<template>
  <div class="app-container pet-page">
    <el-form ref="queryForm" :model="queryParams" size="small" :inline="true" v-show="showSearch" label-width="88px">
      <el-form-item label="付款单号" prop="paymentNo">
        <el-input v-model="queryParams.paymentNo" placeholder="请输入付款单号" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="来源单号" prop="sourceNo">
        <el-input v-model="queryParams.sourceNo" placeholder="请输入来源单号" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="供应商" prop="supplierName">
        <el-input v-model="queryParams.supplierName" placeholder="请输入供应商" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable style="width: 140px">
          <el-option v-for="item in statusOptions" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="付款日期">
        <el-date-picker
          v-model="daterangePaymentDate"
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
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['pet:payment:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['pet:payment:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['pet:payment:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['pet:payment:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList" />
    </el-row>

    <el-table v-loading="loading" :data="paymentList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="付款单ID" align="center" prop="paymentId" min-width="75" />
      <el-table-column label="付款单号" align="center" prop="paymentNo" min-width="100" />
      <el-table-column label="来源类型" align="center" prop="sourceType" min-width="80" />
      <el-table-column label="来源单号" align="center" prop="sourceNo" min-width="100" />
      <el-table-column label="供应商" align="center" prop="supplierName" min-width="90" :show-overflow-tooltip="true" />
      <el-table-column label="付款日期" align="center" prop="paymentDate" min-width="80">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.paymentDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="付款方式" align="center" prop="payMethod" min-width="80" />
      <el-table-column label="付款金额" align="center" prop="amount" min-width="80" />
      <el-table-column label="已核销" align="center" prop="settledAmount" min-width="80" />
      <el-table-column label="状态" align="center" prop="status" min-width="80">
        <template slot-scope="scope">
          <el-tag size="mini" :type="statusTagType(scope.row.status)">{{ getStatusLabel(scope.row.status) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" min-width="180">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-view" @click="handleDetail(scope.row)" v-hasPermi="['pet:payment:query']">详情</el-button>
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['pet:payment:edit']">修改</el-button>
          <el-button v-if="canSettle(scope.row)" size="mini" type="text" icon="el-icon-circle-check" @click="handleSettle(scope.row)" v-hasPermi="['pet:payment:settle']">核销</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['pet:payment:remove']">删除</el-button>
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

    <el-dialog :title="title" :visible.sync="open" width="760px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="98px">
        <el-row :gutter="16">
          <el-col :span="12">
            <el-form-item label="付款单号" prop="paymentNo">
              <el-input v-model="form.paymentNo" placeholder="请输入付款单号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="来源类型" prop="sourceType">
              <el-select v-model="form.sourceType" placeholder="请选择来源类型" style="width: 100%">
                <el-option label="采购入库" value="purchase_receipt" />
                <el-option label="采购退货" value="purchase_return" />
                <el-option label="其他" value="other" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="来源单据ID" prop="sourceId">
              <el-input-number v-model="form.sourceId" :min="1" :precision="0" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="来源单号" prop="sourceNo">
              <el-input v-model="form.sourceNo" placeholder="请输入来源单号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="供应商" prop="supplierName">
              <el-input v-model="form.supplierName" placeholder="请输入供应商" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="采购员" prop="purchaserName">
              <el-input v-model="form.purchaserName" placeholder="请输入采购员" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="付款日期" prop="paymentDate">
              <el-date-picker
                v-model="form.paymentDate"
                type="date"
                value-format="yyyy-MM-dd"
                placeholder="请选择付款日期"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="付款方式" prop="payMethod">
              <el-select v-model="form.payMethod" placeholder="请选择付款方式" style="width: 100%">
                <el-option label="现金" value="cash" />
                <el-option label="银行转账" value="bank" />
                <el-option label="微信" value="wechat" />
                <el-option label="支付宝" value="alipay" />
                <el-option label="其他" value="other" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="付款金额" prop="amount">
              <el-input-number v-model="form.amount" :min="0" :precision="2" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="状态" prop="status">
              <el-select v-model="form.status" placeholder="请选择状态" style="width: 100%">
                <el-option v-for="item in statusOptions" :key="item.value" :label="item.label" :value="item.value" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" :rows="2" placeholder="请输入备注" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>

    <el-dialog title="付款单详情" :visible.sync="detailOpen" width="640px" append-to-body>
      <div class="detail-grid">
        <div>付款单号：{{ detail.paymentNo || '-' }}</div>
        <div>来源类型：{{ detail.sourceType || '-' }}</div>
        <div>来源单号：{{ detail.sourceNo || '-' }}</div>
        <div>供应商：{{ detail.supplierName || '-' }}</div>
        <div>采购员：{{ detail.purchaserName || '-' }}</div>
        <div>付款日期：{{ detail.paymentDate ? parseTime(detail.paymentDate, '{y}-{m}-{d}') : '-' }}</div>
        <div>付款金额：{{ detail.amount || 0 }}</div>
        <div>已核销：{{ detail.settledAmount || 0 }}</div>
        <div>状态：{{ getStatusLabel(detail.status) }}</div>
        <div>备注：{{ detail.remark || '-' }}</div>
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button @click="detailOpen = false">关 闭</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listPaymentOrder, getPaymentOrder, addPaymentOrder, updatePaymentOrder, delPaymentOrder, settlePaymentOrder } from "@/api/pet/payment"
import { hasPositiveInteger, hasPositiveNumber, normalizeFixedNumber } from "@/utils/petFormNumber"

export default {
  name: "PetFinancePayment",
  watch: {
    "$route.query.action": {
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
      loading: false,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      paymentList: [],
      daterangePaymentDate: [],
      title: "",
      open: false,
      detailOpen: false,
      detail: {},
      statusOptions: [
        { label: "未核销", value: "open" },
        { label: "部分核销", value: "partial" },
        { label: "已关闭", value: "closed" }
      ],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        paymentNo: undefined,
        sourceNo: undefined,
        supplierName: undefined,
        status: undefined
      },
      form: {},
      rules: {
        sourceId: [
          { required: true, message: "来源单据ID不能为空", trigger: "blur" }
        ],
        paymentDate: [
          { required: true, message: "付款日期不能为空", trigger: "change" }
        ],
        amount: [
          { required: true, message: "付款金额不能为空", trigger: "blur" }
        ]
      }
    }
  },
  created() {
    this.rules.sourceId.unshift(
      { validator: this.validatePositiveSourceId, trigger: "blur" },
      { validator: this.validatePositiveSourceId, trigger: "change" }
    )
    this.rules.amount.unshift(
      { validator: this.validatePositiveAmount, trigger: "blur" },
      { validator: this.validatePositiveAmount, trigger: "change" }
    )
    this.getList()
  },
  methods: {
    validatePositiveSourceId(rule, value, callback) {
      if (value === undefined || value === null || value === "") {
        callback()
        return
      }
      if (!hasPositiveInteger(value)) {
        callback(new Error("来源单据ID必须为正整数"))
        return
      }
      callback()
    },
    validatePositiveAmount(rule, value, callback) {
      if (value === undefined || value === null || value === "") {
        callback()
        return
      }
      if (!hasPositiveNumber(value)) {
        callback(new Error("付款金额必须大于0"))
        return
      }
      callback()
    },
    getList() {
      this.loading = true
      const params = this.addDateRange({ ...this.queryParams }, this.daterangePaymentDate, "PaymentDate")
      listPaymentOrder(params).then(response => {
        this.paymentList = response.rows || []
        this.total = response.total || 0
      }).finally(() => {
        this.loading = false
      })
    },
    reset() {
      this.form = {
        paymentId: undefined,
        paymentNo: undefined,
        sourceType: "purchase_receipt",
        sourceId: hasPositiveInteger(this.$route.query.sourceId) ? Number(this.$route.query.sourceId) : undefined,
        sourceNo: undefined,
        supplierName: undefined,
        purchaserName: undefined,
        paymentDate: this.parseTime(new Date(), '{y}-{m}-{d}'),
        payMethod: "bank",
        amount: undefined,
        settledAmount: 0,
        status: "open",
        remark: undefined
      }
      this.resetForm("form")
    },
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    resetQuery() {
      this.daterangePaymentDate = []
      this.resetForm("queryForm")
      this.handleQuery()
    },
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.paymentId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "新增付款单"
    },
    handleUpdate(row) {
      this.reset()
      const paymentId = row.paymentId || this.ids[0]
      getPaymentOrder(paymentId).then(response => {
        this.form = response.data || {}
        this.open = true
        this.title = "修改付款单"
      })
    },
    submitForm() {
      if (!hasPositiveInteger(this.form.sourceId)) {
        this.$refs["form"].validateField("sourceId")
        this.$modal.msgError("来源单据ID必须为正整数")
        return
      }
      if (!hasPositiveNumber(this.form.amount)) {
        this.$refs["form"].validateField("amount")
        this.$modal.msgError("付款金额必须大于0")
        return
      }
      this.form.sourceId = Number(this.form.sourceId)
      this.form.amount = normalizeFixedNumber(this.form.amount, 2)
      this.$refs["form"].validate(valid => {
        if (!valid) {
          return
        }
        const req = this.form.paymentId ? updatePaymentOrder(this.form) : addPaymentOrder(this.form)
        req.then(() => {
          this.$modal.msgSuccess(this.form.paymentId ? "修改成功" : "新增成功")
          this.open = false
          this.getList()
        })
      })
    },
    handleDelete(row) {
      const paymentIds = row.paymentId || this.ids
      this.$modal.confirm("是否确认删除付款单编号为\"" + paymentIds + "\"的数据项？").then(() => {
        return delPaymentOrder(paymentIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    handleExport() {
      this.download("pet/payment/export", {
        ...this.queryParams,
        params: {
          beginPaymentDate: this.daterangePaymentDate && this.daterangePaymentDate[0],
          endPaymentDate: this.daterangePaymentDate && this.daterangePaymentDate[1]
        }
      }, `payment_${new Date().getTime()}.xlsx`)
    },
    handleSettle(row) {
      this.$modal.confirm("确认执行核销吗？").then(() => {
        return settlePaymentOrder(row.paymentId)
      }).then(() => {
        this.$modal.msgSuccess("核销成功")
        this.getList()
      }).catch(() => {})
    },
    handleDetail(row) {
      getPaymentOrder(row.paymentId).then(response => {
        this.detail = response.data || {}
        this.detailOpen = true
      })
    },
    canSettle(row) {
      return row && row.status !== "closed"
    },
    getStatusLabel(value) {
      const found = this.statusOptions.find(item => item.value === value)
      return found ? found.label : value || "-"
    },
    statusTagType(value) {
      const map = {
        open: "danger",
        partial: "warning",
        closed: "success"
      }
      return map[value] || "info"
    },
    cancel() {
      this.open = false
      this.reset()
    },
    clearRouteAction() {
      this.$router.replace({ path: this.$route.path, query: {} }).catch(() => {})
    }
  }
}
</script>

<style lang="scss" scoped>
.detail-grid {
  display: grid;
  grid-template-columns: repeat(2, minmax(0, 1fr));
  gap: 14px 18px;
  font-size: 13px;
  color: #606266;
}

@media (max-width: 768px) {
  .detail-grid {
    grid-template-columns: 1fr;
  }
}
</style>
