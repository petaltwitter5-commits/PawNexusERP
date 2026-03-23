<template>
  <div class="app-container pet-page">
    <el-form ref="queryForm" :model="queryParams" size="small" :inline="true" v-show="showSearch" label-width="88px">
      <el-form-item label="客户名称" prop="customerName">
        <el-input v-model="queryParams.customerName" placeholder="请输入客户名称" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="跟进方式" prop="followType">
        <el-select v-model="queryParams.followType" placeholder="请选择跟进方式" clearable style="width: 140px">
          <el-option v-for="item in followTypeOptions" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
      </el-form-item>
      <el-form-item label="跟进人" prop="ownerName">
        <el-input v-model="queryParams.ownerName" placeholder="请输入跟进人" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="跟进时间">
        <el-date-picker
          v-model="daterangeFollowDate"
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
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['pet:customerFollow:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['pet:customerFollow:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['pet:customerFollow:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['pet:customerFollow:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList" />
    </el-row>

    <el-table v-loading="loading" :data="followList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="跟进ID" align="center" prop="followId" min-width="75" />
      <el-table-column label="客户名称" align="center" prop="customerName" min-width="90" :show-overflow-tooltip="true" />
      <el-table-column label="跟进时间" align="center" prop="followDate" min-width="100">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.followDate, '{y}-{m}-{d} {h}:{i}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="跟进方式" align="center" prop="followType" min-width="80">
        <template slot-scope="scope">
          <span>{{ getFollowTypeLabel(scope.row.followType) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="跟进内容" align="center" prop="content" min-width="130" :show-overflow-tooltip="true" />
      <el-table-column label="下次跟进" align="center" prop="nextFollowTime" min-width="100">
        <template slot-scope="scope">
          <span>{{ scope.row.nextFollowTime ? parseTime(scope.row.nextFollowTime, '{y}-{m}-{d} {h}:{i}') : '-' }}</span>
        </template>
      </el-table-column>
      <el-table-column label="跟进人" align="center" prop="ownerName" min-width="80" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" min-width="150">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['pet:customerFollow:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['pet:customerFollow:remove']">删除</el-button>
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

    <el-dialog :title="title" :visible.sync="open" width="760px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="96px">
        <el-row :gutter="16">
          <el-col :span="12">
            <el-form-item label="客户ID" prop="customerId">
              <el-input-number v-model="form.customerId" :precision="0" :min="1" controls-position="right" style="width: 100%" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="客户名称" prop="customerName">
              <el-input v-model="form.customerName" placeholder="请输入客户名称（展示用）" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="跟进时间" prop="followDate">
              <el-date-picker
                v-model="form.followDate"
                type="datetime"
                format="yyyy-MM-dd HH:mm"
                value-format="yyyy-MM-dd HH:mm"
                placeholder="请选择跟进时间"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="跟进方式" prop="followType">
              <el-select v-model="form.followType" placeholder="请选择跟进方式" style="width: 100%">
                <el-option v-for="item in followTypeOptions" :key="item.value" :label="item.label" :value="item.value" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="下次跟进" prop="nextFollowTime">
              <el-date-picker
                v-model="form.nextFollowTime"
                type="datetime"
                format="yyyy-MM-dd HH:mm"
                value-format="yyyy-MM-dd HH:mm"
                placeholder="请选择下次跟进时间"
                style="width: 100%"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="跟进人" prop="ownerName">
              <el-input v-model="form.ownerName" placeholder="请输入跟进人" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="跟进内容" prop="content">
              <el-input v-model="form.content" type="textarea" :rows="4" placeholder="请输入跟进内容" />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input v-model="form.remark" type="textarea" :rows="2" placeholder="请输入备注" />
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
import { listCustomerFollow, getCustomerFollow, delCustomerFollow, addCustomerFollow, updateCustomerFollow } from "@/api/pet/customerFollow"
import { hasPositiveInteger } from "@/utils/petFormNumber"

export default {
  name: "PetCustomerFollow",
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      followList: [],
      title: "",
      open: false,
      daterangeFollowDate: [],
      followTypeOptions: [
        { label: "电话", value: "PHONE" },
        { label: "微信", value: "WECHAT" },
        { label: "拜访", value: "VISIT" },
        { label: "其他", value: "OTHER" }
      ],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        customerId: hasPositiveInteger(this.$route.query.customerId) ? Number(this.$route.query.customerId) : undefined,
        customerName: this.$route.query.customerName || undefined,
        followType: undefined,
        ownerName: undefined
      },
      form: {},
      rules: {
        customerId: [
          { required: true, message: "客户ID不能为空", trigger: "blur" }
        ],
        followDate: [
          { required: true, message: "跟进时间不能为空", trigger: "change" }
        ],
        content: [
          { required: true, message: "跟进内容不能为空", trigger: "blur" }
        ]
      }
    }
  },
  created() {
    this.rules.customerId.unshift(
      { validator: this.validatePositiveCustomerId, trigger: "blur" },
      { validator: this.validatePositiveCustomerId, trigger: "change" }
    )
    this.getList()
  },
  methods: {
    validatePositiveCustomerId(rule, value, callback) {
      if (value === undefined || value === null || value === "") {
        callback()
        return
      }
      if (!hasPositiveInteger(value)) {
        callback(new Error("客户ID必须为正整数"))
        return
      }
      callback()
    },
    getList() {
      this.loading = true
      const params = this.addDateRange({ ...this.queryParams }, this.daterangeFollowDate, "FollowDate")
      listCustomerFollow(params).then(response => {
        this.followList = response.rows || []
        this.total = response.total || 0
      }).finally(() => {
        this.loading = false
      })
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
        followId: undefined,
        customerId: hasPositiveInteger(this.$route.query.customerId) ? Number(this.$route.query.customerId) : undefined,
        customerName: this.$route.query.customerName || undefined,
        followDate: this.parseTime(new Date(), '{y}-{m}-{d} {h}:{i}'),
        followType: "PHONE",
        content: undefined,
        nextFollowTime: undefined,
        ownerId: undefined,
        ownerName: undefined,
        remark: undefined
      }
      this.resetForm("form")
    },
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    resetQuery() {
      this.daterangeFollowDate = []
      this.resetForm("queryForm")
      this.queryParams.customerId = hasPositiveInteger(this.$route.query.customerId) ? Number(this.$route.query.customerId) : undefined
      this.queryParams.customerName = this.$route.query.customerName || undefined
      this.handleQuery()
    },
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.followId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "新增客户跟进"
    },
    handleUpdate(row) {
      this.reset()
      const followId = row.followId || this.ids[0]
      getCustomerFollow(followId).then(response => {
        this.form = response.data || {}
        this.form.followDate = this.normalizeMinuteDateTime(this.form.followDate)
        this.form.nextFollowTime = this.normalizeMinuteDateTime(this.form.nextFollowTime)
        this.open = true
        this.title = "修改客户跟进"
      })
    },
    normalizeMinuteDateTime(value) {
      if (!value) {
        return value
      }
      if (typeof value === "string") {
        const normalized = value.replace("T", " ").replace(/\.[\d]{3}/, "")
        return normalized.length > 16 ? normalized.slice(0, 16) : normalized
      }
      return this.parseTime(value, '{y}-{m}-{d} {h}:{i}')
    },
    submitForm() {
      if (!hasPositiveInteger(this.form.customerId)) {
        this.$refs["form"].validateField("customerId")
        this.$modal.msgError("客户ID必须为正整数")
        return
      }
      this.form.customerId = Number(this.form.customerId)
      this.$refs["form"].validate(valid => {
        if (!valid) {
          return
        }
        const req = this.form.followId ? updateCustomerFollow(this.form) : addCustomerFollow(this.form)
        req.then(() => {
          this.$modal.msgSuccess(this.form.followId ? "修改成功" : "新增成功")
          this.open = false
          this.getList()
        })
      })
    },
    handleDelete(row) {
      const followIds = row.followId || this.ids
      this.$modal.confirm('是否确认删除客户跟进编号为"' + followIds + '"的数据项？').then(() => {
        return delCustomerFollow(followIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    handleExport() {
      this.download("pet/customer/follow/export", {
        ...this.queryParams,
        params: {
          beginFollowDate: this.daterangeFollowDate && this.daterangeFollowDate[0],
          endFollowDate: this.daterangeFollowDate && this.daterangeFollowDate[1]
        }
      }, `customer_follow_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
