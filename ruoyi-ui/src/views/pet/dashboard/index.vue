<template>
  <div class="pet-dashboard app-container" v-loading="loading">
    <section class="block block-launch">
      <div class="block__head">
        <div>
          <span class="block__eyebrow">首页</span>
          <h2>快速发起</h2>
        </div>
        <span class="block__desc">支持一键新建销售订单、采购订单、出入库单，提高操作效率</span>
      </div>
      <div v-if="availableLaunchActions.length" class="quick-grid">
        <button
          v-for="item in availableLaunchActions"
          :key="item.key"
          type="button"
          class="quick-card"
          @click="goLaunch(item)"
        >
          <div class="quick-card__icon">
            <i :class="item.icon"></i>
          </div>
          <strong>{{ item.title }}</strong>
          <p>{{ item.desc }}</p>
          <em>一键发起</em>
        </button>
      </div>
      <div v-else class="block-empty">当前账号暂无可快捷发起的业务</div>
    </section>

    <section class="block block-todo">
      <div class="block__head">
        <div>
          <span class="block__eyebrow">首页</span>
          <h2>待办事项</h2>
        </div>
        <span class="block__desc">集中展示待审核销售订单、采购订单、出入库单、退货单等，支持直接跳转处理</span>
      </div>

      <div class="todo-summary">
        <div class="todo-summary__total">待处理总数：{{ todoTotal }}</div>
        <el-button type="primary" size="mini" icon="el-icon-refresh" @click="loadDashboard">刷新</el-button>
      </div>

      <div v-if="todoGroups.length" class="todo-grid">
        <article v-for="group in todoGroups" :key="group.key" class="todo-card">
          <div class="todo-card__head">
            <div>
              <strong>{{ group.title }}</strong>
              <p>{{ group.desc }}</p>
            </div>
            <el-badge :value="group.count" :max="99" />
          </div>

          <div v-if="group.items.length" class="todo-list">
            <button
              v-for="item in group.items"
              :key="item.key"
              type="button"
              class="todo-item"
              @click="jumpTodo(item)"
            >
              <div class="todo-item__main">
                <strong>{{ item.bizNo }}</strong>
                <span>{{ item.counterparty || '-' }} · {{ formatDate(item.bizDate) }}</span>
              </div>
              <i class="el-icon-right"></i>
            </button>
          </div>

          <div v-else class="todo-empty">当前无待处理</div>

          <el-button type="text" @click="jumpGroup(group)">查看全部并处理</el-button>
        </article>
      </div>
      <div v-else class="block-empty">当前账号暂无可查看的待办</div>
    </section>

    <section class="block block-metric">
      <div class="block__head">
        <div>
          <span class="block__eyebrow">首页</span>
          <h2>实时数据</h2>
        </div>
        <span class="block__desc">展示当日/当月销售订单数量、出入库数量、销售目标达成率等关键指标</span>
      </div>

      <div class="metric-grid">
        <article class="metric-card">
          <span>当日销售订单</span>
          <strong>{{ metrics.todaySaleOrderCount }}</strong>
          <p>按订单日期统计</p>
        </article>
        <article class="metric-card">
          <span>当月销售订单</span>
          <strong>{{ metrics.monthSaleOrderCount }}</strong>
          <p>按订单日期累计</p>
        </article>
        <article class="metric-card">
          <span>当日入库数量</span>
          <strong>{{ formatQty(metrics.todayInboundQty) }}</strong>
          <p>采购入库 + 销售退货</p>
        </article>
        <article class="metric-card">
          <span>当月入库数量</span>
          <strong>{{ formatQty(metrics.monthInboundQty) }}</strong>
          <p>采购入库 + 销售退货</p>
        </article>
        <article class="metric-card">
          <span>当日出库数量</span>
          <strong>{{ formatQty(metrics.todayOutboundQty) }}</strong>
          <p>销售出库 + 采购退货</p>
        </article>
        <article class="metric-card">
          <span>当月出库数量</span>
          <strong>{{ formatQty(metrics.monthOutboundQty) }}</strong>
          <p>销售出库 + 采购退货</p>
        </article>
      </div>

      <div class="target-panel">
        <div class="target-panel__stat">
          <span>今日销售目标达成率</span>
          <strong>{{ formatPercent(dailySalesTargetRate) }}</strong>
        </div>
        <div class="target-panel__stat">
          <span>本月销售目标达成率</span>
          <strong>{{ formatPercent(monthlySalesTargetRate) }}</strong>
        </div>
        <div class="target-panel__bar">
          <el-progress :percentage="monthlySalesTargetProgress" :stroke-width="16" color="#2f7d62" />
        </div>
      </div>
    </section>
  </div>
