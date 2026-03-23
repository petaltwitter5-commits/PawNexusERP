<template>
  <div class="app-container pet-page">
    <el-form ref="queryForm" :model="queryParams" size="small" :inline="true" v-show="showSearch" label-width="88px">
      <el-form-item label="收入单号" prop="incomeNo">
        <el-input v-model="queryParams.incomeNo" placeholder="请输入收入单号" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="收入类型" prop="incomeType">
        <el-select v-model="queryParams.incomeType" placeholder="请选择收入类型" clearable style="width: 140px">
          <el-option v-for="item in incomeTypeOptions" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="收入项目" prop="subjectName">
        <el-input v-model="queryParams.subjectName" placeholder="请输入收入项目" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable style="width: 140px">
          <el-option v-for="item in statusOptions" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['pet:income:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['pet:income:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['pet:income:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['pet:income:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList" />
    </el-row>

    <el-table v-loading="loading" :data="incomeList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="收入ID" align="center" prop="incomeId" min-width="75" />
      <el-table-column label="收入单号" align="center" prop="incomeNo" min-width="100" />
      <el-table-column label="收入类型" align="center" prop="incomeType" min-width="80">
        <template slot-scope="scope">
          <span>{{ getTypeLabel(scope.row.incomeType) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="收入项目" align="center" prop="subjectName" min-width="100" :show-overflow-tooltip="true" />
      <el-table-column label="业务日期" align="center" prop="businessDate" min-width="80">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.businessDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="收款方式" align="center" prop="payMethod" min-width="80" />
      <el-table-column label="收入金额" align="center" prop="amount" min-width="80" />
      <el-table-column label="状态" align="center" prop="status" min-width="75">
        <template slot-scope="scope">
          <el-tag size="mini" :type="scope.row.status === 'confirmed' ? 'success' : 'info'">{{ getStatusLabel(scope.row.status) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" min-width="150">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['pet:income:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['pet:income:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total > 0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="760px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="98px">
        <el-row :gutter="16">
          <el-col :span="12">
            <el-form-item label="收入单号" prop="incomeNo">
              <el-input v-model="form.incomeNo" placeholder="不填则自动生成" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="收入类型" prop="incomeType">
              <el-select v-model="form.incomeType" placeholder="请选择收入类型" style="width: 100%">
                <el-option v-for="item in incomeTypeOptions" :key="item.value" :label="item.label" :value="item.value" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="收入项目" prop="subjectName">
              <el-input v-model="form.subjectName" placeholder="请输入收入项目" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="业务日期" prop="businessDate">
              <el-date-picker v-model="form.businessDate" type="date" value-format="yyyy-MM-dd" placeholder="请选择业务日期" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="收款方式" prop="payMethod">
              <el-select v-model="form.payMethod" placeholder="请选择收款方式" style="width: 100%">
                <el-option label="现金" value="CASH" />
                <el-option label="银行转账" value="BANK" />
                <el-option label="微信" value="WECHAT" />
                <el-option label="支付宝" value="ALIPAY" />
                <el-option label="其他" value="OTHER" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="收入金额" prop="amount">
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
import { listIncome, getIncome, addIncome, updateIncome, delIncome } from "@/api/pet/income"
import { hasPositiveNumber, normalizeFixedNumber } from "@/utils/petFormNumber"

export default {
  name: "PetFinanceIncome",
  data() {
    return {
      loading: false,
      showSearch: true,
      ids: [],
      single: true,
      multiple: true,
      total: 0,
      incomeList: [],
      title: "",
      open: false,
      incomeTypeOptions: [
        { label: "服务收入", value: "SERVICE" },
        { label: "返利收入", value: "REBATE" },
        { label: "其他收入", value: "OTHER" }
      ],
      statusOptions: [
        { label: "草稿", value: "draft" },
        { label: "已确认", value: "confirmed" }
      ],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        incomeNo: undefined,
        incomeType: undefined,
        subjectName: undefined,
        status: undefined
      },
      form: {},
      rules: {
        subjectName: [
          { required: true, message: "收入项目不能为空", trigger: "blur" }
        ],
        businessDate: [
          { required: true, message: "业务日期不能为空", trigger: "change" }
        ],
        amount: [
          { required: true, message: "收入金额不能为空", trigger: "blur" }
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
      listIncome(this.queryParams).then(response => {
        this.incomeList = response.rows || []
        this.total = response.total || 0
      }).finally(() => {
        this.loading = false
      })
    },
    reset() {
      this.form = {
        incomeId: undefined,
        incomeNo: undefined,
        incomeType: "SERVICE",
        subjectName: undefined,
        businessDate: this.parseTime(new Date(), '{y}-{m}-{d}'),
        payMethod: "BANK",
        amount: 0,
        status: "draft",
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
      this.ids = selection.map(item => item.incomeId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "新增其他收入"
    },
    handleUpdate(row) {
      this.reset()
      const incomeId = row.incomeId || this.ids[0]
      getIncome(incomeId).then(response => {
        this.form = response.data || {}
        this.open = true
        this.title = "修改其他收入"
      })
    },
    submitForm() {
      if (!hasPositiveNumber(this.form.amount)) {
        this.$refs["form"].validateField("amount")
        this.$modal.msgError("收入金额必须大于0")
        return
      }
      this.form.amount = normalizeFixedNumber(this.form.amount, 2)
      this.$refs["form"].validate(valid => {
        if (!valid) {
          return
        }
        const req = this.form.incomeId ? updateIncome(this.form) : addIncome(this.form)
        req.then(() => {
          this.$modal.msgSuccess(this.form.incomeId ? "修改成功" : "新增成功")
          this.open = false
          this.getList()
        })
      })
    },
    handleDelete(row) {
      const incomeIds = row.incomeId || this.ids
      this.$modal.confirm('是否确认删除其他收入编号为"' + incomeIds + '"的数据项？').then(() => {
        return delIncome(incomeIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    handleExport() {
      this.download('pet/income/export', {
        ...this.queryParams
      }, `other_income_${new Date().getTime()}.xlsx`)
    },
    getTypeLabel(value) {
      const opt = this.incomeTypeOptions.find(item => item.value === value)
      return opt ? opt.label : value || '-'
    },
    getStatusLabel(value) {
      const opt = this.statusOptions.find(item => item.value === value)
      return opt ? opt.label : value || '-'
    },
    cancel() {
      this.open = false
      this.reset()
    }
  }
}
</script>
