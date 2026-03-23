<template>
  <div class="app-container pet-page">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="80px">
      <el-form-item label="客户编码" prop="customerCode">
        <el-input v-model="queryParams.customerCode" placeholder="请输入客户编码" clearable
          @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="客户名称" prop="customerName">
        <el-input v-model="queryParams.customerName" placeholder="请输入客户名称" clearable
          @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="联系电话" prop="contactPhone">
        <el-input v-model="queryParams.contactPhone" placeholder="请输入联系电话" clearable
          @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="客户状态" clearable>
          <el-option v-for="dict in dict.type.sys_normal_disable" :key="dict.value" :label="dict.label"
            :value="dict.value" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd"
          v-hasPermi="['pet:customer:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate"
          v-hasPermi="['pet:customer:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete"
          v-hasPermi="['pet:customer:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport"
          v-hasPermi="['pet:customer:export']">导出</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="info" plain icon="el-icon-upload2" size="mini" @click="handleImport"
          v-hasPermi="['pet:customer:import']">导入</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="customerList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="客户ID" align="center" prop="customerId" min-width="75" />
      <el-table-column label="客户编码" align="center" prop="customerCode" min-width="90" />
      <el-table-column label="客户名称" align="center" prop="customerName" min-width="100" :show-overflow-tooltip="true" />
      <el-table-column label="客户类型" align="center" prop="customerType" min-width="80">
        <template slot-scope="scope">
          <span>{{ getOptionLabel(dict.type.pet_customer_type, scope.row.customerType) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="联系人" align="center" prop="contactName" min-width="80" />
      <el-table-column label="联系电话" align="center" prop="contactPhone" min-width="90" />
      <el-table-column label="业务员" align="center" prop="salespersonName" min-width="80" />
      <el-table-column label="状态" align="center" prop="status" min-width="75">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_normal_disable" :value="scope.row.status" />
        </template>
      </el-table-column>
      <el-table-column label="创建时间" align="center" prop="createTime" min-width="100">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" min-width="180">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-info" @click="handleShowDetail(scope.row)"
            v-hasPermi="['pet:customer:detail']">详情</el-button>
          <el-button size="mini" type="text" icon="el-icon-tickets" @click="handleHistoryOrder(scope.row)"
            v-hasPermi="['pet:saleOrder:list']">历史订单</el-button>
          <el-button size="mini" type="text" icon="el-icon-notebook-1" @click="handleFollow(scope.row)"
            v-hasPermi="['pet:customerFollow:list']">跟进</el-button>
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)"
            v-hasPermi="['pet:customer:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)"
            v-hasPermi="['pet:customer:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total > 0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize"
      @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="760px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="92px">
        <el-row :gutter="16">
          <el-col :span="12">
            <el-form-item label="客户编码" prop="customerCode">
              <el-input v-model="form.customerCode" placeholder="请输入客户编码" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="客户名称" prop="customerName">
              <el-input v-model="form.customerName" placeholder="请输入客户名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="客户类型" prop="customerType">
              <el-select v-model="form.customerType" placeholder="请选择客户类型" style="width: 100%">
                <el-option v-for="item in dict.type.pet_customer_type" :key="item.value" :label="item.label"
                  :value="item.value" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="联系人" prop="contactName">
              <el-input v-model="form.contactName" placeholder="请输入联系人" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="联系电话" prop="contactPhone">
              <el-input v-model="form.contactPhone" placeholder="请输入联系电话" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="业务员" prop="salespersonName">
              <el-input v-model="form.salespersonName" placeholder="请输入业务员姓名" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="省" prop="province">
              <el-input v-model="form.province" placeholder="请输入省" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="市" prop="city">
              <el-input v-model="form.city" placeholder="请输入市" />
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="区" prop="district">
              <el-input v-model="form.district" placeholder="请输入区" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="详细地址" prop="address">
              <el-input v-model="form.address" placeholder="请输入详细地址" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="信用额度" prop="creditLimit">
              <el-input-number v-model="form.creditLimit" :precision="2" :min="0" :step="100" controls-position="right"
                style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="状态" prop="status">
              <el-radio-group v-model="form.status">
                <el-radio v-for="dict in dict.type.sys_normal_disable" :key="dict.value" :label="dict.value">{{
                  dict.label
                }}</el-radio>
              </el-radio-group>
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

    <el-dialog :title="historyTitle" :visible.sync="historyOpen" width="1180px" append-to-body>
      <el-table v-loading="historyLoading" :data="historyOrderList">
        <el-table-column label="订单ID" align="center" prop="orderId" min-width="75" />
        <el-table-column label="销售单号" align="center" prop="orderNo" min-width="100" />
        <el-table-column label="订单日期" align="center" prop="orderDate" min-width="80">
          <template slot-scope="scope">
            <span>{{ parseTime(scope.row.orderDate, '{y}-{m}-{d}') }}</span>
          </template>
        </el-table-column>
        <el-table-column label="业务员" align="center" prop="salespersonName" min-width="80" />
        <el-table-column label="合计数量" align="center" prop="totalQty" min-width="80" />
        <el-table-column label="应收金额" align="center" prop="receivableAmount" min-width="80" />
        <el-table-column label="单据状态" align="center" prop="status" min-width="80">
          <template slot-scope="scope">
            <el-tag size="mini" :type="saleStatusTagType(scope.row.status)">{{ getSaleStatusLabel(scope.row.status)
            }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="审批状态" align="center" prop="approvalStatus" min-width="80">
          <template slot-scope="scope">
            <el-tag size="mini" :type="approvalTagType(scope.row.approvalStatus)">{{
              getApprovalStatusLabel(scope.row.approvalStatus) }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="出库状态" align="center" prop="outboundStatus" min-width="80">
          <template slot-scope="scope">
            <el-tag size="mini" :type="outboundTagType(scope.row.outboundStatus)">{{
              getOutboundStatusLabel(scope.row.outboundStatus) }}</el-tag>
          </template>
        </el-table-column>
      </el-table>
      <pagination v-show="historyTotal > 0" :total="historyTotal" :page.sync="historyQueryParams.pageNum"
        :limit.sync="historyQueryParams.pageSize" @pagination="getHistoryOrderList" />
      <div slot="footer" class="dialog-footer">
        <el-button @click="historyOpen = false">关 闭</el-button>
      </div>
    </el-dialog>

    <el-dialog :title="detailTitle" :visible.sync="detailOpen" width="900px" append-to-body>
      <el-row :gutter="20">
        <el-col :span="24">
          <el-card class="box-card">
            <div slot="header" class="clearfix">
              <span style="font-weight: bold">基本信息</span>
            </div>
            <el-row :gutter="20">
              <el-col :span="6">
                <p><strong>客户编码：</strong>{{ detailData.customerCode }}</p>
              </el-col>
              <el-col :span="6">
                <p><strong>客户名称：</strong>{{ detailData.customerName }}</p>
              </el-col>
              <el-col :span="6">
                <p><strong>客户类型：</strong>{{ getOptionLabel(dict.type.pet_customer_type, detailData.customerType) }}</p>
              </el-col>
              <el-col :span="6">
                <p><strong>状态：</strong>{{ getOptionLabel(dict.type.sys_normal_disable, detailData.status) }}</p>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="6">
                <p><strong>联系人：</strong>{{ detailData.contactName }}</p>
              </el-col>
              <el-col :span="6">
                <p><strong>联系电话：</strong>{{ detailData.contactPhone }}</p>
              </el-col>
              <el-col :span="6">
                <p><strong>业务员：</strong>{{ detailData.salespersonName }}</p>
              </el-col>
              <el-col :span="6">
                <p><strong>信用额度：</strong>{{ detailData.creditLimit }}</p>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :span="24">
                <p><strong>地址：</strong>{{ detailData.province }} {{ detailData.city }} {{ detailData.district }} {{
                  detailData.address }}</p>
              </el-col>
            </el-row>
            <el-row :gutter="20" v-if="detailData.remark">
              <el-col :span="24">
                <p><strong>备注：</strong>{{ detailData.remark }}</p>
              </el-col>
            </el-row>
          </el-card>
        </el-col>
      </el-row>

      <el-row :gutter="20" style="margin-top: 20px">
        <el-col :span="24">
          <el-card class="box-card">
            <div slot="header" class="clearfix">
              <span style="font-weight: bold">跟进记录</span>
            </div>
            <el-table v-loading="detailFollowLoading" :data="detailFollowList" style="width: 100%">
              <el-table-column label="跟进内容" align="center" prop="content" show-overflow-tooltip>
                <template slot-scope="scope">
                  <span>{{ scope.row.content }}</span>
                </template>
              </el-table-column>
              <el-table-column label="跟进方式" align="center" prop="followType" min-width="80">
                <template slot-scope="scope">
                  <span>{{ getFollowTypeLabel(scope.row.followType) }}</span>
                </template>
              </el-table-column>
              <el-table-column label="跟进日期" align="center" prop="followDate" min-width="90">
                <template slot-scope="scope">
                  <span>{{ parseTime(scope.row.followDate, '{y}-{m}-{d}') }}</span>
                </template>
              </el-table-column>
              <el-table-column label="下次跟进" align="center" prop="nextFollowTime" min-width="90">
                <template slot-scope="scope">
                  <span>{{ scope.row.nextFollowTime ? parseTime(scope.row.nextFollowTime, '{y}-{m}-{d}') : '-' }}</span>
                </template>
              </el-table-column>
              <el-table-column label="跟进人员" align="center" prop="ownerName" min-width="80" />
            </el-table>
            <div v-if="detailFollowList.length === 0" style="text-align: center; color: #999; padding: 20px">暂无跟进记录
            </div>
          </el-card>
        </el-col>
      </el-row>

      <div slot="footer" class="dialog-footer">
        <el-button @click="detailOpen = false">关 闭</el-button>
      </div>
    </el-dialog>

    <el-dialog :title="upload.title" :visible.sync="upload.open" width="400px" append-to-body>
      <el-upload ref="upload" :limit="1" accept=".xlsx, .xls" :headers="upload.headers"
        :action="upload.url + '?updateSupport=' + upload.updateSupport" :disabled="upload.isUploading"
        :on-progress="handleFileUploadProgress" :on-success="handleFileSuccess" :auto-upload="false" drag>
        <i class="el-icon-upload"></i>
        <div class="el-upload__text">将文件拖到此处，或<em>点击上传</em></div>
        <div class="el-upload__tip text-center" slot="tip">
          <div class="el-upload__tip" slot="tip">
            <el-checkbox v-model="upload.updateSupport" />是否更新已经存在的客户数据
          </div>
          <span>仅允许导入xls、xlsx格式文件。</span>
          <el-link type="primary" :underline="false" style="font-size: 12px; vertical-align: baseline"
            @click="importTemplate">下载模板</el-link>
        </div>
      </el-upload>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitFileForm">确 定</el-button>
        <el-button @click="upload.open = false">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listCustomer, getCustomer, getCustomerDetail, delCustomer, addCustomer, updateCustomer } from "@/api/pet/customer"
import { listSaleOrder } from "@/api/pet/saleOrder"
import { getToken } from "@/utils/auth"
import { hasNonNegativeNumber, normalizeFixedNumber } from "@/utils/petFormNumber"

export default {
  name: "PetCustomer",
  dicts: ['sys_normal_disable', 'pet_customer_type'],
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      customerList: [],
      title: "",
      open: false,
      detailTitle: "",
      detailOpen: false,
      detailData: {},
      detailFollowList: [],
      detailFollowLoading: false,
      historyTitle: "",
      historyOpen: false,
      historyLoading: false,
      historyOrderList: [],
      historyTotal: 0,
      historyQueryParams: {
        pageNum: 1,
        pageSize: 10,
        customerId: undefined
      },
      upload: {
        open: false,
        title: "",
        isUploading: false,
        updateSupport: 0,
        headers: { Authorization: "Bearer " + getToken() },
        url: process.env.VUE_APP_BASE_API + "/pet/customer/importData"
      },
      saleStatusOptions: [
        { label: "草稿", value: "draft" },
        { label: "已提交", value: "submitted" },
        { label: "已审核", value: "approved" },
        { label: "已驳回", value: "rejected" }
      ],
      approvalStatusOptions: [
        { label: "草稿", value: "draft" },
        { label: "待审批", value: "pending" },
        { label: "已通过", value: "approved" },
        { label: "已驳回", value: "rejected" }
      ],
      outboundStatusOptions: [
        { label: "待出库", value: "pending" },
        { label: "部分出库", value: "partial" },
        { label: "已完成", value: "completed" }
      ],
      followTypeOptions: [
        { label: "电话", value: "PHONE" },
        { label: "微信", value: "WECHAT" },
        { label: "拜访", value: "VISIT" },
        { label: "其他", value: "OTHER" }
      ],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        customerCode: undefined,
        customerName: undefined,
        contactPhone: undefined,
        status: undefined
      },
      form: {},
      rules: {
        customerCode: [
          { required: true, message: "客户编码不能为空", trigger: "blur" }
        ],
        customerName: [
          { required: true, message: "客户名称不能为空", trigger: "blur" }
        ],
        customerType: [
          { required: true, message: "客户类型不能为空", trigger: "change" }
        ],
        contactPhone: [
          { pattern: /^1[3-9]\d{9}$/, message: "请输入正确的手机号码", trigger: "blur" }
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
      listCustomer(this.queryParams).then(response => {
        this.customerList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    getOptionLabel(options, value) {
      const normalizedOptions = Array.isArray(options) ? options : []
      const match = normalizedOptions.find(item => item.value === value)
      return match ? match.label : value
    },
    getCustomerTypeOptions() {
      const dictOptions = this.dict && this.dict.type ? this.dict.type.pet_customer_type : []
      return Array.isArray(dictOptions) ? dictOptions : []
    },
    getDefaultCustomerType() {
      const [firstOption] = this.getCustomerTypeOptions()
      return firstOption && firstOption.value ? firstOption.value : "NORMAL"
    },
    getFollowTypeLabel(value) {
      const found = this.followTypeOptions.find(item => item.value === value)
      return found ? found.label : value || "-"
    },
    cancel() {
      this.open = false
      this.reset()
    },
    reset() {
      this.form = {
        customerId: undefined,
        customerCode: undefined,
        customerName: undefined,
        customerType: this.getDefaultCustomerType(),
        contactName: undefined,
        contactPhone: undefined,
        province: undefined,
        city: undefined,
        district: undefined,
        address: undefined,
        creditLimit: 0,
        salespersonId: undefined,
        salespersonName: undefined,
        status: "0",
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
      this.ids = selection.map(item => item.customerId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "新增客户"
    },
    handleUpdate(row) {
      this.reset()
      const customerId = row.customerId || this.ids
      getCustomer(customerId).then(response => {
        this.form = response.data
        if (this.form.creditLimit === null || this.form.creditLimit === undefined) {
          this.form.creditLimit = 0
        }
        this.open = true
        this.title = "修改客户"
      })
    },
    submitForm() {
      const contactPhone = this.form.contactPhone === undefined || this.form.contactPhone === null ? "" : String(this.form.contactPhone)
      if (!/^\d*$/.test(contactPhone)) {
        this.$modal.msgError("\u8054\u7cfb\u7535\u8bdd\u53ea\u80fd\u8f93\u5165\u6570\u5b57")
        return
      }
      if (!hasNonNegativeNumber(this.form.creditLimit)) {
        this.$modal.msgError("信用额度必须为大于等于0的数字")
        return
      }
      this.form.creditLimit = normalizeFixedNumber(this.form.creditLimit, 2)
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.customerId !== undefined) {
            updateCustomer(this.form).then(() => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addCustomer(this.form).then(() => {
              this.$modal.msgSuccess("新增成功")
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    handleDelete(row) {
      const customerIds = row.customerId || this.ids
      this.$modal.confirm('是否确认删除客户编号为"' + customerIds + '"的数据项？').then(function () {
        return delCustomer(customerIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => { })
    },
    handleFollow(row) {
      this.$router.push({
        path: "/pet/customer/follow",
        query: {
          customerId: row.customerId,
          customerName: row.customerName
        }
      }).catch(() => { })
    },
    handleHistoryOrder(row) {
      this.historyTitle = `客户历史订单 - ${row.customerName}`
      this.historyQueryParams.customerId = row.customerId
      this.historyQueryParams.pageNum = 1
      this.historyOpen = true
      this.getHistoryOrderList()
    },
    handleShowDetail(row) {
      this.detailTitle = `客户详情 - ${row.customerName}`
      this.detailData = {}
      this.detailFollowList = []
      this.detailFollowLoading = true
      this.detailOpen = true
      getCustomerDetail(row.customerId).then(response => {
        const data = response.data || {}
        this.detailData = data.customer || {}
        this.detailFollowList = data.followList || []
      }).finally(() => {
        this.detailFollowLoading = false
      })
    },
    handleImport() {
      this.upload.title = "客户导入"
      this.upload.open = true
    },
    importTemplate() {
      this.download('pet/customer/importTemplate', {
      }, `customer_template_${new Date().getTime()}.xlsx`)
    },
    handleFileUploadProgress() {
      this.upload.isUploading = true
    },
    handleFileSuccess(response) {
      this.upload.open = false
      this.upload.isUploading = false
      this.$refs.upload.clearFiles()
      this.$alert("<div style='overflow: auto;overflow-x: hidden;max-height: 70vh;padding: 10px 20px 0;'>" + response.msg + "</div>", "导入结果", { dangerouslyUseHTMLString: true })
      this.getList()
    },
    submitFileForm() {
      const file = this.$refs.upload.uploadFiles
      if (!file || file.length === 0 || !file[0].name.toLowerCase().endsWith('.xls') && !file[0].name.toLowerCase().endsWith('.xlsx')) {
        this.$modal.msgError("请选择后缀为 “xls”或“xlsx”的文件。")
        return
      }
      this.$refs.upload.submit()
    },
    getHistoryOrderList() {
      this.historyLoading = true
      listSaleOrder(this.historyQueryParams).then(response => {
        this.historyOrderList = response.rows || []
        this.historyTotal = response.total || 0
      }).finally(() => {
        this.historyLoading = false
      })
    },
    getSaleStatusLabel(value) {
      const match = this.saleStatusOptions.find(item => item.value === value)
      return match ? match.label : value || '-'
    },
    getApprovalStatusLabel(value) {
      const match = this.approvalStatusOptions.find(item => item.value === value)
      return match ? match.label : value || '-'
    },
    getOutboundStatusLabel(value) {
      const match = this.outboundStatusOptions.find(item => item.value === value)
      return match ? match.label : value || '-'
    },
    saleStatusTagType(value) {
      const map = {
        draft: 'info',
        submitted: 'warning',
        approved: 'success',
        rejected: 'danger'
      }
      return map[value] || 'info'
    },
    approvalTagType(value) {
      const map = {
        draft: 'info',
        pending: 'warning',
        approved: 'success',
        rejected: 'danger'
      }
      return map[value] || 'info'
    },
    outboundTagType(value) {
      const map = {
        pending: 'warning',
        partial: 'danger',
        completed: 'success'
      }
      return map[value] || 'info'
    },
    handleExport() {
      this.download('pet/customer/export', {
        ...this.queryParams
      }, `customer_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
