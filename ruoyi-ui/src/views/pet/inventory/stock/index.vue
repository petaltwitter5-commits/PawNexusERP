<template>
  <div class="app-container pet-page">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="88px">
      <el-form-item label="仓库" prop="warehouseId">
        <el-select v-model="queryParams.warehouseId" clearable filterable placeholder="请选择仓库" style="width: 180px">
          <el-option v-for="item in warehouseOptions" :key="item.warehouseId" :label="item.warehouseName" :value="item.warehouseId" />
        </el-select>
      </el-form-item>
      <el-form-item label="商品编码" prop="productCode">
        <el-input v-model="queryParams.productCode" placeholder="请输入商品编码" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="商品名称" prop="productName">
        <el-input v-model="queryParams.productName" placeholder="请输入商品名称" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="品牌" prop="brand">
        <el-input v-model="queryParams.brand" placeholder="请输入品牌" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="预警状态" prop="warningType">
        <el-select v-model="queryParams.warningType" clearable placeholder="请选择预警状态">
          <el-option v-for="item in warningOptions" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <div class="inventory-overview">
      <div class="inventory-overview__card">
        <span>库存 SKU</span>
        <strong>{{ summary.totalSku }}</strong>
        <p>当前库存台账记录数</p>
      </div>
      <div class="inventory-overview__card warn">
        <span>低库存</span>
        <strong>{{ summary.shortage }}</strong>
        <p>可用库存低于安全下限</p>
      </div>
      <div class="inventory-overview__card danger">
        <span>超储</span>
        <strong>{{ summary.overflow }}</strong>
        <p>当前库存高于安全上限</p>
      </div>
      <div class="inventory-overview__card">
        <span>库存货值</span>
        <strong>{{ formatCurrency(summary.stockAmount) }}</strong>
        <p>按移动平均成本估算</p>
      </div>
    </div>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['pet:stock:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="stockList">
      <el-table-column label="仓库编码" align="center" prop="warehouseCode" min-width="70" />
      <el-table-column label="仓库名称" align="center" prop="warehouseName" min-width="80" />
      <el-table-column label="商品编码" align="center" prop="productCode" min-width="80" />
      <el-table-column label="商品名称" align="center" prop="productName" min-width="80" :show-overflow-tooltip="true" />
      <el-table-column label="分类" align="center" prop="categoryName" min-width="80" :show-overflow-tooltip="true" />
      <el-table-column label="品牌" align="center" prop="brand" min-width="70" />
      <el-table-column label="规格" align="center" prop="specModel" min-width="80" :show-overflow-tooltip="true" />
      <el-table-column label="单位" align="center" prop="unit" min-width="60" />
      <el-table-column label="当前库存" align="center" prop="currentQty" min-width="70" />
      <el-table-column label="锁定库存" align="center" prop="lockedQty" min-width="70" />
      <el-table-column label="可用库存" align="center" prop="availableQty" min-width="70" />
      <el-table-column label="安全下限" align="center" prop="safeQtyMin" min-width="70" />
      <el-table-column label="安全上限" align="center" prop="safeQtyMax" min-width="70" />
      <el-table-column label="平均成本" align="center" prop="avgCost" min-width="70" />
      <el-table-column label="预警状态" align="center" min-width="70">
        <template slot-scope="scope">
          <el-tag size="mini" :type="warningTagType(scope.row)">{{ warningLabel(scope.row) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="最后异动" align="center" prop="lastTxnTime" min-width="90">
        <template slot-scope="scope">
          <span>{{ scope.row.lastTxnTime ? parseTime(scope.row.lastTxnTime) : '-' }}</span>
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
  </div>
</template>

<script>
import { listStock, getStockSummary } from "@/api/pet/stock"
import { listWarehouse } from "@/api/pet/warehouse"

export default {
  name: "PetInventoryStock",
  data() {
    return {
      loading: true,
      showSearch: true,
      total: 0,
      stockList: [],
      warehouseOptions: [],
      summary: {
        totalSku: 0,
        shortage: 0,
        overflow: 0,
        stockAmount: 0
      },
      warningOptions: [
        { value: "shortage", label: "低库存" },
        { value: "overflow", label: "超储" },
        { value: "normal", label: "正常" }
      ],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        warehouseId: undefined,
        productCode: undefined,
        productName: undefined,
        brand: undefined,
        warningType: undefined
      }
    }
  },
  created() {
    this.loadWarehouses()
    this.getList()
  },
  methods: {
    loadWarehouses() {
      listWarehouse({ pageNum: 1, pageSize: 1000, status: "0" }).then(response => {
        this.warehouseOptions = response.rows || []
      })
    },
    getList() {
      this.loading = true
      Promise.all([
        listStock(this.queryParams),
        getStockSummary(this.queryParams)
      ]).then(([listResponse, summaryResponse]) => {
        this.stockList = listResponse.rows || []
        this.total = listResponse.total || 0
        this.summary = this.normalizeSummary(summaryResponse.data)
        this.loading = false
      }).catch(() => {
        this.loading = false
      })
    },
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    resetQuery() {
      this.resetForm("queryForm")
      this.handleQuery()
    },
    handleExport() {
      this.download('pet/stock/export', {
        ...this.queryParams
      }, `inventory_stock_${new Date().getTime()}.xlsx`)
    },
    normalizeSummary(data) {
      return {
        totalSku: Number(data && data.totalSku ? data.totalSku : 0),
        shortage: Number(data && data.shortage ? data.shortage : 0),
        overflow: Number(data && data.overflow ? data.overflow : 0),
        stockAmount: Number(data && data.stockAmount ? data.stockAmount : 0)
      }
    },
    resolveWarningType(row) {
      const availableQty = Number(row.availableQty || 0)
      const currentQty = Number(row.currentQty || 0)
      const safeQtyMin = Number(row.safeQtyMin || 0)
      const safeQtyMax = Number(row.safeQtyMax || 0)
      if (safeQtyMin > 0 && availableQty < safeQtyMin) {
        return "shortage"
      }
      if (safeQtyMax > 0 && currentQty > safeQtyMax) {
        return "overflow"
      }
      return "normal"
    },
    warningLabel(row) {
      return {
        shortage: "低库存",
        overflow: "超储",
        normal: "正常"
      }[this.resolveWarningType(row)]
    },
    warningTagType(row) {
      return {
        shortage: "warning",
        overflow: "danger",
        normal: "success"
      }[this.resolveWarningType(row)]
    },
    formatCurrency(value) {
      return Number(value || 0).toFixed(2)
    }
  }
}
</script>

<style scoped>
.inventory-overview {
  display: grid;
  grid-template-columns: repeat(4, minmax(0, 1fr));
  gap: 16px;
  margin-bottom: 18px;
}

.inventory-overview__card {
  padding: 18px 20px;
  background: linear-gradient(135deg, #f6fbf8 0%, #eef7f2 100%);
  border: 1px solid #dceee1;
  border-radius: 12px;
}

.inventory-overview__card.warn {
  background: linear-gradient(135deg, #fff9ee 0%, #fff3db 100%);
  border-color: #f4e0a9;
}

.inventory-overview__card.danger {
  background: linear-gradient(135deg, #fff4f1 0%, #ffe4dc 100%);
  border-color: #f2c2b8;
}

.inventory-overview__card span {
  display: block;
  color: #6a7b70;
  font-size: 13px;
}

.inventory-overview__card strong {
  display: block;
  margin: 8px 0 6px;
  font-size: 28px;
  color: #173228;
  font-weight: 700;
}

.inventory-overview__card p {
  margin: 0;
  color: #7c8d83;
  font-size: 12px;
}

@media (max-width: 1200px) {
  .inventory-overview {
    grid-template-columns: repeat(2, minmax(0, 1fr));
  }
}

@media (max-width: 768px) {
  .inventory-overview {
    grid-template-columns: 1fr;
  }
}
</style>
