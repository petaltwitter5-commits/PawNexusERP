<template>
  <div class="app-container pet-page">
    <el-form ref="queryForm" :model="queryParams" size="small" :inline="true" v-show="showSearch" label-width="88px">
      <el-form-item label="仓库" prop="warehouseId">
        <el-select v-model="queryParams.warehouseId" clearable filterable placeholder="请选择仓库" style="width: 180px">
          <el-option v-for="item in warehouseOptions" :key="item.warehouseId" :label="item.warehouseName" :value="item.warehouseId" />
        </el-select>
      </el-form-item>
      <el-form-item label="商品编码" prop="productCode">
        <el-input v-model="queryParams.productCode" placeholder="请输入商品编码" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="业务日期">
        <el-date-picker
          v-model="daterangeBusinessTime"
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

    <div class="report-cards">
      <div class="report-card">
        <span>库存SKU</span>
        <strong>{{ summary.totalSku }}</strong>
      </div>
      <div class="report-card">
        <span>库存货值</span>
        <strong>{{ formatCurrency(summary.stockAmount) }}</strong>
      </div>
      <div class="report-card in">
        <span>入库总量</span>
        <strong>{{ formatQty(totalInQty) }}</strong>
      </div>
      <div class="report-card out">
        <span>出库总量</span>
        <strong>{{ formatQty(totalOutQty) }}</strong>
      </div>
    </div>

    <el-row :gutter="16" class="mb8">
      <el-col :span="12">
        <el-card shadow="never">
          <div slot="header">按业务类型汇总</div>
          <el-table :data="bizTypeSummary" size="mini" max-height="320">
            <el-table-column label="业务类型" prop="bizType" min-width="80" />
            <el-table-column label="入库量" prop="inQty" min-width="80" align="center" />
            <el-table-column label="出库量" prop="outQty" min-width="80" align="center" />
            <el-table-column label="净变化" prop="netQty" min-width="80" align="center" />
            <el-table-column label="金额" prop="amount" min-width="80" align="center" />
          </el-table>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card shadow="never">
          <div slot="header">TOP商品变动（按绝对值）</div>
          <el-table :data="topProductMovers" size="mini" max-height="320">
            <el-table-column label="商品编码" prop="productCode" min-width="80" />
            <el-table-column label="商品名称" prop="productName" min-width="90" :show-overflow-tooltip="true" />
            <el-table-column label="变动总量" prop="changeQty" min-width="80" align="center" />
            <el-table-column label="金额" prop="amount" min-width="80" align="center" />
          </el-table>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['pet:stockTxn:export']">导出流水</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getData" />
    </el-row>

    <el-table v-loading="loading" :data="txnList">
      <el-table-column label="业务时间" align="center" prop="businessTime" min-width="100">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.businessTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="业务类型" align="center" prop="bizType" min-width="80" />
      <el-table-column label="业务单号" align="center" prop="bizNo" min-width="100" />
      <el-table-column label="仓库" align="center" prop="warehouseName" min-width="80" />
      <el-table-column label="商品编码" align="center" prop="productCode" min-width="80" />
      <el-table-column label="商品名称" align="center" prop="productName" min-width="90" :show-overflow-tooltip="true" />
      <el-table-column label="方向" align="center" prop="direction" min-width="75">
        <template slot-scope="scope">
          <el-tag size="mini" :type="scope.row.direction === 'IN' ? 'success' : 'danger'">{{ scope.row.direction === 'IN' ? '入库' : '出库' }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="变动数量" align="center" prop="changeQty" min-width="80" />
      <el-table-column label="变动后数量" align="center" prop="qtyAfter" min-width="80" />
      <el-table-column label="金额" align="center" prop="amount" min-width="80" />
      <el-table-column label="操作人" align="center" prop="operatorName" min-width="80" />
    </el-table>

    <pagination
      v-show="total > 0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getData"
    />
  </div>
</template>

<script>
import { listStock, getStockSummary } from "@/api/pet/stock"
import { listStockTxn } from "@/api/pet/stockTxn"
import { listWarehouse } from "@/api/pet/warehouse"

export default {
  name: "PetInventoryReport",
  data() {
    return {
      loading: false,
      showSearch: true,
      warehouseOptions: [],
      daterangeBusinessTime: [],
      summary: {
        totalSku: 0,
        stockAmount: 0
      },
      txnList: [],
      total: 0,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        warehouseId: undefined,
        productCode: undefined
      }
    }
  },
  computed: {
    totalInQty() {
      return this.txnList
        .filter(item => item.direction === "IN")
        .reduce((sum, item) => sum + Number(item.changeQty || 0), 0)
    },
    totalOutQty() {
      return this.txnList
        .filter(item => item.direction === "OUT")
        .reduce((sum, item) => sum + Number(item.changeQty || 0), 0)
    },
    bizTypeSummary() {
      const map = {}
      this.txnList.forEach(item => {
        const key = item.bizType || "UNKNOWN"
        if (!map[key]) {
          map[key] = {
            bizType: key,
            inQty: 0,
            outQty: 0,
            netQty: 0,
            amount: 0
          }
        }
        const qty = Number(item.changeQty || 0)
        const amount = Number(item.amount || 0)
        if (item.direction === "IN") {
          map[key].inQty += qty
          map[key].netQty += qty
        } else {
          map[key].outQty += qty
          map[key].netQty -= qty
        }
        map[key].amount += amount
      })
      return Object.values(map).map(item => ({
        ...item,
        inQty: this.formatQty(item.inQty),
        outQty: this.formatQty(item.outQty),
        netQty: this.formatQty(item.netQty),
        amount: this.formatCurrency(item.amount)
      }))
    },
    topProductMovers() {
      const map = {}
      this.txnList.forEach(item => {
        const key = item.productCode || "UNKNOWN"
        if (!map[key]) {
          map[key] = {
            productCode: item.productCode,
            productName: item.productName,
            changeQty: 0,
            amount: 0
          }
        }
        map[key].changeQty += Math.abs(Number(item.changeQty || 0))
        map[key].amount += Number(item.amount || 0)
      })
      return Object.values(map)
        .sort((a, b) => b.changeQty - a.changeQty)
        .slice(0, 10)
        .map(item => ({
          ...item,
          changeQty: this.formatQty(item.changeQty),
          amount: this.formatCurrency(item.amount)
        }))
    }
  },
  created() {
    this.loadWarehouses()
    this.getData()
  },
  methods: {
    loadWarehouses() {
      listWarehouse({ pageNum: 1, pageSize: 1000, status: "0" }).then(response => {
        this.warehouseOptions = response.rows || []
      })
    },
    getData() {
      this.loading = true
      const txnParams = this.addDateRange({ ...this.queryParams }, this.daterangeBusinessTime, "BusinessTime")
      Promise.all([
        listStock({ ...this.queryParams, pageNum: 1, pageSize: 1 }),
        getStockSummary(this.queryParams),
        listStockTxn(txnParams)
      ]).then(([_, summaryResponse, txnResponse]) => {
        this.summary = {
          totalSku: Number(summaryResponse.data && summaryResponse.data.totalSku ? summaryResponse.data.totalSku : 0),
          stockAmount: Number(summaryResponse.data && summaryResponse.data.stockAmount ? summaryResponse.data.stockAmount : 0)
        }
        this.txnList = txnResponse.rows || []
        this.total = txnResponse.total || 0
      }).finally(() => {
        this.loading = false
      })
    },
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getData()
    },
    resetQuery() {
      this.daterangeBusinessTime = []
      this.resetForm("queryForm")
      this.handleQuery()
    },
    handleExport() {
      const txnParams = this.addDateRange({ ...this.queryParams }, this.daterangeBusinessTime, "BusinessTime")
      this.download("pet/stockTxn/export", txnParams, `inventory_txn_${new Date().getTime()}.xlsx`)
    },
    formatCurrency(value) {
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

.report-card.in {
  background: #edf8f2;
  border-color: #bfe2ce;
}

.report-card.out {
  background: #fff4f1;
  border-color: #edc8c0;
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
