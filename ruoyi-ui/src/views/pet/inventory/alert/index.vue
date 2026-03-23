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
      <el-form-item label="商品名称" prop="productName">
        <el-input v-model="queryParams.productName" placeholder="请输入商品名称" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="预警类型" prop="warningType">
        <el-select v-model="queryParams.warningType" clearable placeholder="请选择预警类型" style="width: 140px">
          <el-option label="低库存" value="shortage" />
          <el-option label="超储" value="overflow" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <div class="alert-overview">
      <div class="alert-overview__item warning">
        <span>低库存预警</span>
        <strong>{{ shortageCount }}</strong>
      </div>
      <div class="alert-overview__item danger">
        <span>超储预警</span>
        <strong>{{ overflowCount }}</strong>
      </div>
      <div class="alert-overview__item">
        <span>待处理总数</span>
        <strong>{{ totalAlerts }}</strong>
      </div>
    </div>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['pet:stock:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList" />
    </el-row>

    <el-table v-loading="loading" :data="alertList">
      <el-table-column label="仓库" align="center" prop="warehouseName" min-width="90" />
      <el-table-column label="商品编码" align="center" prop="productCode" min-width="90" />
      <el-table-column label="商品名称" align="center" prop="productName" min-width="100" :show-overflow-tooltip="true" />
      <el-table-column label="品牌" align="center" prop="brand" min-width="80" />
      <el-table-column label="规格" align="center" prop="specModel" min-width="80" :show-overflow-tooltip="true" />
      <el-table-column label="可用库存" align="center" prop="availableQty" min-width="80" />
      <el-table-column label="下限" align="center" prop="safeQtyMin" min-width="75" />
      <el-table-column label="上限" align="center" prop="safeQtyMax" min-width="75" />
      <el-table-column label="预警类型" align="center" min-width="75">
        <template slot-scope="scope">
          <el-tag size="mini" :type="warningTagType(scope.row)">{{ warningLabel(scope.row) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="建议处理" align="center" min-width="110">
        <template slot-scope="scope">
          <span v-if="resolveWarningType(scope.row) === 'shortage'">建议补货或调拨调入</span>
          <span v-else>建议促销出清或调拨调出</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" min-width="150">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-truck" @click="handleProcess(scope.row)">去处理</el-button>
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>

<script>
import { listStock } from "@/api/pet/stock"
import { listWarehouse } from "@/api/pet/warehouse"

export default {
  name: "PetInventoryAlert",
  data() {
    return {
      loading: false,
      showSearch: true,
      stockList: [],
      warehouseOptions: [],
      queryParams: {
        pageNum: 1,
        pageSize: 1000,
        warehouseId: undefined,
        productCode: undefined,
        productName: undefined,
        warningType: undefined
      }
    }
  },
  computed: {
    alertList() {
      const list = this.stockList.filter(item => this.resolveWarningType(item) !== "normal")
      if (!this.queryParams.warningType) {
        return list
      }
      return list.filter(item => this.resolveWarningType(item) === this.queryParams.warningType)
    },
    shortageCount() {
      return this.stockList.filter(item => this.resolveWarningType(item) === "shortage").length
    },
    overflowCount() {
      return this.stockList.filter(item => this.resolveWarningType(item) === "overflow").length
    },
    totalAlerts() {
      return this.shortageCount + this.overflowCount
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
      listStock(this.queryParams).then(response => {
        this.stockList = response.rows || []
      }).finally(() => {
        this.loading = false
      })
    },
    handleQuery() {
      this.getList()
    },
    resetQuery() {
      this.resetForm("queryForm")
      this.getList()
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
    handleProcess(row) {
      if (this.resolveWarningType(row) === "shortage") {
        this.$router.push({ path: "/pet/purchase/order", query: { action: "add" } }).catch(() => {})
        return
      }
      this.$router.push({ path: "/pet/inventory/transfer", query: { action: "add" } }).catch(() => {})
    },
    handleExport() {
      this.download("pet/stock/export", {
        ...this.queryParams,
        warningType: undefined
      }, `inventory_alert_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>

<style scoped>
.alert-overview {
  display: grid;
  grid-template-columns: repeat(3, minmax(0, 1fr));
  gap: 14px;
  margin-bottom: 16px;
}

.alert-overview__item {
  padding: 14px 16px;
  border-radius: 10px;
  border: 1px solid #dce6df;
  background: #f6fbf8;
}

.alert-overview__item.warning {
  border-color: #f3dba7;
  background: #fff8ea;
}

.alert-overview__item.danger {
  border-color: #efc5bc;
  background: #fff3f0;
}

.alert-overview__item span {
  color: #607268;
  font-size: 13px;
}

.alert-overview__item strong {
  display: block;
  margin-top: 6px;
  color: #1d3a2e;
  font-size: 24px;
}

@media (max-width: 768px) {
  .alert-overview {
    grid-template-columns: 1fr;
  }
}
</style>
