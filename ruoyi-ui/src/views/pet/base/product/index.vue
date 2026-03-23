<template>
  <div class="app-container pet-page">
    <el-form ref="queryForm" :model="queryParams" size="small" :inline="true" v-show="showSearch" label-width="80px">
      <el-form-item label="商品编码" prop="productCode">
        <el-input v-model="queryParams.productCode" placeholder="请输入商品编码" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="商品名称" prop="productName">
        <el-input v-model="queryParams.productName" placeholder="请输入商品名称" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="商品分类" prop="categoryId">
        <treeselect
          v-model="queryParams.categoryId"
          :options="categoryOptions"
          :disable-branch-nodes="false"
          placeholder="请选择商品分类"
          style="width: 240px"
        />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="商品状态" clearable>
          <el-option
            v-for="dict in dict.type.sys_normal_disable"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['pet:product:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['pet:product:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['pet:product:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['pet:product:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList" />
    </el-row>

    <el-table v-loading="loading" :data="productList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="商品ID" align="center" prop="productId" min-width="75" />
      <el-table-column label="商品编码" align="center" prop="productCode" min-width="90" />
      <el-table-column label="商品名称" align="center" prop="productName" min-width="90" :show-overflow-tooltip="true" />
      <el-table-column label="商品分类" align="center" prop="categoryName" min-width="90" :show-overflow-tooltip="true" />
      <el-table-column label="规格型号" align="center" prop="specModel" min-width="90" :show-overflow-tooltip="true" />
      <el-table-column label="计量单位" align="center" prop="unit" min-width="75" />
      <el-table-column label="品牌" align="center" prop="brand" min-width="80" />
      <el-table-column label="采购价" align="center" prop="costPrice" min-width="75" />
      <el-table-column label="批发价" align="center" prop="wholesalePrice" min-width="75" />
      <el-table-column label="零售价" align="center" prop="retailPrice" min-width="75" />
      <el-table-column label="状态" align="center" prop="status" min-width="75">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_normal_disable" :value="scope.row.status" />
        </template>
      </el-table-column>
      <el-table-column label="创建时间" align="center" prop="createTime" min-width="100">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" min-width="150">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['pet:product:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['pet:product:remove']">删除</el-button>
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

    <el-dialog :title="title" :visible.sync="open" width="960px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="92px">
        <el-row :gutter="16">
          <el-col :span="12">
            <el-form-item label="商品编码" prop="productCode">
              <el-input v-model="form.productCode" placeholder="请输入商品编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="商品名称" prop="productName">
              <el-input v-model="form.productName" placeholder="请输入商品名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="商品分类" prop="categoryId">
              <treeselect v-model="form.categoryId" :options="categoryOptions" placeholder="请选择商品分类" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="规格型号" prop="specModel">
              <el-input v-model="form.specModel" placeholder="请输入规格型号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="计量单位" prop="unit">
              <el-input v-model="form.unit" placeholder="请输入计量单位" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="品牌" prop="brand">
              <el-input v-model="form.brand" placeholder="请输入品牌" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="条码" prop="barcode">
              <el-input v-model="form.barcode" placeholder="请输入条码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="状态" prop="status">
              <el-radio-group v-model="form.status">
                <el-radio v-for="dict in dict.type.sys_normal_disable" :key="dict.value" :label="dict.value">{{ dict.label }}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="采购价" prop="costPrice">
              <el-input-number v-model="form.costPrice" :precision="2" :min="0" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="批发价" prop="wholesalePrice">
              <el-input-number v-model="form.wholesalePrice" :precision="2" :min="0" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="零售价" prop="retailPrice">
              <el-input-number v-model="form.retailPrice" :precision="2" :min="0" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="安全库存">
              <div class="stock-config__tip">
                按仓库设置安全上下限。安全下限用于低库存预警，安全上限用于超储预警；填 0 表示不启用对应预警。
              </div>
              <el-table v-if="form.stockConfigs && form.stockConfigs.length" :data="form.stockConfigs" size="small" border class="stock-config__table">
                <el-table-column label="仓库" prop="warehouseName" min-width="100" />
                <el-table-column label="安全下限" min-width="100">
                  <template slot-scope="scope">
                    <el-input-number
                      v-model="scope.row.safeQtyMin"
                      :precision="3"
                      :step="0.001"
                      :min="0"
                      controls-position="right"
                      style="width: 100%"
                    />
                  </template>
                </el-table-column>
                <el-table-column label="安全上限" min-width="100">
                  <template slot-scope="scope">
                    <el-input-number
                      v-model="scope.row.safeQtyMax"
                      :precision="3"
                      :step="0.001"
                      :min="0"
                      controls-position="right"
                      style="width: 100%"
                    />
                  </template>
                </el-table-column>
              </el-table>
              <div v-else class="stock-config__empty">暂无仓库，当前无法配置安全库存。</div>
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
import { listProduct, getProduct, delProduct, addProduct, updateProduct } from "@/api/pet/product"
import { treeSelectCategory } from "@/api/pet/category"
import { listWarehouse } from "@/api/pet/warehouse"
import { hasNonNegativeNumber, normalizeFixedNumber } from "@/utils/petFormNumber"
import Treeselect from "@riophae/vue-treeselect"
import "@riophae/vue-treeselect/dist/vue-treeselect.css"

export default {
  name: "PetProduct",
  dicts: ["sys_normal_disable"],
  components: { Treeselect },
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      productList: [],
      categoryOptions: [],
      warehouseOptions: [],
      title: "",
      open: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        productCode: undefined,
        productName: undefined,
        categoryId: undefined,
        status: undefined
      },
      form: {},
      rules: {
        productCode: [
          { required: true, message: "商品编码不能为空", trigger: "blur" }
        ],
        productName: [
          { required: true, message: "商品名称不能为空", trigger: "blur" }
        ],
        categoryId: [
          { required: true, message: "商品分类不能为空", trigger: "change" }
        ]
      }
    }
  },
  created() {
    this.loadCategoryOptions()
    this.loadWarehouseOptions()
    this.getList()
  },
  methods: {
    createDefaultForm() {
      return {
        productId: undefined,
        productCode: undefined,
        productName: undefined,
        categoryId: undefined,
        categoryName: undefined,
        specModel: undefined,
        unit: undefined,
        barcode: undefined,
        brand: undefined,
        costPrice: 0,
        wholesalePrice: 0,
        retailPrice: 0,
        status: "0",
        stockConfigs: [],
        remark: undefined
      }
    },
    loadCategoryOptions() {
      treeSelectCategory().then(response => {
        this.categoryOptions = response.data || []
      })
    },
    loadWarehouseOptions() {
      return listWarehouse({
        pageNum: 1,
        pageSize: 1000
      }).then(response => {
        this.warehouseOptions = response.rows || []
        return this.warehouseOptions
      })
    },
    ensureWarehouseOptions() {
      if (this.warehouseOptions.length) {
        return Promise.resolve(this.warehouseOptions)
      }
      return this.loadWarehouseOptions()
    },
    buildStockConfigs(stockConfigs = []) {
      const configMap = {}
      ;(stockConfigs || []).forEach(item => {
        if (!item || item.warehouseId === undefined || item.warehouseId === null) {
          return
        }
        configMap[item.warehouseId] = {
          warehouseId: item.warehouseId,
          warehouseName: item.warehouseName,
          safeQtyMin: item.safeQtyMin !== undefined && item.safeQtyMin !== null ? Number(item.safeQtyMin) : 0,
          safeQtyMax: item.safeQtyMax !== undefined && item.safeQtyMax !== null ? Number(item.safeQtyMax) : 0
        }
      })
      const configs = this.warehouseOptions.map(warehouse => {
        const config = configMap[warehouse.warehouseId] || {}
        return {
          warehouseId: warehouse.warehouseId,
          warehouseName: warehouse.warehouseName,
          safeQtyMin: config.safeQtyMin !== undefined ? config.safeQtyMin : 0,
          safeQtyMax: config.safeQtyMax !== undefined ? config.safeQtyMax : 0
        }
      })
      const existingWarehouseIds = new Set(configs.map(item => item.warehouseId))
      ;(stockConfigs || []).forEach(item => {
        if (!item || existingWarehouseIds.has(item.warehouseId) || !item.warehouseName) {
          return
        }
        configs.push({
          warehouseId: item.warehouseId,
          warehouseName: item.warehouseName,
          safeQtyMin: item.safeQtyMin !== undefined && item.safeQtyMin !== null ? Number(item.safeQtyMin) : 0,
          safeQtyMax: item.safeQtyMax !== undefined && item.safeQtyMax !== null ? Number(item.safeQtyMax) : 0
        })
      })
      return configs
    },
    normalizeStockConfigs() {
      const stockConfigs = []
      for (const item of this.form.stockConfigs || []) {
        const safeQtyMin = item.safeQtyMin === undefined || item.safeQtyMin === null || item.safeQtyMin === "" ? 0 : item.safeQtyMin
        const safeQtyMax = item.safeQtyMax === undefined || item.safeQtyMax === null || item.safeQtyMax === "" ? 0 : item.safeQtyMax
        if (!hasNonNegativeNumber(safeQtyMin)) {
          this.$modal.msgError(`仓库【${item.warehouseName}】的安全下限必须为大于等于 0 的数字`)
          return null
        }
        if (!hasNonNegativeNumber(safeQtyMax)) {
          this.$modal.msgError(`仓库【${item.warehouseName}】的安全上限必须为大于等于 0 的数字`)
          return null
        }
        const normalizedSafeQtyMin = normalizeFixedNumber(safeQtyMin, 3)
        const normalizedSafeQtyMax = normalizeFixedNumber(safeQtyMax, 3)
        if (normalizedSafeQtyMax > 0 && normalizedSafeQtyMax < normalizedSafeQtyMin) {
          this.$modal.msgError(`仓库【${item.warehouseName}】的安全上限不能小于安全下限`)
          return null
        }
        stockConfigs.push({
          warehouseId: item.warehouseId,
          warehouseName: item.warehouseName,
          safeQtyMin: normalizedSafeQtyMin,
          safeQtyMax: normalizedSafeQtyMax
        })
      }
      return stockConfigs
    },
    getList() {
      this.loading = true
      listProduct(this.queryParams).then(response => {
        this.productList = response.rows || []
        this.total = response.total || 0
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
      this.form = this.createDefaultForm()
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
      this.ids = selection.map(item => item.productId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.ensureWarehouseOptions().then(() => {
        this.form.stockConfigs = this.buildStockConfigs()
        this.open = true
        this.title = "新增商品"
      })
    },
    handleUpdate(row) {
      this.reset()
      const productId = row.productId || this.ids[0]
      Promise.all([
        this.ensureWarehouseOptions(),
        getProduct(productId)
      ]).then(([, response]) => {
        this.form = Object.assign(this.createDefaultForm(), response.data || {})
        this.form.stockConfigs = this.buildStockConfigs((response.data && response.data.stockConfigs) || [])
        this.open = true
        this.title = "修改商品"
      })
    },
    submitForm() {
      const barcode = this.form.barcode === undefined || this.form.barcode === null ? "" : String(this.form.barcode)
      if (!/^\d*$/.test(barcode)) {
        this.$modal.msgError("条码只能输入数字")
        return
      }
      const priceFields = [
        { key: "costPrice", label: "采购价" },
        { key: "wholesalePrice", label: "批发价" },
        { key: "retailPrice", label: "零售价" }
      ]
      for (const field of priceFields) {
        if (!hasNonNegativeNumber(this.form[field.key])) {
          this.$modal.msgError(`${field.label}必须为大于等于 0 的数字`)
          return
        }
        this.form[field.key] = normalizeFixedNumber(this.form[field.key], 2)
      }
      const stockConfigs = this.normalizeStockConfigs()
      if (!stockConfigs) {
        return
      }
      this.form.stockConfigs = stockConfigs
      this.$refs.form.validate(valid => {
        if (!valid) {
          return
        }
        const request = this.form.productId !== undefined ? updateProduct(this.form) : addProduct(this.form)
        request.then(() => {
          this.$modal.msgSuccess(this.form.productId !== undefined ? "修改成功" : "新增成功")
          this.open = false
          this.getList()
        })
      })
    },
    handleDelete(row) {
      const productIds = row.productId || this.ids
      this.$modal.confirm(`是否确认删除商品编号为 "${productIds}" 的数据项？`).then(() => {
        return delProduct(productIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    handleExport() {
      this.download("pet/product/export", {
        ...this.queryParams
      }, `product_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>

<style scoped>
.stock-config__tip {
  margin-bottom: 10px;
  color: #6b7a70;
  line-height: 1.6;
}

.stock-config__table {
  width: 100%;
}

.stock-config__empty {
  padding: 12px 14px;
  border: 1px dashed #d7e2db;
  border-radius: 6px;
  color: #7f8f85;
  background: #fafcfb;
}
</style>
