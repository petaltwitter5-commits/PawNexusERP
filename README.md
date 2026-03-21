# PawNexus ERP

基于 `RuoYi-Vue 3.9.1` 定制的宠物经销商 ERP 项目，覆盖客户、销售、采购、库存、财务、基础数据和组织架构等核心业务模块。

当前代码基线采用：

- 后端：`Spring Boot 3.5.11` + `Spring Security` + `MyBatis`
- 前端：`Vue 2` + `Element UI`
- 运行环境：`JDK 17`、`MySQL 8.x`、`Redis`

根据 `2026-03-15` 的审计文档，ERP 范围内 29 个功能点已完成 29 个，完成率为 `100%`。详细说明见 `../docs/pet-erp-completion-progress.md`。

## 1. 项目定位

本仓库不是通用若依模板展示仓，而是面向宠物经销业务的 ERP 实现版本，目标是提供一套可直接运行、可继续扩展的进销存与财务协同底座。

核心业务能力包括：

- 首页仪表盘：快捷入口、待办聚合、今日与本月经营指标
- 客户管理：客户档案、客户跟进、客户导入、历史订单
- 销售管理：销售订单、销售出库、销售退货、销售换货、销售报表
- 采购管理：采购订单、采购入库、采购退货、采购报表
- 库存管理：库存台账、出入库流水、调拨、库存预警、库存报表
- 财务管理：应收、应付、收款、付款、其他收入
- 基础数据：商品、分类、供应商、仓库
- 组织架构：部门、岗位、人员，复用若依系统模块

## 2. 目录结构

```text
ruoyi-vue/
├── ruoyi-admin/        Spring Boot 启动模块与 Web Controller
├── ruoyi-framework/    安全、鉴权、全局配置
├── ruoyi-system/       若依系统管理模块
├── ruoyi-quartz/       定时任务模块
├── ruoyi-generator/    代码生成模块
├── ruoyi-common/       通用工具与基础能力
├── ruoyi-pet/          ERP 业务域模型、Mapper、Service
├── ruoyi-ui/           Vue 2 前端
├── sql/                若依基础库与部分 ERP 菜单 SQL
└── README.md           当前文件
```

ERP 相关核心路径：

- 后端控制器：`ruoyi-admin/src/main/java/com/ruoyi/web/controller/pet`
- 后端业务代码：`ruoyi-pet/src/main/java/com/ruoyi/pet`
- 前端页面：`ruoyi-ui/src/views/pet`
- 前端接口：`ruoyi-ui/src/api/pet`
- ERP 设计与审计文档：`../docs`
- ERP 业务 SQL：`../sql`

## 3. 已实现模块

| 一级模块 | 二级能力 |
|---|---|
| 首页 | 仪表盘、待办工作台、实时经营指标 |
| 客户管理 | 客户档案 CRUD、客户跟进、客户导入、历史订单 |
| 销售管理 | 销售订单、销售出库、销售退货、销售换货、销售报表 |
| 采购管理 | 采购订单、采购入库、采购退货、采购报表 |
| 库存管理 | 库存台账、库存流水、调拨管理、库存预警、库存报表 |
| 财务管理 | 应收账款、应付账款、收款单、付款单、其他收入 |
| 基础数据 | 商品分类、商品、供应商、仓库 |
| 组织架构 | 部门、岗位、用户、角色权限 |

相关文档：

- 实施方案：`../docs/ruoyi-vue-pet-erp-implementation.md`
- 完成进度：`../docs/pet-erp-completion-progress.md`
- 测试用例 Excel：`../docs/pet-erp-core-test-cases.xlsx`

## 4. 环境要求

建议本地开发环境：

- `JDK 17`
- `Maven 3.9+`
- `Node.js 16 LTS` 或 `18 LTS`
- `MySQL 8.x`
- `Redis 6+`

默认开发配置位于：

- 后端主配置：`ruoyi-admin/src/main/resources/application.yml`
- 数据源配置：`ruoyi-admin/src/main/resources/application-druid.yml`
- 前端代理配置：`ruoyi-ui/vue.config.js`

当前仓库默认开发参数：

- 后端端口：`8080`
- 前端开发端口：`80`
- Redis：`localhost:6379`
- MySQL：`localhost:3306/ry-vue`

敏感配置清理约定：

- `ruoyi-admin/src/main/resources/application-druid.yml` 中不再提交真实数据库地址、用户名、密码
- 运行时通过环境变量注入：`DB_URL`、`DB_USERNAME`、`DB_PASSWORD`
- Druid 监控页账号通过 `DRUID_LOGIN_USERNAME`、`DRUID_LOGIN_PASSWORD` 注入
- 未显式注入时，仓库仅保留本地开发默认值或空值，避免把生产/公网凭据写入 Git 历史

