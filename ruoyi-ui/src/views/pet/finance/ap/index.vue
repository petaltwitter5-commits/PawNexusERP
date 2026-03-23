<template>
  <div class="app-container pet-page">
    <el-form ref="queryForm" :model="queryParams" size="small" :inline="true" v-show="showSearch" label-width="88px">
      <el-form-item label="应付单号" prop="billNo">
        <el-input v-model="queryParams.billNo" placeholder="请输入应付单号" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="来源单号" prop="sourceNo">
        <el-input v-model="queryParams.sourceNo" placeholder="请输入来源单号" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="供应商" prop="supplierName">
        <el-input v-model="queryParams.supplierName" placeholder="请输入供应商名称" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="请选择状态" clearable style="width: 140px">
          <el-option v-for="item in statusOptions" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="业务日期">
        <el-date-picker
          v-model="daterangeBillDate"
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
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['pet:ap:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList" />
    </el-row>

    <el-table v-loading="loading" :data="apBillList">
      <el-table-column label="应付单ID" align="center" prop="billId" min-width="75" />
      <el-table-column label="应付单号" align="center" prop="billNo" min-width="100" />
      <el-table-column label="来源单号" align="center" prop="sourceNo" min-width="100" />
      <el-table-column label="供应商名称" align="center" prop="supplierName" min-width="90" :show-overflow-tooltip="true" />
      <el-table-column label="业务日期" align="center" prop="billDate" min-width="80">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.billDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="到期日期" align="center" prop="dueDate" min-width="80">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.dueDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="原始金额" align="center" prop="originalAmount" min-width="80" />
      <el-table-column label="已核销" align="center" prop="settledAmount" min-width="80" />
      <el-table-column label="未核销" align="center" prop="balanceAmount" min-width="80" />
      <el-table-column label="状态" align="center" prop="status" min-width="80">
        <template slot-scope="scope">
          <el-tag size="mini" :type="statusTagType(scope.row.status)">{{ getStatusLabel(scope.row.status) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" min-width="160">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-view" @click="handleDetail(scope.row)" v-hasPermi="['pet:ap:query']">详情</el-button>
          <el-button v-if="canCreatePayment(scope.row)" size="mini" type="text" icon="el-icon-wallet" @click="handleCreatePayment(scope.row)" v-hasPermi="['pet:payment:add']">去付款</el-button>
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

    <el-dialog title="应付账款详情" :visible.sync="open" width="640px" append-to-body>
      <div class="detail-grid">
        <div>应付单号：{{ detail.billNo || '-' }}</div>
        <div>来源单号：{{ detail.sourceNo || '-' }}</div>
        <div>供应商名称：{{ detail.supplierName || '-' }}</div>
        <div>业务日期：{{ detail.billDate ? parseTime(detail.billDate, '{y}-{m}-{d}') : '-' }}</div>
        <div>到期日期：{{ detail.dueDate ? parseTime(detail.dueDate, '{y}-{m}-{d}') : '-' }}</div>
        <div>原始金额：{{ detail.originalAmount || 0 }}</div>
        <div>已核销：{{ detail.settledAmount || 0 }}</div>
        <div>未核销：{{ detail.balanceAmount || 0 }}</div>
        <div>状态：{{ getStatusLabel(detail.status) }}</div>
        <div>备注：{{ detail.remark || '-' }}</div>
      </div>
      <div slot="footer" class="dialog-footer">
        <el-button @click="open = false">关 闭</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listApBill } from "@/api/pet/ap"

export default {
  name: "PetFinanceAp",
  data() {
    return {
      loading: false,
      showSearch: true,
      total: 0,
      apBillList: [],
      daterangeBillDate: [],
      open: false,
      detail: {},
      statusOptions: [
        { label: "未核销", value: "open" },
        { label: "部分核销", value: "partial" },
        { label: "已关闭", value: "closed" }
      ],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        billNo: undefined,
        sourceNo: undefined,
        supplierName: undefined,
        status: undefined
      }
    }
  },
  created() {
    this.getList()
  },
  methods: {
    getList() {
      this.loading = true
      const params = Object.assign({}, this.queryParams)
      if (this.daterangeBillDate && this.daterangeBillDate.length === 2) {
        params.params = {
          beginBillDate: this.daterangeBillDate[0],
          endBillDate: this.daterangeBillDate[1]
        }
      }
      listApBill(params).then(response => {
        this.apBillList = response.rows || []
        this.total = response.total || 0
      }).finally(() => {
        this.loading = false
      })
    },
    resetQuery() {
      this.daterangeBillDate = []
      this.resetForm("queryForm")
      this.handleQuery()
    },
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    handleExport() {
      this.download("pet/ap/export", {
        ...this.queryParams,
        params: {
          beginBillDate: this.daterangeBillDate && this.daterangeBillDate[0],
          endBillDate: this.daterangeBillDate && this.daterangeBillDate[1]
        }
      }, `ap_bill_${new Date().getTime()}.xlsx`)
    },
    handleDetail(row) {
      this.detail = Object.assign({}, row)
      this.open = true
    },
    handleCreatePayment(row) {
      this.$router.push({
        path: "/pet/finance/payment",
        query: { action: "add", sourceId: row.sourceId }
      }).catch(() => {})
    },
    canCreatePayment(row) {
      return Number(row.balanceAmount || 0) > 0
    },
    getStatusLabel(value) {
      const option = this.statusOptions.find(item => item.value === value)
      return option ? option.label : value || "-"
    },
    statusTagType(value) {
      const tagMap = {
        open: "danger",
        partial: "warning",
        closed: "success"
      }
      return tagMap[value] || "info"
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
