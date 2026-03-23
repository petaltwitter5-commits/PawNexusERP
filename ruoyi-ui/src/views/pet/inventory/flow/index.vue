<template>
  <div class="app-container pet-page">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="88px">
      <el-form-item label="业务类型" prop="bizType">
        <el-select v-model="queryParams.bizType" clearable placeholder="请选择业务类型" style="width: 170px">
          <el-option v-for="item in bizTypeOptions" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="业务单号" prop="bizNo">
        <el-input v-model="queryParams.bizNo" placeholder="请输入业务单号" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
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
      <el-form-item label="方向" prop="direction">
        <el-select v-model="queryParams.direction" clearable placeholder="请选择方向" style="width: 120px">
          <el-option label="入库" value="IN" />
          <el-option label="出库" value="OUT" />
        </el-select>
      </el-form-item>
      <el-form-item label="业务时间">
        <el-date-picker
          v-model="daterangeBusinessTime"
          style="width: 260px"
          format="yyyy-MM-dd HH:mm"
          value-format="yyyy-MM-dd HH:mm"
          type="datetimerange"
          range-separator="-"
          start-placeholder="开始时间"
          end-placeholder="结束时间"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['pet:stockTxn:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="stockTxnList">
      <el-table-column label="流水ID" align="center" prop="txnId" min-width="60" />
      <el-table-column label="业务类型" align="center" prop="bizType" min-width="75">
        <template slot-scope="scope">
          <el-tag size="mini" :type="bizTypeTagType(scope.row.bizType)">{{ bizTypeLabel(scope.row.bizType) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="业务单号" align="center" prop="bizNo" min-width="90" />
      <el-table-column label="仓库名称" align="center" prop="warehouseName" min-width="75" />
      <el-table-column label="商品编码" align="center" prop="productCode" min-width="75" />
      <el-table-column label="商品名称" align="center" prop="productName" min-width="75" :show-overflow-tooltip="true" />
      <el-table-column label="品牌" align="center" prop="brand" min-width="70" />
      <el-table-column label="规格" align="center" prop="specModel" min-width="70" :show-overflow-tooltip="true" />
      <el-table-column label="方向" align="center" prop="direction" min-width="60">
        <template slot-scope="scope">
          <el-tag size="mini" :type="scope.row.direction === 'IN' ? 'success' : 'danger'">
            {{ scope.row.direction === 'IN' ? '入库' : '出库' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="变动数量" align="center" prop="changeQty" min-width="60" />
      <el-table-column label="变动前" align="center" prop="qtyBefore" min-width="60" />
      <el-table-column label="变动后" align="center" prop="qtyAfter" min-width="60" />
      <el-table-column label="单位成本" align="center" prop="unitCost" min-width="60" />
      <el-table-column label="金额" align="center" prop="amount" min-width="60" />
      <el-table-column label="操作人" align="center" prop="operatorName" min-width="70" />
      <el-table-column label="业务时间" align="center" prop="businessTime" min-width="90">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.businessTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark" min-width="80" :show-overflow-tooltip="true" />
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
import { listStockTxn } from "@/api/pet/stockTxn"
import { listWarehouse } from "@/api/pet/warehouse"

export default {
  name: "PetInventoryFlow",
  data() {
    return {
      loading: true,
      showSearch: true,
      total: 0,
      stockTxnList: [],
      warehouseOptions: [],
      daterangeBusinessTime: [],
      bizTypeOptions: [
        { value: "INIT", label: "期初库存" },
        { value: "PURCHASE_RECEIPT", label: "采购入库" },
        { value: "PURCHASE_RETURN", label: "采购退货" },
        { value: "SALE_OUTBOUND", label: "销售出库" },
        { value: "SALE_RETURN", label: "销售退货" },
        { value: "TRANSFER_OUT", label: "调拨调出" },
        { value: "TRANSFER_IN", label: "调拨调入" }
      ],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        bizType: undefined,
        bizNo: undefined,
        warehouseId: undefined,
        productCode: undefined,
        productName: undefined,
        direction: undefined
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
      listStockTxn(this.addDateRange(this.queryParams, this.normalizeBusinessTimeRange(), "BusinessTime")).then(response => {
        this.stockTxnList = response.rows || []
        this.total = response.total || 0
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
      this.daterangeBusinessTime = []
      this.resetForm("queryForm")
      this.handleQuery()
    },
    handleExport() {
      this.download('pet/stockTxn/export', {
        ...this.addDateRange(this.queryParams, this.normalizeBusinessTimeRange(), "BusinessTime")
      }, `inventory_flow_${new Date().getTime()}.xlsx`)
    },
    normalizeBusinessTimeRange() {
      if (!Array.isArray(this.daterangeBusinessTime) || this.daterangeBusinessTime.length !== 2) {
        return []
      }
      const [beginTime, endTime] = this.daterangeBusinessTime
      return [
        beginTime ? `${beginTime}:00` : beginTime,
        endTime ? `${endTime}:59` : endTime
      ]
    },
    bizTypeLabel(value) {
      const match = this.bizTypeOptions.find(item => item.value === value)
      return match ? match.label : value || "-"
    },
    bizTypeTagType(value) {
      return {
        INIT: "info",
        PURCHASE_RECEIPT: "success",
        PURCHASE_RETURN: "warning",
        SALE_OUTBOUND: "danger",
        SALE_RETURN: "success",
        TRANSFER_OUT: "warning",
        TRANSFER_IN: "success"
      }[value] || "info"
    }
  }
}
</script>