如需本地调整，请优先使用环境变量或本地私有配置后再启动服务。

## 5. 数据库初始化

建议按照下面顺序导入 SQL：

1. `sql/ry_20250522.sql`
2. `sql/quartz.sql`
3. `../sql/pet_erp_schema.sql`
4. `../sql/pet_erp_menu.sql`
5. `sql/pet_erp_base_menu.sql`
6. `sql/pet_erp_sale_menu.sql`
7. `sql/pet_erp_sale_outbound_menu.sql`
8. `sql/pet_erp_sale_return_menu.sql`
9. `sql/pet_erp_purchase_menu.sql`
10. `sql/pet_erp_purchase_receipt_menu.sql`
11. `sql/pet_erp_purchase_return_menu.sql`
12. `sql/pet_erp_inventory_menu.sql`
13. `sql/pet_erp_transfer_menu.sql`
14. `../sql/pet_erp_demo_data.sql`（可选）

说明：

- 若依基础表与权限表来自 `ruoyi-vue/sql`
- ERP 业务表、总菜单和演示数据来自仓库根目录 `sql`
- ERP 表统一使用 `pet_*` 前缀
- 权限标识统一使用 `pet:module:action`

## 6. 启动方式

### 6.1 启动后端

在 `ruoyi-vue/` 目录执行：

```bash
mvn clean package -Dmaven.test.skip=true
java -jar ruoyi-admin/target/ruoyi-admin.jar
```

也可以使用仓库内脚本：

```bash
bin\package.bat
bin\run.bat
```

如果只想本地开发联调，也可以直接在 IDE 中运行 `ruoyi-admin` 的启动类。

### 6.2 启动前端

在 `ruoyi-vue/ruoyi-ui/` 目录执行：

```bash
npm install
npm run dev
```

默认访问地址：

- 前端：`http://localhost`
- 后端接口：`http://localhost:8080`
- Swagger UI：`http://localhost:8080/swagger-ui.html`
- OpenAPI：`http://localhost:8080/v3/api-docs`

## 7. 业务代码位置

### 后端模块映射

- 客户：`PetCustomerController`、`PetCustomerFollowController`
- 销售：`PetSaleOrderController`、`PetSaleOutboundController`、`PetSaleReturnController`、`PetSaleExchangeController`
- 采购：`PetPurchaseOrderController`、`PetPurchaseReceiptController`、`PetPurchaseReturnController`
- 库存：`PetStockController`、`PetStockTxnController`、`PetTransferOrderController`
- 财务：`PetArBillController`、`PetApBillController`、`PetReceiptOrderController`、`PetPaymentOrderController`、`PetOtherIncomeController`
- 基础数据：`PetProductController`、`PetProductCategoryController`、`PetSupplierController`、`PetWarehouseController`

### 前端页面映射

- 仪表盘：`ruoyi-ui/src/views/pet/dashboard`
- 客户：`ruoyi-ui/src/views/pet/customer`
- 销售：`ruoyi-ui/src/views/pet/sale`
- 采购：`ruoyi-ui/src/views/pet/purchase`
- 库存：`ruoyi-ui/src/views/pet/inventory`
- 财务：`ruoyi-ui/src/views/pet/finance`
- 基础数据：`ruoyi-ui/src/views/pet/base`

## 8. 测试与验收资料

仓库根目录包含一组本地联调用脚本，可用于接口探测和基础回归：

- `../run_tests.js`
- `../run_full_tests.js`
- `../run_business_tests.js`
- `../disable_captcha.js`
- `../restore_captcha.js`

文档与测试资产：

- 审计进度：`../docs/pet-erp-completion-progress.md`
- 测试用例表：`../docs/pet-erp-core-test-cases.xlsx`

如果你已经准备好 token 文件和本地环境，可以在仓库根目录执行这些脚本做快速验证。

## 9. 常用开发说明

- 业务代码优先放在 `com.ruoyi.pet.*`
- 保持现有分层：`controller -> service -> mapper -> domain`
- 新增前端接口时，优先归档到 `ruoyi-ui/src/api/pet`
- 新增 ERP 菜单或权限时，保持 `pet:module:action` 命名风格
- 修改前端环境变量或代理配置后，需要重启 `npm run dev`
- 本地联调依赖 MySQL 和 Redis；如果其中一个未启动，登录、菜单、验证码或缓存相关功能可能异常

## 10. 后续建议

当前版本已经具备核心进销存主链路和基础经营分析能力。下一阶段建议优先推进：

1. 报表口径统一与仪表盘钻取
2. 更完整的异常场景测试与 UAT
3. 审批链增强与经营分析深化

如果你准备继续扩展功能，建议先阅读：

- `../docs/ruoyi-vue-pet-erp-implementation.md`
- `../docs/pet-erp-completion-progress.md`
