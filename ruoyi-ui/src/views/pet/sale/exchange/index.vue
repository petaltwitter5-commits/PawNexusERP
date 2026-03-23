<template>
  <div class="app-container pet-page">
    <el-form ref="queryForm" :model="queryParams" size="small" :inline="true" v-show="showSearch" label-width="88px">
      <el-form-item label="换货单号" prop="exchangeNo">
        <el-input v-model="queryParams.exchangeNo" placeholder="请输入换货单号" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="原销售单号" prop="saleOrderNo">
        <el-input v-model="queryParams.saleOrderNo" placeholder="请输入原销售单号" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="客户名称" prop="customerName">
        <el-input v-model="queryParams.customerName" placeholder="请输入客户名称" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="审批状态" prop="approvalStatus">
        <el-select v-model="queryParams.approvalStatus" placeholder="请选择审批状态" clearable style="width: 140px">
          <el-option v-for="item in approvalStatusOptions" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['pet:saleExchange:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['pet:saleExchange:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['pet:saleExchange:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['pet:saleExchange:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList" />
    </el-row>

    <el-table v-loading="loading" :data="exchangeList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <!-- <el-table-column label="换货单ID" align="center" prop="exchangeId" width="100" /> -->
      <el-table-column label="换货单号" align="center" prop="exchangeNo" width="180" />
      <el-table-column label="原销售单号" align="center" prop="saleOrderNo" width="170" />
      <el-table-column label="客户名称" align="center" prop="customerName" min-width="140" :show-overflow-tooltip="true" />
      <el-table-column label="换货模式" align="center" prop="exchangeMode" width="130">
        <template slot-scope="scope">
          <span>{{ getModeLabel(scope.row.exchangeMode) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="换货日期" align="center" prop="exchangeDate" min-width="80">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.exchangeDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="退回金额" align="center" prop="returnAmount" min-width="80" />
      <el-table-column label="换出金额" align="center" prop="exchangeAmount" min-width="80" />
      <el-table-column label="差价金额" align="center" prop="differenceAmount" min-width="80" />
      <el-table-column label="审批状态" align="center" prop="approvalStatus" min-width="80">
        <template slot-scope="scope">
          <el-tag size="mini" :type="approvalTagType(scope.row.approvalStatus)">{{ getApprovalLabel(scope.row.approvalStatus) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" min-width="180">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['pet:saleExchange:edit']">修改</el-button>
          <el-button v-if="scope.row.approvalStatus === 'draft'" size="mini" type="text" icon="el-icon-circle-check" @click="handleApprove(scope.row)" v-hasPermi="['pet:saleExchange:approve']">通过</el-button>
          <el-button v-if="scope.row.approvalStatus === 'draft'" size="mini" type="text" icon="el-icon-circle-close" @click="handleReject(scope.row)" v-hasPermi="['pet:saleExchange:reject']">驳回</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['pet:saleExchange:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total > 0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="760px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="98px">
        <el-row :gutter="16">
          <el-col :span="12">
            <el-form-item label="换货单号" prop="exchangeNo">
              <el-input v-model="form.exchangeNo" placeholder="不填则自动生成" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="原销售单号" prop="saleOrderNo">
              <el-input v-model="form.saleOrderNo" placeholder="请输入原销售单号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="客户ID" prop="customerId">
              <el-input-number v-model="form.customerId" :precision="0" :min="1" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="客户名称" prop="customerName">
              <el-input v-model="form.customerName" placeholder="请输入客户名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="换货模式" prop="exchangeMode">
              <el-select v-model="form.exchangeMode" placeholder="请选择换货模式" style="width: 100%">
                <el-option label="先退后换" value="return_then_exchange" />
                <el-option label="直接换货" value="direct_exchange" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="换货日期" prop="exchangeDate">
              <el-date-picker v-model="form.exchangeDate" type="date" value-format="yyyy-MM-dd" placeholder="请选择换货日期" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="退回金额" prop="returnAmount">
              <el-input-number v-model="form.returnAmount" :min="0" :precision="2" controls-position="right" style="width: 100%" @change="recalculateDifference" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="换出金额" prop="exchangeAmount">
              <el-input-number v-model="form.exchangeAmount" :min="0" :precision="2" controls-position="right" style="width: 100%" @change="recalculateDifference" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="差价金额" prop="differenceAmount">
              <el-input-number v-model="form.differenceAmount" :min="-999999999" :precision="2" controls-position="right" style="width: 100%" :disabled="true" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" :rows="3" placeholder="请输入备注" />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listSaleExchange, getSaleExchange, addSaleExchange, updateSaleExchange, delSaleExchange, approveSaleExchange, rejectSaleExchange } from "@/api/pet/saleExchange"
import { hasNonNegativeNumber, hasPositiveInteger, normalizeFixedNumber, normalizeNumber } from "@/utils/petFormNumber"

export default {
  name: "PetSaleExchange",
  data() {
    return {
      loading: false,
      showSearch: true,
      ids: [],
      single: true,
      multiple: true,
      total: 0,
      exchangeList: [],
      title: "",
      open: false,
      approvalStatusOptions: [
        { label: "草稿", value: "draft" },
        { label: "已通过", value: "approved" },
        { label: "已驳回", value: "rejected" }
      ],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        exchangeNo: undefined,
        saleOrderNo: undefined,
        customerName: undefined,
        approvalStatus: undefined
      },
      form: {},
      rules: {
        customerId: [
          { required: true, message: "客户ID不能为空", trigger: "blur" }
        ],
        customerName: [
          { required: true, message: "客户名称不能为空", trigger: "blur" }
        ],
        exchangeDate: [
          { required: true, message: "换货日期不能为空", trigger: "change" }
        ]
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    getList() {
      this.loading = true
      listSaleExchange(this.queryParams).then(response => {
        this.exchangeList = response.rows || []
        this.total = response.total || 0
      }).finally(() => {
        this.loading = false
      })
    },
    reset() {
      this.form = {
        exchangeId: undefined,
        exchangeNo: undefined,
        saleOrderId: undefined,
        saleOrderNo: undefined,
        customerId: undefined,
        customerName: undefined,
        warehouseId: undefined,
        warehouseName: undefined,
        exchangeMode: "return_then_exchange",
        exchangeDate: this.parseTime(new Date(), '{y}-{m}-{d}'),
        returnAmount: 0,
        exchangeAmount: 0,
        differenceAmount: 0,
        remark: undefined
      }
      this.resetForm("form")
    },
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    resetQuery() {
      this.resetForm("queryForm")
      this.handleQuery()
    },
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.exchangeId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "新增销售换货单"
    },
    handleUpdate(row) {
      this.reset()
      const exchangeId = row.exchangeId || this.ids[0]
      getSaleExchange(exchangeId).then(response => {
        this.form = response.data || {}
        this.open = true
        this.title = "修改销售换货单"
      })
    },
    submitForm() {
      if (!hasPositiveInteger(this.form.customerId)) {
        this.$refs["form"].validateField("customerId")
        this.$modal.msgError("客户ID必须为正整数")
        return
      }
      if (!hasNonNegativeNumber(this.form.returnAmount)) {
        this.$modal.msgError("退回金额必须为大于等于0的数字")
        return
      }
      if (!hasNonNegativeNumber(this.form.exchangeAmount)) {
        this.$modal.msgError("换出金额必须为大于等于0的数字")
        return
      }
      this.form.customerId = normalizeNumber(this.form.customerId)
      this.form.returnAmount = normalizeFixedNumber(this.form.returnAmount, 2)
      this.form.exchangeAmount = normalizeFixedNumber(this.form.exchangeAmount, 2)
      this.$refs["form"].validate(valid => {
        if (!valid) {
          return
        }
        this.recalculateDifference()
        const req = this.form.exchangeId ? updateSaleExchange(this.form) : addSaleExchange(this.form)
        req.then(() => {
          this.$modal.msgSuccess(this.form.exchangeId ? "修改成功" : "新增成功")
          this.open = false
          this.getList()
        })
      })
    },
    handleDelete(row) {
      const exchangeIds = row.exchangeId || this.ids
      this.$modal.confirm('是否确认删除销售换货单编号为"' + exchangeIds + '"的数据项？').then(() => {
        return delSaleExchange(exchangeIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    handleApprove(row) {
      this.$modal.confirm('确认审核通过该换货单吗？').then(() => {
        return approveSaleExchange(row.exchangeId)
      }).then(() => {
        this.$modal.msgSuccess("审核成功")
        this.getList()
      }).catch(() => {})
    },
    handleReject(row) {
      this.$modal.confirm('确认驳回该换货单吗？').then(() => {
        return rejectSaleExchange(row.exchangeId)
      }).then(() => {
        this.$modal.msgSuccess("驳回成功")
        this.getList()
      }).catch(() => {})
    },
    handleExport() {
      this.download('pet/saleExchange/export', {
        ...this.queryParams
      }, `sale_exchange_${new Date().getTime()}.xlsx`)
    },
    recalculateDifference() {
      const returnAmount = normalizeFixedNumber(this.form.returnAmount, 2)
      const exchangeAmount = normalizeFixedNumber(this.form.exchangeAmount, 2)
      this.form.returnAmount = returnAmount
      this.form.exchangeAmount = exchangeAmount
      this.form.differenceAmount = normalizeFixedNumber(exchangeAmount - returnAmount, 2)
    },
    getModeLabel(value) {
      return {
        return_then_exchange: '先退后换',
        direct_exchange: '直接换货'
      }[value] || value || '-'
    },
    getApprovalLabel(value) {
      const opt = this.approvalStatusOptions.find(item => item.value === value)
      return opt ? opt.label : value || '-'
    },
    approvalTagType(value) {
      const map = {
        draft: 'info',
        approved: 'success',
        rejected: 'danger'
      }
      return map[value] || 'info'
    },
    cancel() {
      this.open = false
      this.reset()
    }
  }
}
</script>