</template>

<script>
import { listSaleOrder } from "@/api/pet/saleOrder"
import { listPurchaseOrder } from "@/api/pet/purchaseOrder"
import { listPurchaseReceipt } from "@/api/pet/purchaseReceipt"
import { listSaleOutbound } from "@/api/pet/saleOutbound"
import { listSaleReturn } from "@/api/pet/saleReturn"
import { listPurchaseReturn } from "@/api/pet/purchaseReturn"
import { listTransfer } from "@/api/pet/transfer"
import { getConfigKey } from "@/api/system/config"

function emptyPageResult() {
  return { rows: [], total: 0 }
}

const DEFAULT_DAILY_SALES_TARGET = 500
const DEFAULT_MONTHLY_SALES_TARGET = 800

export default {
  name: "PetDashboard",
  data() {
    return {
      loading: false,
      metrics: {
        todaySaleOrderCount: 0,
        monthSaleOrderCount: 0,
        todayInboundQty: 0,
        monthInboundQty: 0,
        todayOutboundQty: 0,
        monthOutboundQty: 0,
        todayApprovedReceivable: 0,
        monthApprovedReceivable: 0,
        salesDailyTarget: DEFAULT_DAILY_SALES_TARGET,
        salesMonthlyTarget: DEFAULT_MONTHLY_SALES_TARGET
      },
      pendingBuckets: {
        saleApproval: [],
        purchaseApproval: [],
        inboundProcess: [],
        outboundProcess: [],
        returnApproval: [],
        transferApproval: []
      },
      launchActions: [
        {
          key: "saleOrder",
          permission: "pet:saleOrder:add",
          title: "新建销售订单",
          desc: "直接进入销售订单并打开新增",
          icon: "el-icon-s-order",
          path: "/pet/sale/order",
          query: { action: "add" }
        },
        {
          key: "purchaseOrder",
          permission: "pet:purchaseOrder:add",
          title: "新建采购订单",
          desc: "快速发起采购补货单",
          icon: "el-icon-s-shop",
          path: "/pet/purchase/order",
          query: { action: "add" }
        },
        {
          key: "inbound",
          permission: "pet:purchaseReceipt:add",
          title: "新建入库单",
          desc: "快速进入采购入库处理",
          icon: "el-icon-download",
          path: "/pet/purchase/receipt",
          query: { action: "add" }
        },
        {
          key: "outbound",
          permission: "pet:saleOutbound:add",
          title: "新建出库单",
          desc: "快速进入销售出库处理",
          icon: "el-icon-upload2",
          path: "/pet/sale/outbound",
          query: { action: "add" }
        }
      ]
    }
  },
  computed: {
    availableLaunchActions() {
      return this.launchActions.filter(item => this.hasPermission(item.permission))
    },
    dailySalesTargetRate() {
      return this.calculateRate(this.metrics.todayApprovedReceivable, this.metrics.salesDailyTarget)
    },
    monthlySalesTargetRate() {
      return this.calculateRate(this.metrics.monthApprovedReceivable, this.metrics.salesMonthlyTarget)
    },
    monthlySalesTargetProgress() {
      return Math.min(100, Math.round(this.monthlySalesTargetRate))
    },
    todoGroups() {
      return [
        {
          key: "saleApproval",
          permission: "pet:saleOrder:list",
          title: "销售订单待审核",
          desc: "销售主管审批入口",
          count: this.pendingBuckets.saleApproval.length,
          path: "/pet/sale/order",
          query: { approvalStatus: "pending" },
          items: this.pendingBuckets.saleApproval.slice(0, 5)
        },
        {
          key: "purchaseApproval",
          permission: "pet:purchaseOrder:list",
          title: "采购订单待审核",
          desc: "采购主管审批入口",
          count: this.pendingBuckets.purchaseApproval.length,
          path: "/pet/purchase/order",
          query: { approvalStatus: "pending" },
          items: this.pendingBuckets.purchaseApproval.slice(0, 5)
        },
        {
          key: "inboundProcess",
          permission: "pet:purchaseReceipt:list",
          title: "采购入库待执行",
          desc: "仓配入库入口",
          count: this.pendingBuckets.inboundProcess.length,
          path: "/pet/purchase/receipt",
          query: { status: "draft" },
          items: this.pendingBuckets.inboundProcess.slice(0, 5)
        },
        {
          key: "outboundProcess",
          permission: "pet:saleOutbound:list",
          title: "销售出库待执行",
          desc: "仓配出库入口",
          count: this.pendingBuckets.outboundProcess.length,
          path: "/pet/sale/outbound",
          query: { status: "draft" },
          items: this.pendingBuckets.outboundProcess.slice(0, 5)
        },
        {
          key: "returnApproval",
          visible: this.hasAnyPermission(["pet:saleReturn:list", "pet:purchaseReturn:list"]),
          title: "退货单待审核",
          desc: "销售退货 + 采购退货",
          count: this.pendingBuckets.returnApproval.length,
          path: this.hasPermission("pet:saleReturn:list") ? "/pet/sale/return" : "/pet/purchase/return",
          query: { approvalStatus: "draft" },
          items: this.pendingBuckets.returnApproval.slice(0, 5)
        },
        {
          key: "transferApproval",
          permission: "pet:transfer:list",
          title: "调拨单待审核",
          desc: "库存调拨审批入口",
          count: this.pendingBuckets.transferApproval.length,
          path: "/pet/inventory/transfer",
          query: { approvalStatus: "draft" },
          items: this.pendingBuckets.transferApproval.slice(0, 5)
        }
      ].filter(group => group.visible !== false && (!group.permission || this.hasPermission(group.permission)))
    },
    todoTotal() {
      return this.todoGroups.reduce((sum, group) => sum + group.count, 0)
    }
  },
  created() {
    this.loadDashboard()
  },
  methods: {
    loadDashboard() {
      this.loading = true
      Promise.all([
        this.requestIfPermitted("pet:saleOrder:list", () => listSaleOrder({ pageNum: 1, pageSize: 500 }), emptyPageResult),
        this.requestIfPermitted("pet:purchaseOrder:list", () => listPurchaseOrder({ pageNum: 1, pageSize: 500 }), emptyPageResult),
        this.requestIfPermitted("pet:purchaseReceipt:list", () => listPurchaseReceipt({ pageNum: 1, pageSize: 500 }), emptyPageResult),
        this.requestIfPermitted("pet:saleOutbound:list", () => listSaleOutbound({ pageNum: 1, pageSize: 500 }), emptyPageResult),
        this.requestIfPermitted("pet:saleReturn:list", () => listSaleReturn({ pageNum: 1, pageSize: 500 }), emptyPageResult),
        this.requestIfPermitted("pet:purchaseReturn:list", () => listPurchaseReturn({ pageNum: 1, pageSize: 500 }), emptyPageResult),
        this.requestIfPermitted("pet:transfer:list", () => listTransfer({ pageNum: 1, pageSize: 500 }), emptyPageResult),
        getConfigKey("pet.dashboard.salesDailyTarget").catch(() => ({ msg: "" })),
        getConfigKey("pet.dashboard.salesMonthlyTarget").catch(() => ({ msg: "" }))
      ]).then(([
        orderRes,
        purchaseOrderRes,
        purchaseReceiptRes,
        saleOutboundRes,
        saleReturnRes,
        purchaseReturnRes,
        transferRes,
        dailyTargetRes,
        monthlyTargetRes
      ]) => {
        const orderRows = orderRes.rows || []
        const purchaseOrderRows = purchaseOrderRes.rows || []
        const purchaseReceiptRows = purchaseReceiptRes.rows || []
        const saleOutboundRows = saleOutboundRes.rows || []
        const saleReturnRows = saleReturnRes.rows || []
        const purchaseReturnRows = purchaseReturnRes.rows || []
        const transferRows = transferRes.rows || []

        this.metrics.salesDailyTarget = this.resolveConfigNumber(dailyTargetRes.msg, DEFAULT_DAILY_SALES_TARGET)
        this.metrics.salesMonthlyTarget = this.resolveConfigNumber(monthlyTargetRes.msg, DEFAULT_MONTHLY_SALES_TARGET)

        this.applyOperationalMetrics(orderRows, purchaseReceiptRows, saleOutboundRows, saleReturnRows, purchaseReturnRows)
        this.buildPendingBuckets(orderRows, purchaseOrderRows, purchaseReceiptRows, saleOutboundRows, saleReturnRows, purchaseReturnRows, transferRows)
      }).finally(() => {
        this.loading = false
      })
    },
    hasPermission(permission) {
      return this.$auth.hasPermi(permission)
    },
    hasAnyPermission(permissions) {
      return permissions.some(permission => this.hasPermission(permission))
    },
    requestIfPermitted(permission, request, fallbackFactory) {
      if (!this.hasPermission(permission)) {
        return Promise.resolve(fallbackFactory())
      }
      return request().catch(() => fallbackFactory())
    },
    buildPendingBuckets(orderRows, purchaseOrderRows, purchaseReceiptRows, saleOutboundRows, saleReturnRows, purchaseReturnRows, transferRows) {
      const sortByDateDesc = (a, b) => this.parseDateValue(b.bizDate) - this.parseDateValue(a.bizDate)

      this.pendingBuckets.saleApproval = (orderRows || [])
        .filter(item => item.approvalStatus === "pending")
        .map(item => ({
          key: `sale-${item.orderId}`,
          bizNo: item.orderNo,
          counterparty: item.customerName,
          bizDate: item.orderDate || item.createTime,
          path: "/pet/sale/order",
          query: { orderNo: item.orderNo, approvalStatus: "pending" }
        }))
        .sort(sortByDateDesc)

      this.pendingBuckets.purchaseApproval = (purchaseOrderRows || [])
        .filter(item => item.approvalStatus === "pending")
        .map(item => ({
          key: `purchase-${item.orderId}`,
          bizNo: item.orderNo,
          counterparty: item.supplierName,
          bizDate: item.orderDate || item.createTime,
          path: "/pet/purchase/order",
          query: { orderNo: item.orderNo, approvalStatus: "pending" }
        }))
        .sort(sortByDateDesc)

      this.pendingBuckets.inboundProcess = (purchaseReceiptRows || [])
        .filter(item => item.status === "draft")
        .map(item => ({
          key: `receipt-${item.receiptId}`,
          bizNo: item.receiptNo,
          counterparty: item.supplierName,
          bizDate: item.receiptDate || item.createTime,
          path: "/pet/purchase/receipt",
          query: { receiptNo: item.receiptNo, status: "draft" }
        }))
        .sort(sortByDateDesc)

      this.pendingBuckets.outboundProcess = (saleOutboundRows || [])
        .filter(item => item.status === "draft")
        .map(item => ({
          key: `outbound-${item.outboundId}`,
          bizNo: item.outboundNo,
          counterparty: item.customerName,
          bizDate: item.outboundDate || item.createTime,
          path: "/pet/sale/outbound",
          query: { outboundNo: item.outboundNo, status: "draft" }
        }))
        .sort(sortByDateDesc)

      const saleReturnPending = (saleReturnRows || [])
        .filter(item => item.approvalStatus === "draft")
        .map(item => ({
          key: `sale-return-${item.returnId}`,
          bizNo: item.returnNo,
          counterparty: item.customerName,
          bizDate: item.returnDate || item.createTime,
          path: "/pet/sale/return",
          query: { returnNo: item.returnNo, approvalStatus: "draft" }
        }))

      const purchaseReturnPending = (purchaseReturnRows || [])
        .filter(item => item.approvalStatus === "draft")
        .map(item => ({
          key: `purchase-return-${item.returnId}`,
          bizNo: item.returnNo,
          counterparty: item.supplierName,
          bizDate: item.returnDate || item.createTime,
          path: "/pet/purchase/return",
          query: { returnNo: item.returnNo, approvalStatus: "draft" }
        }))

      this.pendingBuckets.returnApproval = [...saleReturnPending, ...purchaseReturnPending].sort(sortByDateDesc)

      this.pendingBuckets.transferApproval = (transferRows || [])
        .filter(item => item.approvalStatus === "draft")
        .map(item => ({
          key: `transfer-${item.transferId}`,
          bizNo: item.transferNo,
          counterparty: `${item.outWarehouseName || "-"} -> ${item.inWarehouseName || "-"}`,
          bizDate: item.transferDate || item.createTime,
          path: "/pet/inventory/transfer",
          query: { transferNo: item.transferNo, approvalStatus: "draft" }
        }))
        .sort(sortByDateDesc)
    },
    applyOperationalMetrics(orderRows, purchaseReceiptRows, saleOutboundRows, saleReturnRows, purchaseReturnRows) {
      const today = new Date()
      const approvedOrders = orderRows.filter(item => item.approvalStatus === "approved")
      const completedInboundDocs = []
      const completedOutboundDocs = []

      purchaseReceiptRows
        .filter(item => item.status === "completed")
        .forEach(item => {
          completedInboundDocs.push({
            date: item.receiptDate || item.finishTime || item.createTime,
            qty: item.totalQty
          })
        })

      saleReturnRows
        .filter(item => item.status === "completed")
        .forEach(item => {
          completedInboundDocs.push({
            date: item.returnDate || item.finishTime || item.createTime,
            qty: item.totalQty
          })
        })

      saleOutboundRows
        .filter(item => item.status === "completed")
        .forEach(item => {
          completedOutboundDocs.push({
            date: item.outboundDate || item.finishTime || item.createTime,
            qty: item.totalQty
          })
        })

      purchaseReturnRows
        .filter(item => item.status === "completed")
        .forEach(item => {
          completedOutboundDocs.push({
            date: item.returnDate || item.finishTime || item.createTime,
            qty: item.totalQty
          })
        })

      this.metrics.todaySaleOrderCount = orderRows.filter(item => this.isSameDay(item.orderDate || item.createTime, today)).length
      this.metrics.monthSaleOrderCount = orderRows.filter(item => this.isSameMonth(item.orderDate || item.createTime, today)).length
      this.metrics.todayApprovedReceivable = approvedOrders
        .filter(item => this.isSameDay(item.orderDate || item.reviewTime || item.createTime, today))
        .reduce((sum, item) => sum + this.toNumber(item.receivableAmount), 0)
      this.metrics.monthApprovedReceivable = approvedOrders
        .filter(item => this.isSameMonth(item.orderDate || item.reviewTime || item.createTime, today))
        .reduce((sum, item) => sum + this.toNumber(item.receivableAmount), 0)
      this.metrics.todayInboundQty = completedInboundDocs
        .filter(item => this.isSameDay(item.date, today))
        .reduce((sum, item) => sum + this.toNumber(item.qty), 0)
      this.metrics.monthInboundQty = completedInboundDocs
        .filter(item => this.isSameMonth(item.date, today))
        .reduce((sum, item) => sum + this.toNumber(item.qty), 0)
      this.metrics.todayOutboundQty = completedOutboundDocs
        .filter(item => this.isSameDay(item.date, today))
        .reduce((sum, item) => sum + this.toNumber(item.qty), 0)
      this.metrics.monthOutboundQty = completedOutboundDocs
        .filter(item => this.isSameMonth(item.date, today))
        .reduce((sum, item) => sum + this.toNumber(item.qty), 0)
    },
    goLaunch(action) {
      this.$router.push({ path: action.path, query: action.query || {} }).catch(() => {})
    },
    jumpTodo(item) {
      this.$router.push({ path: item.path, query: item.query || {} }).catch(() => {})
    },
    jumpGroup(group) {
      this.$router.push({ path: group.path, query: group.query || {} }).catch(() => {})
    },
    toNumber(value) {
      const amount = Number(value || 0)
      return Number.isNaN(amount) ? 0 : amount
    },
    toDate(value) {
      if (!value) {
        return null
      }
      if (value instanceof Date) {
        return Number.isNaN(value.getTime()) ? null : value
      }
      const normalized = typeof value === "string" ? value.replace(/-/g, "/") : value
      const date = new Date(normalized)
      return Number.isNaN(date.getTime()) ? null : date
    },
    parseDateValue(value) {
      const date = this.toDate(value)
      return date ? date.getTime() : 0
    },
    isSameDay(value, referenceDate) {
      const date = this.toDate(value)
      if (!date) {
        return false
      }
      return date.getFullYear() === referenceDate.getFullYear() &&
        date.getMonth() === referenceDate.getMonth() &&
        date.getDate() === referenceDate.getDate()
    },
    isSameMonth(value, referenceDate) {
      const date = this.toDate(value)
      if (!date) {
        return false
      }
      return date.getFullYear() === referenceDate.getFullYear() && date.getMonth() === referenceDate.getMonth()
    },
    formatDate(value) {
      if (!value) {
        return "-"
      }
      const date = this.toDate(value)
      if (!date) {
        return value
      }
      const year = date.getFullYear()
      const month = `${date.getMonth() + 1}`.padStart(2, "0")
      const day = `${date.getDate()}`.padStart(2, "0")
      return `${year}-${month}-${day}`
    },
    formatQty(value) {
      return this.toNumber(value).toFixed(3).replace(/\.?0+$/, "")
    },
    formatPercent(value) {
      return `${this.toNumber(value).toFixed(1)}%`
    },
    calculateRate(actual, target) {
      const base = this.toNumber(target)
      if (base <= 0) {
        return 0
      }
      return (this.toNumber(actual) / base) * 100
    },
    resolveConfigNumber(value, fallback) {
      const parsed = Number(value)
      return Number.isFinite(parsed) && parsed > 0 ? parsed : fallback
    }
  }
}
</script>

