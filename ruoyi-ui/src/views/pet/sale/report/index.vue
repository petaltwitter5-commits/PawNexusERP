<template>
  <div class="app-container pet-page">
    <el-form ref="queryForm" :model="queryParams" size="small" :inline="true" v-show="showSearch" label-width="88px">
      <el-form-item label="销售单号" prop="orderNo">
        <el-input v-model="queryParams.orderNo" placeholder="请输入销售单号" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="客户名称" prop="customerName">
        <el-input v-model="queryParams.customerName" placeholder="请输入客户名称" clearable
          @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="审批状态" prop="approvalStatus">
        <el-select v-model="queryParams.approvalStatus" clearable placeholder="请选择审批状态" style="width: 150px">
          <el-option v-for="item in approvalStatusOptions" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="订单日期">
        <el-date-picker v-model="daterangeOrderDate" style="width: 240px" value-format="yyyy-MM-dd" type="daterange"
          range-separator="-" start-placeholder="开始日期" end-placeholder="结束日期" />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <div class="report-cards">
      <div class="report-card">
        <span>订单数</span>
        <strong>{{ summary.orderCount }}</strong>
      </div>
      <div class="report-card">
        <span>销售总数量</span>
        <strong>{{ formatQty(summary.totalQty) }}</strong>
      </div>
      <div class="report-card amount">
        <span>销售总金额</span>
        <strong>{{ formatAmount(summary.totalAmount) }}</strong>
      </div>
      <div class="report-card receivable">
        <span>应收总金额</span>
        <strong>{{ formatAmount(summary.receivableAmount) }}</strong>
      </div>
    </div>

    <el-row :gutter="16" class="mb8">
      <el-col :span="12">
        <el-card shadow="never">
          <div slot="header">审批状态分布</div>
          <el-table :data="approvalSummary" size="mini" max-height="320">
            <el-table-column label="审批状态" prop="label" min-width="80" />
            <el-table-column label="订单数" prop="count" min-width="75" align="center" />
            <el-table-column label="金额" prop="amount" min-width="90" align="center" />
            <el-table-column label="应收" prop="receivable" min-width="90" align="center" />
          </el-table>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card shadow="never">
          <div slot="header">客户销售TOP10</div>
          <el-table :data="customerTop" size="mini" max-height="320">
            <el-table-column label="客户名称" prop="customerName" min-width="90" :show-overflow-tooltip="true" />
            <el-table-column label="订单数" prop="count" min-width="75" align="center" />
            <el-table-column label="销售金额" prop="amount" min-width="90" align="center" />
            <el-table-column label="应收金额" prop="receivable" min-width="90" align="center" />
          </el-table>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport"
          v-hasPermi="['pet:saleOrder:export']">导出明细</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getData" />
    </el-row>

    <el-table v-loading="loading" :data="detailList">
      <el-table-column label="销售单号" align="center" prop="orderNo" min-width="100" />
      <el-table-column label="客户名称" align="center" prop="customerName" min-width="90" :show-overflow-tooltip="true" />
      <el-table-column label="订单日期" align="center" prop="orderDate" min-width="80">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.orderDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="合计数量" align="center" prop="totalQty" min-width="80" />
      <el-table-column label="销售金额" align="center" prop="totalAmount" min-width="80" />
      <el-table-column label="应收金额" align="center" prop="receivableAmount" min-width="80" />
      <el-table-column label="审批状态" align="center" prop="approvalStatus" min-width="80">
        <template slot-scope="scope">
          <el-tag size="mini" :type="approvalTagType(scope.row.approvalStatus)">{{
            approvalLabel(scope.row.approvalStatus) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="单据状态" align="center" prop="status" min-width="80">
        <template slot-scope="scope">
          <el-tag size="mini" :type="statusTagType(scope.row.status)">{{
            statusLabel(scope.row.status) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="出库状态" align="center" prop="outboundStatus" min-width="80">
        <template slot-scope="scope">
          <el-tag size="mini" :type="outboundTagType(scope.row.outboundStatus)">{{
            outboundLabel(scope.row.outboundStatus) }}</el-tag>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total > 0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize"
      @pagination="getData" />
  </div>
</template>

<script>
import { listSaleOrder } from "@/api/pet/saleOrder"

export default {
  name: "PetSaleReport",
  data() {
    return {
      loading: false,
      showSearch: true,
      daterangeOrderDate: [],
      total: 0,
      detailList: [],
      statsRows: [],
      approvalStatusOptions: [
        { label: "待审批", value: "pending" },
        { label: "已通过", value: "approved" },
        { label: "已驳回", value: "rejected" }
      ],
      statusOptions: [
        { label: "草稿", value: "draft" },
        { label: "已提交", value: "submitted" },
        { label: "已审核", value: "approved" },
        { label: "已关闭", value: "closed" }
      ],
      outboundStatusOptions: [
        { label: "未出库", value: "pending" },
        { label: "部分出库", value: "partial" },
        { label: "已出库", value: "done" }
      ],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        orderNo: undefined,
        customerName: undefined,
        approvalStatus: undefined
      }
    }
  },
  computed: {
    summary() {
      return {
        orderCount: this.statsRows.length,
        totalQty: this.statsRows.reduce((sum, item) => sum + Number(item.totalQty || 0), 0),
        totalAmount: this.statsRows.reduce((sum, item) => sum + Number(item.totalAmount || 0), 0),
        receivableAmount: this.statsRows.reduce((sum, item) => sum + Number(item.receivableAmount || 0), 0)
      }
    },
    approvalSummary() {
      const map = {}
      this.statsRows.forEach(item => {
        const key = item.approvalStatus || "pending"
        if (!map[key]) {
          map[key] = { label: this.approvalLabel(key), count: 0, amount: 0, receivable: 0 }
        }
        map[key].count += 1
        map[key].amount += Number(item.totalAmount || 0)
        map[key].receivable += Number(item.receivableAmount || 0)
      })
      return Object.values(map).map(item => ({
        ...item,
        amount: this.formatAmount(item.amount),
        receivable: this.formatAmount(item.receivable)
      }))
    },
    customerTop() {
      const map = {}
      this.statsRows.forEach(item => {
        const key = item.customerName || "未命名客户"
        if (!map[key]) {
          map[key] = { customerName: key, count: 0, amount: 0, receivable: 0 }
        }
        map[key].count += 1
        map[key].amount += Number(item.totalAmount || 0)
        map[key].receivable += Number(item.receivableAmount || 0)
      })
      return Object.values(map)
        .sort((a, b) => b.amount - a.amount)
        .slice(0, 10)
        .map(item => ({
          ...item,
          amount: this.formatAmount(item.amount),
          receivable: this.formatAmount(item.receivable)
        }))
    }
  },
  created() {
    this.getData()
  },
  methods: {
    getData() {
      this.loading = true
      const detailParams = this.addDateRange({ ...this.queryParams }, this.daterangeOrderDate, "OrderDate")
      const statsParams = this.addDateRange({ ...this.queryParams, pageNum: 1, pageSize: 1000 }, this.daterangeOrderDate, "OrderDate")
      Promise.all([
        listSaleOrder(detailParams),
        listSaleOrder(statsParams)
      ]).then(([detailResponse, statsResponse]) => {
        this.detailList = detailResponse.rows || []
        this.total = detailResponse.total || 0
        this.statsRows = statsResponse.rows || []
      }).finally(() => {
        this.loading = false
      })
    },
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getData()
    },
    resetQuery() {
      this.daterangeOrderDate = []
      this.resetForm("queryForm")
      this.handleQuery()
    },
    handleExport() {
      const exportParams = this.addDateRange({ ...this.queryParams }, this.daterangeOrderDate, "OrderDate")
      this.download("pet/saleOrder/export", exportParams, `sale_report_${new Date().getTime()}.xlsx`)
    },
    approvalLabel(value) {
      const hit = this.approvalStatusOptions.find(item => item.value === value)
      return hit ? hit.label : (value || "未知")
    },
    statusLabel(value) {
      const hit = this.statusOptions.find(item => item.value === value)
      return hit ? hit.label : (value || "未知")
    },
    outboundLabel(value) {
      const hit = this.outboundStatusOptions.find(item => item.value === value)
      return hit ? hit.label : (value || "未知")
    },
    approvalTagType(value) {
      if (value === "approved") {
        return "success"
      }
      if (value === "rejected") {
        return "danger"
      }
      return "warning"
    },
    statusTagType(value) {
      if (value === "draft") {
        return "info"
      }
      if (value === "submitted") {
        return "warning"
      }
      if (value === "approved") {
        return "success"
      }
      if (value === "closed") {
        return "danger"
      }
      return "info"
    },
    outboundTagType(value) {
      if (value === "pending") {
        return "warning"
      }
      if (value === "partial") {
        return "info"
      }
      if (value === "done") {
        return "success"
      }
      return "info"
    },
    formatAmount(value) {
      return Number(value || 0).toFixed(2)
    },
    formatQty(value) {
      return Number(value || 0).toFixed(3)
    }
  }
}
</script>

<style scoped>
.report-cards {
  display: grid;
  grid-template-columns: repeat(4, minmax(0, 1fr));
  gap: 14px;
  margin-bottom: 16px;
}

.report-card {
  background: #f4faf6;
  border: 1px solid #dce8e0;
  border-radius: 10px;
  padding: 14px 16px;
}

.report-card.amount {
  background: #eef7ff;
  border-color: #c8def5;
}

.report-card.receivable {
  background: #fff6ee;
  border-color: #edd7c2;
}

.report-card span {
  color: #61756a;
  font-size: 13px;
}

.report-card strong {
  display: block;
  margin-top: 6px;
  font-size: 24px;
  color: #1c3a2d;
}

@media (max-width: 1200px) {
  .report-cards {
    grid-template-columns: repeat(2, minmax(0, 1fr));
  }
}

@media (max-width: 768px) {
  .report-cards {
    grid-template-columns: 1fr;
  }
}
</style>