<style lang="scss" scoped>
.pet-dashboard {
  display: grid;
  gap: 16px;
  padding-top: 20px;
}

.block {
  background: #ffffff;
  border: 1px solid #e6ede9;
  border-radius: 16px;
  padding: 18px;
  box-shadow: 0 8px 24px rgba(24, 58, 47, 0.05);
}

.block__head {
  display: flex;
  justify-content: space-between;
  align-items: flex-end;
  gap: 16px;
  margin-bottom: 14px;
}

.block__eyebrow {
  display: block;
  font-size: 12px;
  color: #7a8680;
  letter-spacing: 0.06em;
  text-transform: uppercase;
}

.block__head h2 {
  margin: 6px 0 0;
  font-size: 24px;
  color: #1f3d31;
}

.block__desc {
  font-size: 13px;
  color: #6b7872;
}

.quick-grid {
  display: grid;
  grid-template-columns: repeat(4, minmax(0, 1fr));
  gap: 12px;
}

.quick-card {
  border: 1px solid #dae7e0;
  border-radius: 14px;
  padding: 14px;
  text-align: left;
  background: linear-gradient(180deg, #f8fcfa, #ffffff);
  cursor: pointer;
}

.quick-card:hover {
  border-color: #85b7a2;
  transform: translateY(-2px);
}

.quick-card__icon {
  width: 36px;
  height: 36px;
  border-radius: 10px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: #edf7f2;
  color: #2f7d62;
  margin-bottom: 10px;
}

.quick-card strong {
  display: block;
  font-size: 16px;
  color: #203b31;
  margin-bottom: 6px;
}

.quick-card p {
  margin: 0;
  font-size: 13px;
  line-height: 1.6;
  color: #66736d;
  min-height: 42px;
}

.quick-card em {
  display: inline-block;
  margin-top: 10px;
  font-style: normal;
  font-size: 12px;
  color: #2f7d62;
}

.todo-summary {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 12px;
}

.todo-summary__total {
  font-size: 16px;
  font-weight: 700;
  color: #1f3d31;
}

.todo-grid {
  display: grid;
  grid-template-columns: repeat(3, minmax(0, 1fr));
  gap: 12px;
}

.todo-card {
  border: 1px solid #dde7e2;
  border-radius: 14px;
  padding: 12px;
  background: #fcfefd;
}

.todo-card__head {
  display: flex;
  justify-content: space-between;
  gap: 10px;
  margin-bottom: 8px;
}

.todo-card__head strong {
  font-size: 15px;
  color: #203b31;
}

.todo-card__head p {
  margin: 4px 0 0;
  font-size: 12px;
  color: #75817b;
}

.todo-list {
  display: grid;
  gap: 6px;
}

.todo-item {
  width: 100%;
  border: 1px solid #e3ece7;
  border-radius: 10px;
  padding: 8px 10px;
  background: #ffffff;
  display: flex;
  align-items: center;
  justify-content: space-between;
  cursor: pointer;
}

.todo-item__main {
  text-align: left;
}

.todo-item__main strong {
  display: block;
  font-size: 13px;
  color: #1f3d31;
}

.todo-item__main span {
  font-size: 12px;
  color: #7a8580;
}

.todo-empty {
  font-size: 13px;
  color: #8c9792;
  padding: 10px 0;
}

.metric-grid {
  display: grid;
  grid-template-columns: repeat(3, minmax(0, 1fr));
  gap: 12px;
  margin-bottom: 14px;
}

.metric-card {
  border: 1px solid #dfe8e3;
  border-radius: 14px;
  padding: 14px;
  background: linear-gradient(180deg, #f7fcf9, #ffffff);
}

.metric-card span {
  font-size: 12px;
  color: #73807a;
}

.metric-card strong {
  display: block;
  margin: 8px 0 6px;
  font-size: 28px;
  color: #1f3d31;
}

.metric-card p {
  margin: 0;
  font-size: 12px;
  color: #7d8883;
}

.target-panel {
  border: 1px solid #dce7e2;
  border-radius: 14px;
  padding: 14px;
  background: #fcfffd;
}

.target-panel__stat {
  display: flex;
  justify-content: space-between;
  margin-bottom: 8px;
}

.target-panel__stat span {
  font-size: 13px;
  color: #66746d;
}

.target-panel__stat strong {
  font-size: 16px;
  color: #1f3d31;
}

.block-empty {
  padding: 18px 0;
  font-size: 13px;
  color: #8c9792;
}

@media (max-width: 1200px) {
  .quick-grid,
  .todo-grid,
  .metric-grid {
    grid-template-columns: repeat(2, minmax(0, 1fr));
  }
}

@media (max-width: 768px) {
  .block__head {
    flex-direction: column;
    align-items: flex-start;
  }

  .quick-grid,
  .todo-grid,
  .metric-grid {
    grid-template-columns: 1fr;
  }
}
</style>
