/*
 Navicat Premium Dump SQL

 Source Server         : PawnexusERP
 Source Server Type    : MySQL
 Source Server Version : 80035 (8.0.35)
 Source Host           : 43.138.113.170:3307
 Source Schema         : ry-vue

 Target Server Type    : MySQL
 Target Server Version : 80035 (8.0.35)
 File Encoding         : 65001

 Date: 20/03/2026 21:05:40
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for gen_table
-- ----------------------------
DROP TABLE IF EXISTS `gen_table`;
CREATE TABLE `gen_table`  (
  `table_id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `table_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '表名称',
  `table_comment` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '表描述',
  `sub_table_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '关联子表的表名',
  `sub_table_fk_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '子表关联的外键名',
  `class_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '实体类名称',
  `tpl_category` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'crud' COMMENT '使用的模板（crud单表操作 tree树表操作）',
  `tpl_web_type` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '前端模板类型（element-ui模版 element-plus模版）',
  `package_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '生成包路径',
  `module_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '生成模块名',
  `business_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '生成业务名',
  `function_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '生成功能名',
  `function_author` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '生成功能作者',
  `gen_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '生成代码方式（0zip压缩包 1自定义路径）',
  `gen_path` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '/' COMMENT '生成路径（不填默认项目路径）',
  `options` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '其它生成选项',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`table_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '代码生成业务表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of gen_table
-- ----------------------------

-- ----------------------------
-- Table structure for gen_table_column
-- ----------------------------
DROP TABLE IF EXISTS `gen_table_column`;
CREATE TABLE `gen_table_column`  (
  `column_id` bigint NOT NULL AUTO_INCREMENT COMMENT '编号',
  `table_id` bigint NULL DEFAULT NULL COMMENT '归属表编号',
  `column_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '列名称',
  `column_comment` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '列描述',
  `column_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '列类型',
  `java_type` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'JAVA类型',
  `java_field` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'JAVA字段名',
  `is_pk` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '是否主键（1是）',
  `is_increment` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '是否自增（1是）',
  `is_required` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '是否必填（1是）',
  `is_insert` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '是否为插入字段（1是）',
  `is_edit` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '是否编辑字段（1是）',
  `is_list` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '是否列表字段（1是）',
  `is_query` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '是否查询字段（1是）',
  `query_type` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'EQ' COMMENT '查询方式（等于、不等于、大于、小于、范围）',
  `html_type` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '显示类型（文本框、文本域、下拉框、复选框、单选框、日期控件）',
  `dict_type` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '字典类型',
  `sort` int NULL DEFAULT NULL COMMENT '排序',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`column_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '代码生成业务表字段' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of gen_table_column
-- ----------------------------

-- ----------------------------
-- Table structure for pet_ap_bill
-- ----------------------------
DROP TABLE IF EXISTS `pet_ap_bill`;
CREATE TABLE `pet_ap_bill`  (
  `bill_id` bigint NOT NULL AUTO_INCREMENT COMMENT '应付单ID',
  `bill_no` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '应付单号',
  `source_type` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '来源类型',
  `source_id` bigint NULL DEFAULT NULL COMMENT '来源单ID',
  `source_no` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '来源单号',
  `supplier_id` bigint NOT NULL COMMENT '供应商ID',
  `supplier_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '供应商名称',
  `bill_date` date NOT NULL COMMENT '业务日期',
  `due_date` date NULL DEFAULT NULL COMMENT '到期日期',
  `original_amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '原始金额',
  `settled_amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '已核销金额',
  `balance_amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '未核销金额',
  `status` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'open' COMMENT '状态',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`bill_id`) USING BTREE,
  UNIQUE INDEX `uk_pet_ap_bill_no`(`bill_no` ASC) USING BTREE,
  INDEX `idx_pet_ap_bill_supplier`(`supplier_id` ASC) USING BTREE,
  INDEX `idx_pet_ap_bill_source`(`source_type` ASC, `source_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '应付账款台账' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pet_ap_bill
-- ----------------------------
INSERT INTO `pet_ap_bill` VALUES (1, 'AP20260320153833ED92', 'PURCHASE_ORDER', 2, 'PO20260320131627BA35', 1, '测试供应商_自动化', '2026-03-20', '2026-04-19', 4.00, 0.00, 4.00, 'open', NULL, 'system', '2026-03-20 15:38:35', '', '2026-03-20 15:38:35');
INSERT INTO `pet_ap_bill` VALUES (2, 'AP202603201538345DC8', 'PURCHASE_ORDER', 1, 'PO202603201311403AC6', 1, '测试供应商_自动化', '2026-03-20', '2026-04-19', 1.00, 0.00, 1.00, 'open', NULL, 'system', '2026-03-20 15:38:35', '', '2026-03-20 15:38:35');

-- ----------------------------
-- Table structure for pet_approval_log
-- ----------------------------
DROP TABLE IF EXISTS `pet_approval_log`;
CREATE TABLE `pet_approval_log`  (
  `log_id` bigint NOT NULL AUTO_INCREMENT COMMENT '审批记录ID',
  `biz_type` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '业务类型',
  `biz_id` bigint NOT NULL COMMENT '业务单ID',
  `biz_no` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '业务单号',
  `step_no` int NULL DEFAULT 1 COMMENT '审批步骤',
  `approver_id` bigint NULL DEFAULT NULL COMMENT '审批人ID',
  `approver_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '审批人',
  `action` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '动作',
  `from_status` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '原状态',
  `to_status` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '目标状态',
  `opinion` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '审批意见',
  `action_time` datetime NOT NULL COMMENT '审批时间',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`log_id`) USING BTREE,
  INDEX `idx_pet_approval_log_biz`(`biz_type` ASC, `biz_id` ASC) USING BTREE,
  INDEX `idx_pet_approval_log_time`(`action_time` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '审批记录' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pet_approval_log
-- ----------------------------
INSERT INTO `pet_approval_log` VALUES (1, 'SALE_ORDER', 1, 'SO202603201335448198', 1, 1, '若依', 'submit', 'draft', 'pending', NULL, '2026-03-20 13:35:48', 'admin', '2026-03-20 13:35:48');
INSERT INTO `pet_approval_log` VALUES (2, 'SALE_ORDER', 1, 'SO202603201335448198', 2, 1, '若依', 'reject', 'pending', 'rejected', '客户价格需要重新确认，请补充说明后再提交', '2026-03-20 13:37:40', 'admin', '2026-03-20 13:37:40');
INSERT INTO `pet_approval_log` VALUES (3, 'SALE_ORDER', 2, 'SO20260320203832C7D0', 1, 1, '若依', 'submit', 'draft', 'pending', NULL, '2026-03-20 20:38:43', 'admin', '2026-03-20 20:38:43');
INSERT INTO `pet_approval_log` VALUES (4, 'SALE_ORDER', 2, 'SO20260320203832C7D0', 2, 1, '若依', 'approve', 'pending', 'approved', '订单信息核对无误，审批通过', '2026-03-20 20:39:00', 'admin', '2026-03-20 20:39:00');

-- ----------------------------
-- Table structure for pet_ar_bill
-- ----------------------------
DROP TABLE IF EXISTS `pet_ar_bill`;
CREATE TABLE `pet_ar_bill`  (
  `bill_id` bigint NOT NULL AUTO_INCREMENT COMMENT '应收单ID',
  `bill_no` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '应收单号',
  `source_type` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '来源类型',
  `source_id` bigint NULL DEFAULT NULL COMMENT '来源单ID',
  `source_no` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '来源单号',
  `customer_id` bigint NOT NULL COMMENT '客户ID',
  `customer_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '客户名称',
  `bill_date` date NOT NULL COMMENT '业务日期',
  `due_date` date NULL DEFAULT NULL COMMENT '到期日期',
  `original_amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '原始金额',
  `settled_amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '已核销金额',
  `balance_amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '未核销金额',
  `status` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'open' COMMENT '状态',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`bill_id`) USING BTREE,
  UNIQUE INDEX `uk_pet_ar_bill_no`(`bill_no` ASC) USING BTREE,
  INDEX `idx_pet_ar_bill_customer`(`customer_id` ASC) USING BTREE,
  INDEX `idx_pet_ar_bill_source`(`source_type` ASC, `source_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '应收账款台账' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pet_ar_bill
-- ----------------------------
INSERT INTO `pet_ar_bill` VALUES (1, 'AR2026032020393401EB', 'SALE_ORDER', 2, 'SO20260320203832C7D0', 4, '河马', '2026-03-20', '2026-04-19', 50000.00, 0.00, 50000.00, 'open', NULL, 'system', '2026-03-20 20:39:34', 'system', '2026-03-20 20:40:47');

-- ----------------------------
-- Table structure for pet_customer
-- ----------------------------
DROP TABLE IF EXISTS `pet_customer`;
CREATE TABLE `pet_customer`  (
  `customer_id` bigint NOT NULL AUTO_INCREMENT COMMENT '客户ID',
  `customer_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '客户编码',
  `customer_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '客户名称',
  `customer_type` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'NORMAL' COMMENT '客户类型',
  `contact_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '联系人',
  `contact_phone` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '联系电话',
  `province` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '省',
  `city` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '市',
  `district` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '区',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '详细地址',
  `credit_limit` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '信用额度',
  `salesperson_id` bigint NULL DEFAULT NULL COMMENT '跟进业务员ID',
  `salesperson_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '跟进业务员',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标记（0存在 2删除）',
  PRIMARY KEY (`customer_id`) USING BTREE,
  UNIQUE INDEX `uk_pet_customer_code`(`customer_code` ASC) USING BTREE,
  INDEX `idx_pet_customer_name`(`customer_name` ASC) USING BTREE,
  INDEX `idx_pet_customer_salesperson`(`salesperson_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '客户档案' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pet_customer
-- ----------------------------
INSERT INTO `pet_customer` VALUES (1, 'CUS_AUTO_001', '测试客户_自动化', 'NORMAL', '王五', '13800138002', NULL, NULL, NULL, NULL, 0.00, NULL, NULL, '0', NULL, 'admin', '2026-03-16 11:24:52', '', '2026-03-16 11:24:52', '0');
INSERT INTO `pet_customer` VALUES (2, 'AUTO_CUS001', 'AUTO_测试宠物店(已修改)', 'NORMAL', '赵六', '13900000004', NULL, NULL, NULL, NULL, 0.00, NULL, NULL, '0', NULL, 'admin', '2026-03-16 11:26:29', 'admin', '2026-03-16 11:26:29', '2');
INSERT INTO `pet_customer` VALUES (3, 'CUS_AUTO_002', '测试客户2', 'NORMAL', '测试联系人2', '13245678910', '省', '市', '区', '详细地址', 0.00, NULL, '测试业务员2', '0', '备注', 'ry', '2026-03-20 13:26:24', 'admin', '2026-03-20 16:44:45', '0');
INSERT INTO `pet_customer` VALUES (4, '2', '河马', 'NORMAL', NULL, NULL, NULL, NULL, NULL, NULL, 0.00, NULL, NULL, '0', NULL, 'admin', '2026-03-20 20:25:54', '', '2026-03-20 20:25:54', '0');
INSERT INTO `pet_customer` VALUES (5, 'CUS_AUTO_003', '测试客户3', 'NORMAL', '测试联系人3', '1456798321', '省', '市', '区', '详细地址', 0.00, NULL, '测试业务员3', '0', NULL, 'admin', '2026-03-20 20:54:49', '', '2026-03-20 20:54:49', '0');
INSERT INTO `pet_customer` VALUES (6, 'CUS_AUTO_004', '测试客户4', 'NORMAL', '测试联系人4', '1456798321', '省', '市', '区', '详细地址', 0.00, NULL, '测试业务员4', '0', NULL, 'admin', '2026-03-20 20:55:40', '', '2026-03-20 20:55:40', '0');

-- ----------------------------
-- Table structure for pet_customer_follow
-- ----------------------------
DROP TABLE IF EXISTS `pet_customer_follow`;
CREATE TABLE `pet_customer_follow`  (
  `follow_id` bigint NOT NULL AUTO_INCREMENT COMMENT '跟进ID',
  `customer_id` bigint NOT NULL COMMENT '客户ID',
  `follow_date` datetime NOT NULL COMMENT '跟进时间',
  `follow_type` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'PHONE' COMMENT '跟进方式',
  `content` varchar(1000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '跟进内容',
  `next_follow_time` datetime NULL DEFAULT NULL COMMENT '下次跟进时间',
  `owner_id` bigint NULL DEFAULT NULL COMMENT '跟进人ID',
  `owner_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '跟进人',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`follow_id`) USING BTREE,
  INDEX `idx_pet_customer_follow_customer`(`customer_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '客户跟进记录' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pet_customer_follow
-- ----------------------------
INSERT INTO `pet_customer_follow` VALUES (1, 3, '2026-03-20 13:32:37', 'PHONE', '跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容', '2026-03-20 13:32:41', NULL, '测试跟进人', '备注', 'admin', '2026-03-20 13:32:54', 'admin', '2026-03-20 17:38:27');

-- ----------------------------
-- Table structure for pet_other_income
-- ----------------------------
DROP TABLE IF EXISTS `pet_other_income`;
CREATE TABLE `pet_other_income`  (
  `income_id` bigint NOT NULL AUTO_INCREMENT COMMENT '其他收入ID',
  `income_no` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '其他收入单号',
  `income_type` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'SERVICE' COMMENT '收入类型',
  `subject_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '收入项目',
  `business_date` date NOT NULL COMMENT '业务日期',
  `pay_method` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'BANK' COMMENT '收款方式',
  `amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '收入金额',
  `status` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'draft' COMMENT '状态',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`income_id`) USING BTREE,
  UNIQUE INDEX `uk_pet_other_income_no`(`income_no` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '其他收入' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pet_other_income
-- ----------------------------

-- ----------------------------
-- Table structure for pet_payment_order
-- ----------------------------
DROP TABLE IF EXISTS `pet_payment_order`;
CREATE TABLE `pet_payment_order`  (
  `payment_id` bigint NOT NULL AUTO_INCREMENT COMMENT '付款单ID',
  `payment_no` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '付款单号',
  `source_type` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '来源类型',
  `source_id` bigint NULL DEFAULT NULL COMMENT '来源单ID',
  `source_no` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '来源单号',
  `supplier_id` bigint NULL DEFAULT NULL COMMENT '供应商ID',
  `supplier_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '供应商名称',
  `purchaser_id` bigint NULL DEFAULT NULL COMMENT '采购员ID',
  `purchaser_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '采购员',
  `payment_date` date NOT NULL COMMENT '付款日期',
  `pay_method` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'BANK' COMMENT '付款方式',
  `amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '付款金额',
  `settled_amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '已核销金额',
  `status` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'draft' COMMENT '状态',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`payment_id`) USING BTREE,
  UNIQUE INDEX `uk_pet_payment_order_no`(`payment_no` ASC) USING BTREE,
  INDEX `idx_pet_payment_supplier`(`supplier_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '付款单' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pet_payment_order
-- ----------------------------

-- ----------------------------
-- Table structure for pet_product
-- ----------------------------
DROP TABLE IF EXISTS `pet_product`;
CREATE TABLE `pet_product`  (
  `product_id` bigint NOT NULL AUTO_INCREMENT COMMENT '商品ID',
  `product_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '商品编码',
  `product_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '商品名称',
  `category_id` bigint NULL DEFAULT NULL COMMENT '商品分类ID',
  `category_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '商品分类名称',
  `spec_model` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '规格型号',
  `unit` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '计量单位',
  `barcode` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '条码',
  `brand` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '品牌',
  `cost_price` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '采购价',
  `wholesale_price` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '批发价',
  `retail_price` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '零售价',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标记（0存在 2删除）',
  PRIMARY KEY (`product_id`) USING BTREE,
  UNIQUE INDEX `uk_pet_product_code`(`product_code` ASC) USING BTREE,
  INDEX `idx_pet_product_name`(`product_name` ASC) USING BTREE,
  INDEX `idx_pet_product_category`(`category_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '商品档案' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pet_product
-- ----------------------------
INSERT INTO `pet_product` VALUES (1, 'PRD_AUTO_001', '测试商品_自动化', NULL, NULL, NULL, '只', NULL, NULL, 0.00, 0.00, 0.00, '0', NULL, 'admin', '2026-03-16 11:24:52', '', '2026-03-16 11:24:52', '0');
INSERT INTO `pet_product` VALUES (2, 'AUTO_PRD001', 'AUTO_皇家猫粮2kg(已修改)', NULL, NULL, NULL, '袋', NULL, NULL, 0.00, 0.00, 0.00, '0', NULL, 'admin', '2026-03-16 11:26:29', 'admin', '2026-03-16 11:26:29', '2');
INSERT INTO `pet_product` VALUES (3, '100', '河马肉', 3, '河马副产品', NULL, NULL, NULL, NULL, 0.00, 0.00, 0.00, '0', NULL, 'admin', '2026-03-20 15:26:01', 'admin', '2026-03-20 15:52:39', '0');

-- ----------------------------
-- Table structure for pet_product_category
-- ----------------------------
DROP TABLE IF EXISTS `pet_product_category`;
CREATE TABLE `pet_product_category`  (
  `category_id` bigint NOT NULL AUTO_INCREMENT COMMENT '分类ID',
  `parent_id` bigint NULL DEFAULT 0 COMMENT '父分类ID',
  `ancestors` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '祖级列表',
  `category_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '分类名称',
  `order_num` int NULL DEFAULT 0 COMMENT '显示顺序',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`category_id`) USING BTREE,
  INDEX `idx_pet_product_category_parent`(`parent_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '商品分类' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pet_product_category
-- ----------------------------
INSERT INTO `pet_product_category` VALUES (1, 0, '0', '测试分类_自动化', 99, '0', NULL, 'admin', '2026-03-16 11:24:52', '', '2026-03-16 11:24:52');
INSERT INTO `pet_product_category` VALUES (2, 0, '0', 'AUTO_猫粮分类', 99, '0', NULL, 'admin', '2026-03-16 11:26:16', '', '2026-03-16 11:26:16');
INSERT INTO `pet_product_category` VALUES (3, 0, '0', '河马副产品', 3, '0', NULL, 'admin', '2026-03-20 15:52:19', '', '2026-03-20 15:52:19');

-- ----------------------------
-- Table structure for pet_purchase_order
-- ----------------------------
DROP TABLE IF EXISTS `pet_purchase_order`;
CREATE TABLE `pet_purchase_order`  (
  `order_id` bigint NOT NULL AUTO_INCREMENT COMMENT '采购订单ID',
  `order_no` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '采购单号',
  `supplier_id` bigint NOT NULL COMMENT '供应商ID',
  `supplier_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '供应商名称',
  `warehouse_id` bigint NULL DEFAULT NULL COMMENT '收货仓库ID',
  `warehouse_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '收货仓库',
  `purchaser_id` bigint NULL DEFAULT NULL COMMENT '采购员ID',
  `purchaser_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '采购员',
  `order_date` date NOT NULL COMMENT '订单日期',
  `status` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'draft' COMMENT '单据状态',
  `approval_status` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'draft' COMMENT '审批状态',
  `receipt_status` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'pending' COMMENT '入库状态',
  `total_qty` decimal(18, 3) NULL DEFAULT 0.000 COMMENT '合计数量',
  `total_amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '合计金额',
  `paid_amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '已付金额',
  `review_by_id` bigint NULL DEFAULT NULL COMMENT '审核人ID',
  `review_by_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '审核人',
  `review_time` datetime NULL DEFAULT NULL COMMENT '审核时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标记（0存在 2删除）',
  PRIMARY KEY (`order_id`) USING BTREE,
  UNIQUE INDEX `uk_pet_purchase_order_no`(`order_no` ASC) USING BTREE,
  INDEX `idx_pet_purchase_order_supplier`(`supplier_id` ASC) USING BTREE,
  INDEX `idx_pet_purchase_order_purchaser`(`purchaser_id` ASC) USING BTREE,
  INDEX `idx_pet_purchase_order_date`(`order_date` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '采购订单' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pet_purchase_order
-- ----------------------------
INSERT INTO `pet_purchase_order` VALUES (1, 'PO202603201311403AC6', 1, '测试供应商_自动化', 1, '测试仓库_自动化', 1, '若依', '2026-03-20', 'approved', 'approved', 'completed', 1.000, 2.00, 0.00, 1, '若依', '2026-03-20 13:13:26', NULL, 'admin', '2026-03-20 13:11:40', 'system', '2026-03-20 15:38:35', '0');
INSERT INTO `pet_purchase_order` VALUES (2, 'PO20260320131627BA35', 1, '测试供应商_自动化', 1, '测试仓库_自动化', 2, '若依', '2026-03-20', 'approved', 'approved', 'completed', 2.000, 6.00, 0.00, 2, '若依', '2026-03-20 13:22:41', NULL, 'ry', '2026-03-20 13:16:27', 'system', '2026-03-20 15:38:35', '0');
INSERT INTO `pet_purchase_order` VALUES (3, 'PO20260320152649990D', 3, '河马生鲜', 3, '调入', 1, '若依', '2026-03-20', 'approved', 'approved', 'completed', 1000.000, 0.00, 0.00, 1, '若依', '2026-03-20 15:26:58', NULL, 'admin', '2026-03-20 15:26:51', 'admin', '2026-03-20 15:28:06', '0');

-- ----------------------------
-- Table structure for pet_purchase_order_item
-- ----------------------------
DROP TABLE IF EXISTS `pet_purchase_order_item`;
CREATE TABLE `pet_purchase_order_item`  (
  `item_id` bigint NOT NULL AUTO_INCREMENT COMMENT '明细ID',
  `order_id` bigint NOT NULL COMMENT '采购订单ID',
  `line_no` int NULL DEFAULT 1 COMMENT '行号',
  `product_id` bigint NOT NULL COMMENT '商品ID',
  `product_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '商品编码',
  `product_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '商品名称',
  `spec_model` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '规格型号',
  `unit` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '计量单位',
  `qty` decimal(18, 3) NOT NULL COMMENT '采购数量',
  `unit_price` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '采购单价',
  `tax_rate` decimal(8, 2) NULL DEFAULT 0.00 COMMENT '税率',
  `tax_amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '税额',
  `line_amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '行金额',
  `received_qty` decimal(18, 3) NULL DEFAULT 0.000 COMMENT '已入库数量',
  `returned_qty` decimal(18, 3) NULL DEFAULT 0.000 COMMENT '已退货数量',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`item_id`) USING BTREE,
  INDEX `idx_pet_purchase_order_item_order`(`order_id` ASC) USING BTREE,
  INDEX `idx_pet_purchase_order_item_product`(`product_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '采购订单明细' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pet_purchase_order_item
-- ----------------------------
INSERT INTO `pet_purchase_order_item` VALUES (1, 1, 1, 1, 'PRD_AUTO_001', '测试商品_自动化', NULL, '只', 1.000, 1.00, 0.00, 1.00, 2.00, 1.000, 0.000, NULL);
INSERT INTO `pet_purchase_order_item` VALUES (2, 2, 1, 1, 'PRD_AUTO_001', '测试商品_自动化', NULL, '只', 2.000, 2.00, 0.00, 2.00, 6.00, 2.000, 0.000, NULL);
INSERT INTO `pet_purchase_order_item` VALUES (3, 3, 1, 3, '100', '河马肉', NULL, NULL, 1000.000, 0.00, 0.00, 0.00, 0.00, 1000.000, 0.000, NULL);

-- ----------------------------
-- Table structure for pet_purchase_receipt
-- ----------------------------
DROP TABLE IF EXISTS `pet_purchase_receipt`;
CREATE TABLE `pet_purchase_receipt`  (
  `receipt_id` bigint NOT NULL AUTO_INCREMENT COMMENT '采购入库单ID',
  `receipt_no` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '入库单号',
  `purchase_order_id` bigint NULL DEFAULT NULL COMMENT '采购订单ID',
  `purchase_order_no` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '采购单号',
  `supplier_id` bigint NOT NULL COMMENT '供应商ID',
  `supplier_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '供应商名称',
  `warehouse_id` bigint NOT NULL COMMENT '入库仓库ID',
  `warehouse_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '入库仓库',
  `receipt_date` date NOT NULL COMMENT '入库日期',
  `status` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'draft' COMMENT '单据状态',
  `total_qty` decimal(18, 3) NULL DEFAULT 0.000 COMMENT '合计数量',
  `total_amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '合计金额',
  `ap_amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '应付金额',
  `operator_id` bigint NULL DEFAULT NULL COMMENT '操作人ID',
  `operator_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '操作人',
  `finish_time` datetime NULL DEFAULT NULL COMMENT '完成时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标记（0存在 2删除）',
  PRIMARY KEY (`receipt_id`) USING BTREE,
  UNIQUE INDEX `uk_pet_purchase_receipt_no`(`receipt_no` ASC) USING BTREE,
  INDEX `idx_pet_purchase_receipt_order`(`purchase_order_id` ASC) USING BTREE,
  INDEX `idx_pet_purchase_receipt_supplier`(`supplier_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '采购入库单' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pet_purchase_receipt
-- ----------------------------
INSERT INTO `pet_purchase_receipt` VALUES (1, 'PR20260320131340E222', 1, 'PO202603201311403AC6', 1, '测试供应商_自动化', 1, '测试仓库_自动化', '2026-03-20', 'completed', 1.000, 1.00, 1.00, 1, '若依', '2026-03-20 13:13:45', NULL, 'admin', '2026-03-20 13:13:40', 'admin', '2026-03-20 13:13:45', '0');
INSERT INTO `pet_purchase_receipt` VALUES (2, 'PR2026032013224556CA', 2, 'PO20260320131627BA35', 1, '测试供应商_自动化', 1, '测试仓库_自动化', '2026-03-20', 'completed', 2.000, 4.00, 4.00, 2, '若依', '2026-03-20 13:22:49', NULL, 'ry', '2026-03-20 13:22:45', 'ry', '2026-03-20 13:22:49', '0');
INSERT INTO `pet_purchase_receipt` VALUES (3, 'PR202603201527107795', 3, 'PO20260320152649990D', 3, '河马生鲜', 3, '调入', '2026-03-20', 'completed', 1000.000, 0.00, 0.00, 1, '若依', '2026-03-20 15:28:04', NULL, 'admin', '2026-03-20 15:27:12', 'admin', '2026-03-20 15:28:06', '0');

-- ----------------------------
-- Table structure for pet_purchase_receipt_item
-- ----------------------------
DROP TABLE IF EXISTS `pet_purchase_receipt_item`;
CREATE TABLE `pet_purchase_receipt_item`  (
  `item_id` bigint NOT NULL AUTO_INCREMENT COMMENT '明细ID',
  `receipt_id` bigint NOT NULL COMMENT '采购入库单ID',
  `line_no` int NULL DEFAULT 1 COMMENT '行号',
  `purchase_order_item_id` bigint NULL DEFAULT NULL COMMENT '采购订单明细ID',
  `product_id` bigint NOT NULL COMMENT '商品ID',
  `product_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '商品编码',
  `product_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '商品名称',
  `spec_model` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '规格型号',
  `unit` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '计量单位',
  `qty` decimal(18, 3) NOT NULL COMMENT '入库数量',
  `unit_price` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '单价',
  `line_amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '行金额',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`item_id`) USING BTREE,
  INDEX `idx_pet_purchase_receipt_item_receipt`(`receipt_id` ASC) USING BTREE,
  INDEX `idx_pet_purchase_receipt_item_product`(`product_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '采购入库明细' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pet_purchase_receipt_item
-- ----------------------------
INSERT INTO `pet_purchase_receipt_item` VALUES (2, 1, 1, 1, 1, 'PRD_AUTO_001', '测试商品_自动化', NULL, '只', 1.000, 1.00, 1.00, NULL);
INSERT INTO `pet_purchase_receipt_item` VALUES (4, 2, 1, 2, 1, 'PRD_AUTO_001', '测试商品_自动化', NULL, '只', 2.000, 2.00, 4.00, NULL);
INSERT INTO `pet_purchase_receipt_item` VALUES (6, 3, 1, 3, 3, '100', '河马肉', NULL, NULL, 1000.000, 0.00, 0.00, NULL);

-- ----------------------------
-- Table structure for pet_purchase_return
-- ----------------------------
DROP TABLE IF EXISTS `pet_purchase_return`;
CREATE TABLE `pet_purchase_return`  (
  `return_id` bigint NOT NULL AUTO_INCREMENT COMMENT '采购退货单ID',
  `return_no` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '退货单号',
  `purchase_order_id` bigint NULL DEFAULT NULL COMMENT '采购订单ID',
  `purchase_order_no` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '采购单号',
  `supplier_id` bigint NOT NULL COMMENT '供应商ID',
  `supplier_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '供应商名称',
  `warehouse_id` bigint NOT NULL COMMENT '退货仓库ID',
  `warehouse_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '退货仓库',
  `return_date` date NOT NULL COMMENT '退货日期',
  `status` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'draft' COMMENT '单据状态',
  `approval_status` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'draft' COMMENT '审批状态',
  `total_qty` decimal(18, 3) NULL DEFAULT 0.000 COMMENT '合计数量',
  `total_amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '合计金额',
  `offset_ap_amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '冲减应付金额',
  `review_by_id` bigint NULL DEFAULT NULL COMMENT '审核人ID',
  `review_by_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '审核人',
  `review_time` datetime NULL DEFAULT NULL COMMENT '审核时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标记（0存在 2删除）',
  PRIMARY KEY (`return_id`) USING BTREE,
  UNIQUE INDEX `uk_pet_purchase_return_no`(`return_no` ASC) USING BTREE,
  INDEX `idx_pet_purchase_return_order`(`purchase_order_id` ASC) USING BTREE,
  INDEX `idx_pet_purchase_return_supplier`(`supplier_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '采购退货单' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pet_purchase_return
-- ----------------------------

-- ----------------------------
-- Table structure for pet_purchase_return_item
-- ----------------------------
DROP TABLE IF EXISTS `pet_purchase_return_item`;
CREATE TABLE `pet_purchase_return_item`  (
  `item_id` bigint NOT NULL AUTO_INCREMENT COMMENT '明细ID',
  `return_id` bigint NOT NULL COMMENT '采购退货单ID',
  `line_no` int NULL DEFAULT 1 COMMENT '行号',
  `product_id` bigint NOT NULL COMMENT '商品ID',
  `product_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '商品编码',
  `product_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '商品名称',
  `spec_model` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '规格型号',
  `unit` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '计量单位',
  `qty` decimal(18, 3) NOT NULL COMMENT '退货数量',
  `unit_price` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '退货单价',
  `line_amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '行金额',
  `reason` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '退货原因',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`item_id`) USING BTREE,
  INDEX `idx_pet_purchase_return_item_return`(`return_id` ASC) USING BTREE,
  INDEX `idx_pet_purchase_return_item_product`(`product_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '采购退货明细' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pet_purchase_return_item
-- ----------------------------

-- ----------------------------
-- Table structure for pet_receipt_order
-- ----------------------------
DROP TABLE IF EXISTS `pet_receipt_order`;
CREATE TABLE `pet_receipt_order`  (
  `receipt_id` bigint NOT NULL AUTO_INCREMENT COMMENT '收款单ID',
  `receipt_no` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '收款单号',
  `source_type` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '来源类型',
  `source_id` bigint NULL DEFAULT NULL COMMENT '来源单ID',
  `source_no` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '来源单号',
  `customer_id` bigint NULL DEFAULT NULL COMMENT '客户ID',
  `customer_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '客户名称',
  `salesperson_id` bigint NULL DEFAULT NULL COMMENT '业务员ID',
  `salesperson_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '业务员',
  `receipt_date` date NOT NULL COMMENT '收款日期',
  `pay_method` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'BANK' COMMENT '收款方式',
  `amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '收款金额',
  `settled_amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '已核销金额',
  `status` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'draft' COMMENT '状态',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`receipt_id`) USING BTREE,
  UNIQUE INDEX `uk_pet_receipt_order_no`(`receipt_no` ASC) USING BTREE,
  INDEX `idx_pet_receipt_customer`(`customer_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '收款单' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pet_receipt_order
-- ----------------------------
INSERT INTO `pet_receipt_order` VALUES (1, 'RC202603202040110065', 'SALE_ORDER', 2, 'SO20260320203832C7D0', 4, '河马', 1, '若依', '2026-03-20', 'bank', 0.01, 0.00, 'draft', NULL, 'admin', '2026-03-20 20:40:19', '', '2026-03-20 20:40:19');

-- ----------------------------
-- Table structure for pet_sale_exchange
-- ----------------------------
DROP TABLE IF EXISTS `pet_sale_exchange`;
CREATE TABLE `pet_sale_exchange`  (
  `exchange_id` bigint NOT NULL AUTO_INCREMENT COMMENT '换货单ID',
  `exchange_no` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '换货单号',
  `sale_order_id` bigint NULL DEFAULT NULL COMMENT '原销售订单ID',
  `sale_order_no` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '原销售单号',
  `customer_id` bigint NOT NULL COMMENT '客户ID',
  `customer_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '客户名称',
  `warehouse_id` bigint NULL DEFAULT NULL COMMENT '处理仓库ID',
  `warehouse_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '处理仓库',
  `exchange_mode` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'return_then_exchange' COMMENT '换货模式',
  `exchange_date` date NOT NULL COMMENT '换货日期',
  `status` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'draft' COMMENT '单据状态',
  `approval_status` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'draft' COMMENT '审批状态',
  `return_amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '退回金额',
  `exchange_amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '换出金额',
  `difference_amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '差价金额',
  `review_by_id` bigint NULL DEFAULT NULL COMMENT '审核人ID',
  `review_by_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '审核人',
  `review_time` datetime NULL DEFAULT NULL COMMENT '审核时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标记（0存在 2删除）',
  PRIMARY KEY (`exchange_id`) USING BTREE,
  UNIQUE INDEX `uk_pet_sale_exchange_no`(`exchange_no` ASC) USING BTREE,
  INDEX `idx_pet_sale_exchange_order`(`sale_order_id` ASC) USING BTREE,
  INDEX `idx_pet_sale_exchange_customer`(`customer_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '销售换货单' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pet_sale_exchange
-- ----------------------------

-- ----------------------------
-- Table structure for pet_sale_exchange_item
-- ----------------------------
DROP TABLE IF EXISTS `pet_sale_exchange_item`;
CREATE TABLE `pet_sale_exchange_item`  (
  `item_id` bigint NOT NULL AUTO_INCREMENT COMMENT '明细ID',
  `exchange_id` bigint NOT NULL COMMENT '换货单ID',
  `line_type` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'IN退回 OUT换出',
  `line_no` int NULL DEFAULT 1 COMMENT '行号',
  `product_id` bigint NOT NULL COMMENT '商品ID',
  `product_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '商品编码',
  `product_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '商品名称',
  `spec_model` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '规格型号',
  `unit` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '计量单位',
  `qty` decimal(18, 3) NOT NULL COMMENT '数量',
  `unit_price` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '单价',
  `line_amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '行金额',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`item_id`) USING BTREE,
  INDEX `idx_pet_sale_exchange_item_exchange`(`exchange_id` ASC) USING BTREE,
  INDEX `idx_pet_sale_exchange_item_product`(`product_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '销售换货明细' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pet_sale_exchange_item
-- ----------------------------

-- ----------------------------
-- Table structure for pet_sale_order
-- ----------------------------
DROP TABLE IF EXISTS `pet_sale_order`;
CREATE TABLE `pet_sale_order`  (
  `order_id` bigint NOT NULL AUTO_INCREMENT COMMENT '销售订单ID',
  `order_no` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '销售单号',
  `customer_id` bigint NOT NULL COMMENT '客户ID',
  `customer_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '客户名称',
  `warehouse_id` bigint NULL DEFAULT NULL COMMENT '发货仓库ID',
  `warehouse_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '发货仓库',
  `salesperson_id` bigint NULL DEFAULT NULL COMMENT '业务员ID',
  `salesperson_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '业务员',
  `order_date` date NOT NULL COMMENT '订单日期',
  `status` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'draft' COMMENT '单据状态',
  `approval_status` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'draft' COMMENT '审批状态',
  `outbound_status` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'pending' COMMENT '出库状态',
  `total_qty` decimal(18, 3) NULL DEFAULT 0.000 COMMENT '合计数量',
  `total_amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '合计金额',
  `discount_amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '优惠金额',
  `receivable_amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '应收金额',
  `paid_amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '已收金额',
  `review_by_id` bigint NULL DEFAULT NULL COMMENT '审核人ID',
  `review_by_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '审核人',
  `review_time` datetime NULL DEFAULT NULL COMMENT '审核时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标记（0存在 2删除）',
  PRIMARY KEY (`order_id`) USING BTREE,
  UNIQUE INDEX `uk_pet_sale_order_no`(`order_no` ASC) USING BTREE,
  INDEX `idx_pet_sale_order_customer`(`customer_id` ASC) USING BTREE,
  INDEX `idx_pet_sale_order_salesperson`(`salesperson_id` ASC) USING BTREE,
  INDEX `idx_pet_sale_order_date`(`order_date` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '销售订单' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pet_sale_order
-- ----------------------------
INSERT INTO `pet_sale_order` VALUES (1, 'SO202603201335448198', 3, '测试客户2', 1, '测试仓库_自动化', 1, '若依', '2026-03-20', 'rejected', 'rejected', 'pending', 1.000, 2.00, 0.00, 2.00, 0.00, 1, '若依', '2026-03-20 13:37:40', '备注', 'admin', '2026-03-20 13:35:44', 'admin', '2026-03-20 13:37:40', '0');
INSERT INTO `pet_sale_order` VALUES (2, 'SO20260320203832C7D0', 4, '河马', 6, '河马', 1, '若依', '2026-03-20', 'approved', 'approved', 'pending', 10000.000, 50000.00, 0.00, 50000.00, 0.00, 1, '若依', '2026-03-20 20:38:54', NULL, 'admin', '2026-03-20 20:38:32', 'admin', '2026-03-20 20:39:00', '0');

-- ----------------------------
-- Table structure for pet_sale_order_item
-- ----------------------------
DROP TABLE IF EXISTS `pet_sale_order_item`;
CREATE TABLE `pet_sale_order_item`  (
  `item_id` bigint NOT NULL AUTO_INCREMENT COMMENT '明细ID',
  `order_id` bigint NOT NULL COMMENT '销售订单ID',
  `line_no` int NULL DEFAULT 1 COMMENT '行号',
  `product_id` bigint NOT NULL COMMENT '商品ID',
  `product_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '商品编码',
  `product_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '商品名称',
  `spec_model` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '规格型号',
  `unit` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '计量单位',
  `qty` decimal(18, 3) NOT NULL COMMENT '销售数量',
  `unit_price` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '销售单价',
  `discount_amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '优惠金额',
  `tax_rate` decimal(8, 2) NULL DEFAULT 0.00 COMMENT '税率',
  `tax_amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '税额',
  `line_amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '行金额',
  `shipped_qty` decimal(18, 3) NULL DEFAULT 0.000 COMMENT '已出库数量',
  `returned_qty` decimal(18, 3) NULL DEFAULT 0.000 COMMENT '已退货数量',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`item_id`) USING BTREE,
  INDEX `idx_pet_sale_order_item_order`(`order_id` ASC) USING BTREE,
  INDEX `idx_pet_sale_order_item_product`(`product_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '销售订单明细' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pet_sale_order_item
-- ----------------------------
INSERT INTO `pet_sale_order_item` VALUES (1, 1, 1, 1, 'PRD_AUTO_001', '测试商品_自动化', NULL, '只', 1.000, 1.00, 0.00, 0.00, 1.00, 2.00, 0.000, 0.000, NULL);
INSERT INTO `pet_sale_order_item` VALUES (2, 2, 1, 3, '100', '河马肉', NULL, NULL, 10000.000, 5.00, 0.00, 0.00, 0.00, 50000.00, 0.000, 0.000, NULL);

-- ----------------------------
-- Table structure for pet_sale_outbound
-- ----------------------------
DROP TABLE IF EXISTS `pet_sale_outbound`;
CREATE TABLE `pet_sale_outbound`  (
  `outbound_id` bigint NOT NULL AUTO_INCREMENT COMMENT '销售出库单ID',
  `outbound_no` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '出库单号',
  `sale_order_id` bigint NULL DEFAULT NULL COMMENT '销售订单ID',
  `sale_order_no` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '销售单号',
  `customer_id` bigint NOT NULL COMMENT '客户ID',
  `customer_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '客户名称',
  `warehouse_id` bigint NOT NULL COMMENT '出库仓库ID',
  `warehouse_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '出库仓库',
  `outbound_date` date NOT NULL COMMENT '出库日期',
  `status` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'draft' COMMENT '单据状态',
  `total_qty` decimal(18, 3) NULL DEFAULT 0.000 COMMENT '合计数量',
  `total_amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '合计金额',
  `operator_id` bigint NULL DEFAULT NULL COMMENT '操作人ID',
  `operator_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '操作人',
  `finish_time` datetime NULL DEFAULT NULL COMMENT '完成时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标记（0存在 2删除）',
  PRIMARY KEY (`outbound_id`) USING BTREE,
  UNIQUE INDEX `uk_pet_sale_outbound_no`(`outbound_no` ASC) USING BTREE,
  INDEX `idx_pet_sale_outbound_order`(`sale_order_id` ASC) USING BTREE,
  INDEX `idx_pet_sale_outbound_customer`(`customer_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '销售出库单' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pet_sale_outbound
-- ----------------------------
INSERT INTO `pet_sale_outbound` VALUES (1, 'SOB202603202041182F14', 2, 'SO20260320203832C7D0', 4, '河马', 6, '河马', '2026-03-20', 'draft', 1.000, 5.00, 1, '若依', NULL, NULL, 'admin', '2026-03-20 20:41:18', '', '2026-03-20 20:41:18', '0');
INSERT INTO `pet_sale_outbound` VALUES (2, 'SOB202603202102187637', 2, 'SO20260320203832C7D0', 4, '河马', 6, '河马', '2026-03-20', 'draft', 1.000, 5.00, 1, '若依', NULL, NULL, 'admin', '2026-03-20 21:02:16', '', '2026-03-20 21:02:16', '0');

-- ----------------------------
-- Table structure for pet_sale_outbound_item
-- ----------------------------
DROP TABLE IF EXISTS `pet_sale_outbound_item`;
CREATE TABLE `pet_sale_outbound_item`  (
  `item_id` bigint NOT NULL AUTO_INCREMENT COMMENT '明细ID',
  `outbound_id` bigint NOT NULL COMMENT '销售出库单ID',
  `line_no` int NULL DEFAULT 1 COMMENT '行号',
  `sale_order_item_id` bigint NULL DEFAULT NULL COMMENT '销售订单明细ID',
  `product_id` bigint NOT NULL COMMENT '商品ID',
  `product_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '商品编码',
  `product_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '商品名称',
  `spec_model` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '规格型号',
  `unit` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '计量单位',
  `qty` decimal(18, 3) NOT NULL COMMENT '出库数量',
  `unit_price` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '销售单价',
  `line_amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '行金额',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`item_id`) USING BTREE,
  INDEX `idx_pet_sale_outbound_item_outbound`(`outbound_id` ASC) USING BTREE,
  INDEX `idx_pet_sale_outbound_item_product`(`product_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '销售出库明细' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pet_sale_outbound_item
-- ----------------------------
INSERT INTO `pet_sale_outbound_item` VALUES (1, 1, 1, 2, 3, '100', '河马肉', NULL, NULL, 1.000, 5.00, 5.00, NULL);
INSERT INTO `pet_sale_outbound_item` VALUES (2, 2, 1, 2, 3, '100', '河马肉', NULL, NULL, 1.000, 5.00, 5.00, NULL);

-- ----------------------------
-- Table structure for pet_sale_return
-- ----------------------------
DROP TABLE IF EXISTS `pet_sale_return`;
CREATE TABLE `pet_sale_return`  (
  `return_id` bigint NOT NULL AUTO_INCREMENT COMMENT '销售退货ID',
  `return_no` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '退货单号',
  `sale_order_id` bigint NULL DEFAULT NULL COMMENT '原销售订单ID',
  `sale_order_no` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '原销售单号',
  `customer_id` bigint NOT NULL COMMENT '客户ID',
  `customer_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '客户名称',
  `warehouse_id` bigint NULL DEFAULT NULL COMMENT '退回仓库ID',
  `warehouse_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '退回仓库',
  `return_date` date NOT NULL COMMENT '退货日期',
  `status` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'draft' COMMENT '单据状态',
  `approval_status` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'draft' COMMENT '审批状态',
  `total_qty` decimal(18, 3) NULL DEFAULT 0.000 COMMENT '合计数量',
  `total_amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '合计金额',
  `offset_receivable_amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '冲减应收金额',
  `review_by_id` bigint NULL DEFAULT NULL COMMENT '审核人ID',
  `review_by_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '审核人',
  `review_time` datetime NULL DEFAULT NULL COMMENT '审核时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标记（0存在 2删除）',
  PRIMARY KEY (`return_id`) USING BTREE,
  UNIQUE INDEX `uk_pet_sale_return_no`(`return_no` ASC) USING BTREE,
  INDEX `idx_pet_sale_return_order`(`sale_order_id` ASC) USING BTREE,
  INDEX `idx_pet_sale_return_customer`(`customer_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '销售退货单' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pet_sale_return
-- ----------------------------

-- ----------------------------
-- Table structure for pet_sale_return_item
-- ----------------------------
DROP TABLE IF EXISTS `pet_sale_return_item`;
CREATE TABLE `pet_sale_return_item`  (
  `item_id` bigint NOT NULL AUTO_INCREMENT COMMENT '明细ID',
  `return_id` bigint NOT NULL COMMENT '销售退货ID',
  `line_no` int NULL DEFAULT 1 COMMENT '行号',
  `sale_order_item_id` bigint NULL DEFAULT NULL COMMENT '原销售订单明细ID',
  `product_id` bigint NOT NULL COMMENT '商品ID',
  `product_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '商品编码',
  `product_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '商品名称',
  `spec_model` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '规格型号',
  `unit` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '计量单位',
  `qty` decimal(18, 3) NOT NULL COMMENT '退货数量',
  `unit_price` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '退货单价',
  `line_amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '行金额',
  `reason` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '退货原因',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`item_id`) USING BTREE,
  INDEX `idx_pet_sale_return_item_return`(`return_id` ASC) USING BTREE,
  INDEX `idx_pet_sale_return_item_product`(`product_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '销售退货明细' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pet_sale_return_item
-- ----------------------------

-- ----------------------------
-- Table structure for pet_stock
-- ----------------------------
DROP TABLE IF EXISTS `pet_stock`;
CREATE TABLE `pet_stock`  (
  `stock_id` bigint NOT NULL AUTO_INCREMENT COMMENT '库存ID',
  `warehouse_id` bigint NOT NULL COMMENT '仓库ID',
  `product_id` bigint NOT NULL COMMENT '商品ID',
  `current_qty` decimal(18, 3) NULL DEFAULT 0.000 COMMENT '当前库存',
  `locked_qty` decimal(18, 3) NULL DEFAULT 0.000 COMMENT '锁定库存',
  `available_qty` decimal(18, 3) NULL DEFAULT 0.000 COMMENT '可用库存',
  `safe_qty_min` decimal(18, 3) NULL DEFAULT 0.000 COMMENT '库存下限',
  `safe_qty_max` decimal(18, 3) NULL DEFAULT 0.000 COMMENT '库存上限',
  `avg_cost` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '移动平均成本',
  `last_txn_time` datetime NULL DEFAULT NULL COMMENT '最后异动时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`stock_id`) USING BTREE,
  UNIQUE INDEX `uk_pet_stock_wh_product`(`warehouse_id` ASC, `product_id` ASC) USING BTREE,
  INDEX `idx_pet_stock_product`(`product_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '仓库实时库存' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pet_stock
-- ----------------------------
INSERT INTO `pet_stock` VALUES (1, 1, 1, 0.000, 0.000, 0.000, 0.000, 0.000, 1.67, '2026-03-20 15:28:23', NULL, 'admin', '2026-03-20 13:13:45', 'admin', '2026-03-20 15:28:25');
INSERT INTO `pet_stock` VALUES (2, 3, 3, 800.000, 0.000, 800.000, 0.000, 0.000, 0.00, '2026-03-20 17:44:04', NULL, 'admin', '2026-03-20 15:28:05', 'admin', '2026-03-20 17:44:04');
INSERT INTO `pet_stock` VALUES (3, 4, 1, 3.000, 0.000, 3.000, 0.000, 0.000, 1.67, '2026-03-20 15:28:30', NULL, 'admin', '2026-03-20 15:28:31', 'admin', '2026-03-20 15:28:31');
INSERT INTO `pet_stock` VALUES (4, 5, 3, 100.000, 0.000, 100.000, 0.000, 0.000, 0.00, '2026-03-20 16:50:33', NULL, 'admin', '2026-03-20 16:50:35', 'admin', '2026-03-20 16:50:35');

-- ----------------------------
-- Table structure for pet_stock_txn
-- ----------------------------
DROP TABLE IF EXISTS `pet_stock_txn`;
CREATE TABLE `pet_stock_txn`  (
  `txn_id` bigint NOT NULL AUTO_INCREMENT COMMENT '流水ID',
  `biz_type` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '业务类型',
  `biz_id` bigint NULL DEFAULT NULL COMMENT '业务单ID',
  `biz_no` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '业务单号',
  `warehouse_id` bigint NOT NULL COMMENT '仓库ID',
  `product_id` bigint NOT NULL COMMENT '商品ID',
  `direction` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'IN或OUT',
  `change_qty` decimal(18, 3) NOT NULL COMMENT '变动数量',
  `qty_before` decimal(18, 3) NULL DEFAULT 0.000 COMMENT '变动前数量',
  `qty_after` decimal(18, 3) NULL DEFAULT 0.000 COMMENT '变动后数量',
  `unit_cost` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '单位成本',
  `amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '总金额',
  `business_time` datetime NOT NULL COMMENT '业务时间',
  `operator_id` bigint NULL DEFAULT NULL COMMENT '操作人ID',
  `operator_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '操作人',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`txn_id`) USING BTREE,
  INDEX `idx_pet_stock_txn_biz`(`biz_type` ASC, `biz_id` ASC) USING BTREE,
  INDEX `idx_pet_stock_txn_wh_product`(`warehouse_id` ASC, `product_id` ASC) USING BTREE,
  INDEX `idx_pet_stock_txn_time`(`business_time` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '库存流水' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pet_stock_txn
-- ----------------------------
INSERT INTO `pet_stock_txn` VALUES (1, 'PURCHASE_RECEIPT', 1, 'PR20260320131340E222', 1, 1, 'IN', 1.000, 0.000, 1.000, 1.00, 1.00, '2026-03-20 13:13:45', 1, '若依', '来源采购单:PO202603201311403AC6', 'admin', '2026-03-20 13:13:45');
INSERT INTO `pet_stock_txn` VALUES (2, 'PURCHASE_RECEIPT', 2, 'PR2026032013224556CA', 1, 1, 'IN', 2.000, 1.000, 3.000, 2.00, 4.00, '2026-03-20 13:22:49', 2, '若依', '来源采购单:PO20260320131627BA35', 'ry', '2026-03-20 13:22:49');
INSERT INTO `pet_stock_txn` VALUES (3, 'PURCHASE_RECEIPT', 3, 'PR202603201527107795', 3, 3, 'IN', 1000.000, 0.000, 1000.000, 0.00, 0.00, '2026-03-20 15:28:04', 1, '若依', '来源采购单:PO20260320152649990D', 'admin', '2026-03-20 15:28:05');
INSERT INTO `pet_stock_txn` VALUES (4, 'TRANSFER_OUT', 1, 'TO202603201527477CF4', 1, 1, 'OUT', 3.000, 3.000, 0.000, 1.67, 5.01, '2026-03-20 15:28:23', 1, '若依', '调入仓:调出', 'admin', '2026-03-20 15:28:25');
INSERT INTO `pet_stock_txn` VALUES (5, 'TRANSFER_IN', 1, 'TO202603201527477CF4', 4, 1, 'IN', 3.000, 0.000, 3.000, 1.67, 5.01, '2026-03-20 15:28:30', 1, '若依', '调出仓:测试仓库_自动化', 'admin', '2026-03-20 15:28:31');
INSERT INTO `pet_stock_txn` VALUES (6, 'TRANSFER_OUT', 2, 'TO20260320164928F382', 3, 3, 'OUT', 100.000, 1000.000, 900.000, 0.00, 0.00, '2026-03-20 16:50:12', 1, '若依', '调入仓:测试', 'admin', '2026-03-20 16:50:15');
INSERT INTO `pet_stock_txn` VALUES (7, 'TRANSFER_IN', 2, 'TO20260320164928F382', 5, 3, 'IN', 100.000, 0.000, 100.000, 0.00, 0.00, '2026-03-20 16:50:33', 1, '若依', '调出仓:调入', 'admin', '2026-03-20 16:50:36');
INSERT INTO `pet_stock_txn` VALUES (8, 'TRANSFER_OUT', 5, 'TO20260320174353BF0C', 3, 3, 'OUT', 100.000, 900.000, 800.000, 0.00, 0.00, '2026-03-20 17:44:04', 1, '若依', '调入仓:河马', 'admin', '2026-03-20 17:44:04');

-- ----------------------------
-- Table structure for pet_supplier
-- ----------------------------
DROP TABLE IF EXISTS `pet_supplier`;
CREATE TABLE `pet_supplier`  (
  `supplier_id` bigint NOT NULL AUTO_INCREMENT COMMENT '供应商ID',
  `supplier_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '供应商编码',
  `supplier_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '供应商名称',
  `supplier_type` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'NORMAL' COMMENT '供应商类型',
  `contact_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '联系人',
  `contact_phone` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '联系电话',
  `province` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '省',
  `city` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '市',
  `district` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '区',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '详细地址',
  `credit_limit` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '授信额度',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标记（0存在 2删除）',
  PRIMARY KEY (`supplier_id`) USING BTREE,
  UNIQUE INDEX `uk_pet_supplier_code`(`supplier_code` ASC) USING BTREE,
  INDEX `idx_pet_supplier_name`(`supplier_name` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '供应商档案' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pet_supplier
-- ----------------------------
INSERT INTO `pet_supplier` VALUES (1, 'SUP_AUTO_001', '测试供应商_自动化', 'NORMAL', '张三', '13800138000', NULL, NULL, NULL, NULL, 0.00, '0', NULL, 'admin', '2026-03-16 11:24:52', '', '2026-03-16 11:24:52', '0');
INSERT INTO `pet_supplier` VALUES (2, 'AUTO_SUP001', 'AUTO_宠物食品(已修改)', 'NORMAL', '李四', '13900000002', NULL, NULL, NULL, NULL, 0.00, '0', NULL, 'admin', '2026-03-16 11:26:29', 'admin', '2026-03-16 11:26:29', '2');
INSERT INTO `pet_supplier` VALUES (3, '100', '河马生鲜', 'NORMAL', NULL, NULL, NULL, NULL, NULL, NULL, 0.00, '0', NULL, 'admin', '2026-03-20 15:26:25', '', '2026-03-20 15:26:25', '0');

-- ----------------------------
-- Table structure for pet_transfer_item
-- ----------------------------
DROP TABLE IF EXISTS `pet_transfer_item`;
CREATE TABLE `pet_transfer_item`  (
  `item_id` bigint NOT NULL AUTO_INCREMENT COMMENT '明细ID',
  `transfer_id` bigint NOT NULL COMMENT '调拨单ID',
  `line_no` int NULL DEFAULT 1 COMMENT '行号',
  `product_id` bigint NOT NULL COMMENT '商品ID',
  `product_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '商品编码',
  `product_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '商品名称',
  `spec_model` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '规格型号',
  `unit` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '计量单位',
  `qty` decimal(18, 3) NOT NULL COMMENT '调拨数量',
  `unit_price` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '单价',
  `line_amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '行金额',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`item_id`) USING BTREE,
  INDEX `idx_pet_transfer_item_transfer`(`transfer_id` ASC) USING BTREE,
  INDEX `idx_pet_transfer_item_product`(`product_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 13 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '调拨单明细' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pet_transfer_item
-- ----------------------------
INSERT INTO `pet_transfer_item` VALUES (3, 1, 1, 1, 'PRD_AUTO_001', '测试商品_自动化', NULL, '只', 3.000, 1.67, 5.01, NULL);
INSERT INTO `pet_transfer_item` VALUES (8, 2, 1, 3, '100', '河马肉', NULL, NULL, 100.000, 0.00, 0.00, NULL);
INSERT INTO `pet_transfer_item` VALUES (9, 3, 1, 3, '100', '河马肉', NULL, NULL, 100.000, 0.00, 0.00, NULL);
INSERT INTO `pet_transfer_item` VALUES (12, 5, 1, 3, '100', '河马肉', NULL, NULL, 100.000, 0.00, 0.00, NULL);

-- ----------------------------
-- Table structure for pet_transfer_order
-- ----------------------------
DROP TABLE IF EXISTS `pet_transfer_order`;
CREATE TABLE `pet_transfer_order`  (
  `transfer_id` bigint NOT NULL AUTO_INCREMENT COMMENT '调拨单ID',
  `transfer_no` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '调拨单号',
  `out_warehouse_id` bigint NOT NULL COMMENT '调出仓ID',
  `out_warehouse_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '调出仓',
  `in_warehouse_id` bigint NOT NULL COMMENT '调入仓ID',
  `in_warehouse_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '调入仓',
  `transfer_date` date NOT NULL COMMENT '调拨日期',
  `status` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'draft' COMMENT '单据状态',
  `approval_status` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'draft' COMMENT '审批状态',
  `total_qty` decimal(18, 3) NULL DEFAULT 0.000 COMMENT '合计数量',
  `total_amount` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '合计金额',
  `outbound_time` datetime NULL DEFAULT NULL COMMENT '调出时间',
  `inbound_time` datetime NULL DEFAULT NULL COMMENT '调入时间',
  `review_by_id` bigint NULL DEFAULT NULL COMMENT '审核人ID',
  `review_by_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '审核人',
  `review_time` datetime NULL DEFAULT NULL COMMENT '审核时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标记（0存在 2删除）',
  PRIMARY KEY (`transfer_id`) USING BTREE,
  UNIQUE INDEX `uk_pet_transfer_order_no`(`transfer_no` ASC) USING BTREE,
  INDEX `idx_pet_transfer_out_wh`(`out_warehouse_id` ASC) USING BTREE,
  INDEX `idx_pet_transfer_in_wh`(`in_warehouse_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '调拨单' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pet_transfer_order
-- ----------------------------
INSERT INTO `pet_transfer_order` VALUES (1, 'TO202603201527477CF4', 1, '测试仓库_自动化', 4, '调出', '2026-03-20', 'completed', 'approved', 3.000, 5.01, '2026-03-20 15:28:23', '2026-03-20 15:28:30', 1, '若依', '2026-03-20 15:28:20', NULL, 'admin', '2026-03-20 15:27:49', 'admin', '2026-03-20 15:28:32', '0');
INSERT INTO `pet_transfer_order` VALUES (2, 'TO20260320164928F382', 3, '调入', 5, '测试', '2026-03-20', 'completed', 'approved', 100.000, 0.00, '2026-03-20 16:50:12', '2026-03-20 16:50:33', 1, '若依', '2026-03-20 16:49:58', NULL, 'admin', '2026-03-20 16:49:33', 'admin', '2026-03-20 16:50:37', '0');
INSERT INTO `pet_transfer_order` VALUES (3, 'TO202603201649301956', 3, '调入', 5, '测试', '2026-03-20', 'approved', 'approved', 100.000, 0.00, NULL, NULL, 1, '若依', '2026-03-20 16:50:24', NULL, 'admin', '2026-03-20 16:49:35', 'admin', '2026-03-20 16:50:25', '0');
INSERT INTO `pet_transfer_order` VALUES (4, 'TO202603201649312C9A', 3, '调入', 5, '测试', '2026-03-20', 'draft', 'draft', 100.000, 0.00, NULL, NULL, NULL, NULL, NULL, NULL, 'admin', '2026-03-20 16:49:36', 'admin', '2026-03-20 16:57:06', '2');
INSERT INTO `pet_transfer_order` VALUES (5, 'TO20260320174353BF0C', 3, '调入', 6, '河马', '2026-03-20', 'outbound', 'approved', 100.000, 0.00, '2026-03-20 17:44:04', NULL, 1, '若依', '2026-03-20 17:43:59', NULL, 'admin', '2026-03-20 17:43:53', 'admin', '2026-03-20 17:44:04', '0');

-- ----------------------------
-- Table structure for pet_warehouse
-- ----------------------------
DROP TABLE IF EXISTS `pet_warehouse`;
CREATE TABLE `pet_warehouse`  (
  `warehouse_id` bigint NOT NULL AUTO_INCREMENT COMMENT '仓库ID',
  `warehouse_code` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '仓库编码',
  `warehouse_name` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '仓库名称',
  `warehouse_type` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'NORMAL' COMMENT '仓库类型',
  `manager_id` bigint NULL DEFAULT NULL COMMENT '负责人ID',
  `manager_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '负责人',
  `phone` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '联系电话',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '仓库地址',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '更新时间',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标记（0存在 2删除）',
  PRIMARY KEY (`warehouse_id`) USING BTREE,
  UNIQUE INDEX `uk_pet_warehouse_code`(`warehouse_code` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '仓库档案' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of pet_warehouse
-- ----------------------------
INSERT INTO `pet_warehouse` VALUES (1, 'AUTO_001', '测试仓库_自动化', 'NORMAL', NULL, NULL, NULL, NULL, '0', NULL, 'admin', '2026-03-16 11:24:52', '', '2026-03-16 11:24:52', '0');
INSERT INTO `pet_warehouse` VALUES (2, 'AUTO_WH001', 'AUTO_测试仓库(已修改)', 'NORMAL', NULL, NULL, NULL, NULL, '0', NULL, 'admin', '2026-03-16 11:26:29', 'admin', '2026-03-16 11:26:29', '2');
INSERT INTO `pet_warehouse` VALUES (3, '100', '调入', 'NORMAL', NULL, NULL, NULL, NULL, '0', NULL, 'admin', '2026-03-20 15:25:09', '', '2026-03-20 15:25:09', '0');
INSERT INTO `pet_warehouse` VALUES (4, '101', '调出', 'NORMAL', NULL, NULL, NULL, NULL, '0', NULL, 'admin', '2026-03-20 15:25:16', '', '2026-03-20 15:25:16', '0');
INSERT INTO `pet_warehouse` VALUES (5, '4', '测试', 'NORMAL', NULL, NULL, NULL, NULL, '0', NULL, 'admin', '2026-03-20 16:48:59', 'admin', '2026-03-20 16:51:15', '2');
INSERT INTO `pet_warehouse` VALUES (6, '河马', '河马', 'NORMAL', NULL, NULL, NULL, NULL, '0', NULL, 'admin', '2026-03-20 17:43:27', '', '2026-03-20 17:43:27', '0');

-- ----------------------------
-- Table structure for qrtz_blob_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_blob_triggers`;
CREATE TABLE `qrtz_blob_triggers`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '调度名称',
  `trigger_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  `blob_data` blob NULL COMMENT '存放持久化Trigger对象',
  PRIMARY KEY (`sched_name`, `trigger_name`, `trigger_group`) USING BTREE,
  CONSTRAINT `qrtz_blob_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `qrtz_triggers` (`sched_name`, `trigger_name`, `trigger_group`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = 'Blob类型的触发器表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_blob_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_calendars
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_calendars`;
CREATE TABLE `qrtz_calendars`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '调度名称',
  `calendar_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '日历名称',
  `calendar` blob NOT NULL COMMENT '存放持久化calendar对象',
  PRIMARY KEY (`sched_name`, `calendar_name`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '日历信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_calendars
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_cron_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_cron_triggers`;
CREATE TABLE `qrtz_cron_triggers`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '调度名称',
  `trigger_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  `cron_expression` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'cron表达式',
  `time_zone_id` varchar(80) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '时区',
  PRIMARY KEY (`sched_name`, `trigger_name`, `trigger_group`) USING BTREE,
  CONSTRAINT `qrtz_cron_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `qrtz_triggers` (`sched_name`, `trigger_name`, `trigger_group`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = 'Cron类型的触发器表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_cron_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_fired_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_fired_triggers`;
CREATE TABLE `qrtz_fired_triggers`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '调度名称',
  `entry_id` varchar(95) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '调度器实例id',
  `trigger_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  `instance_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '调度器实例名',
  `fired_time` bigint NOT NULL COMMENT '触发的时间',
  `sched_time` bigint NOT NULL COMMENT '定时器制定的时间',
  `priority` int NOT NULL COMMENT '优先级',
  `state` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '状态',
  `job_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '任务名称',
  `job_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '任务组名',
  `is_nonconcurrent` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '是否并发',
  `requests_recovery` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '是否接受恢复执行',
  PRIMARY KEY (`sched_name`, `entry_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '已触发的触发器表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_fired_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_job_details
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_job_details`;
CREATE TABLE `qrtz_job_details`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '调度名称',
  `job_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '任务名称',
  `job_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '任务组名',
  `description` varchar(250) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '相关介绍',
  `job_class_name` varchar(250) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '执行任务类名称',
  `is_durable` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '是否持久化',
  `is_nonconcurrent` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '是否并发',
  `is_update_data` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '是否更新数据',
  `requests_recovery` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '是否接受恢复执行',
  `job_data` blob NULL COMMENT '存放持久化job对象',
  PRIMARY KEY (`sched_name`, `job_name`, `job_group`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '任务详细信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_job_details
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_locks
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_locks`;
CREATE TABLE `qrtz_locks`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '调度名称',
  `lock_name` varchar(40) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '悲观锁名称',
  PRIMARY KEY (`sched_name`, `lock_name`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '存储的悲观锁信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_locks
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_paused_trigger_grps
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_paused_trigger_grps`;
CREATE TABLE `qrtz_paused_trigger_grps`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '调度名称',
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  PRIMARY KEY (`sched_name`, `trigger_group`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '暂停的触发器表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_paused_trigger_grps
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_scheduler_state
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_scheduler_state`;
CREATE TABLE `qrtz_scheduler_state`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '调度名称',
  `instance_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '实例名称',
  `last_checkin_time` bigint NOT NULL COMMENT '上次检查时间',
  `checkin_interval` bigint NOT NULL COMMENT '检查间隔时间',
  PRIMARY KEY (`sched_name`, `instance_name`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '调度器状态表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_scheduler_state
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_simple_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_simple_triggers`;
CREATE TABLE `qrtz_simple_triggers`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '调度名称',
  `trigger_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  `repeat_count` bigint NOT NULL COMMENT '重复的次数统计',
  `repeat_interval` bigint NOT NULL COMMENT '重复的间隔时间',
  `times_triggered` bigint NOT NULL COMMENT '已经触发的次数',
  PRIMARY KEY (`sched_name`, `trigger_name`, `trigger_group`) USING BTREE,
  CONSTRAINT `qrtz_simple_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `qrtz_triggers` (`sched_name`, `trigger_name`, `trigger_group`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '简单触发器的信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_simple_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_simprop_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_simprop_triggers`;
CREATE TABLE `qrtz_simprop_triggers`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '调度名称',
  `trigger_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'qrtz_triggers表trigger_name的外键',
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'qrtz_triggers表trigger_group的外键',
  `str_prop_1` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'String类型的trigger的第一个参数',
  `str_prop_2` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'String类型的trigger的第二个参数',
  `str_prop_3` varchar(512) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'String类型的trigger的第三个参数',
  `int_prop_1` int NULL DEFAULT NULL COMMENT 'int类型的trigger的第一个参数',
  `int_prop_2` int NULL DEFAULT NULL COMMENT 'int类型的trigger的第二个参数',
  `long_prop_1` bigint NULL DEFAULT NULL COMMENT 'long类型的trigger的第一个参数',
  `long_prop_2` bigint NULL DEFAULT NULL COMMENT 'long类型的trigger的第二个参数',
  `dec_prop_1` decimal(13, 4) NULL DEFAULT NULL COMMENT 'decimal类型的trigger的第一个参数',
  `dec_prop_2` decimal(13, 4) NULL DEFAULT NULL COMMENT 'decimal类型的trigger的第二个参数',
  `bool_prop_1` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'Boolean类型的trigger的第一个参数',
  `bool_prop_2` varchar(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT 'Boolean类型的trigger的第二个参数',
  PRIMARY KEY (`sched_name`, `trigger_name`, `trigger_group`) USING BTREE,
  CONSTRAINT `qrtz_simprop_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `trigger_name`, `trigger_group`) REFERENCES `qrtz_triggers` (`sched_name`, `trigger_name`, `trigger_group`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '同步机制的行锁表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_simprop_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for qrtz_triggers
-- ----------------------------
DROP TABLE IF EXISTS `qrtz_triggers`;
CREATE TABLE `qrtz_triggers`  (
  `sched_name` varchar(120) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '调度名称',
  `trigger_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '触发器的名字',
  `trigger_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '触发器所属组的名字',
  `job_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'qrtz_job_details表job_name的外键',
  `job_group` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT 'qrtz_job_details表job_group的外键',
  `description` varchar(250) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '相关介绍',
  `next_fire_time` bigint NULL DEFAULT NULL COMMENT '上一次触发时间（毫秒）',
  `prev_fire_time` bigint NULL DEFAULT NULL COMMENT '下一次触发时间（默认为-1表示不触发）',
  `priority` int NULL DEFAULT NULL COMMENT '优先级',
  `trigger_state` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '触发器状态',
  `trigger_type` varchar(8) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '触发器的类型',
  `start_time` bigint NOT NULL COMMENT '开始时间',
  `end_time` bigint NULL DEFAULT NULL COMMENT '结束时间',
  `calendar_name` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '日程表名称',
  `misfire_instr` smallint NULL DEFAULT NULL COMMENT '补偿执行的策略',
  `job_data` blob NULL COMMENT '存放持久化job对象',
  PRIMARY KEY (`sched_name`, `trigger_name`, `trigger_group`) USING BTREE,
  INDEX `sched_name`(`sched_name` ASC, `job_name` ASC, `job_group` ASC) USING BTREE,
  CONSTRAINT `qrtz_triggers_ibfk_1` FOREIGN KEY (`sched_name`, `job_name`, `job_group`) REFERENCES `qrtz_job_details` (`sched_name`, `job_name`, `job_group`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '触发器详细信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of qrtz_triggers
-- ----------------------------

-- ----------------------------
-- Table structure for sys_config
-- ----------------------------
DROP TABLE IF EXISTS `sys_config`;
CREATE TABLE `sys_config`  (
  `config_id` int NOT NULL AUTO_INCREMENT COMMENT '参数主键',
  `config_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '参数名称',
  `config_key` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '参数键名',
  `config_value` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '参数键值',
  `config_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'N' COMMENT '系统内置（Y是 N否）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`config_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 100 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '参数配置表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_config
-- ----------------------------
INSERT INTO `sys_config` VALUES (1, '主框架页-默认皮肤样式名称', 'sys.index.skinName', 'skin-blue', 'Y', 'admin', '2026-03-15 16:16:26', '', NULL, '蓝色 skin-blue、绿色 skin-green、紫色 skin-purple、红色 skin-red、黄色 skin-yellow');
INSERT INTO `sys_config` VALUES (2, '用户管理-账号初始密码', 'sys.user.initPassword', '123456', 'Y', 'admin', '2026-03-15 16:16:26', '', NULL, '初始化密码 123456');
INSERT INTO `sys_config` VALUES (3, '主框架页-侧边栏主题', 'sys.index.sideTheme', 'theme-dark', 'Y', 'admin', '2026-03-15 16:16:26', '', NULL, '深色主题theme-dark，浅色主题theme-light');
INSERT INTO `sys_config` VALUES (4, '账号自助-验证码开关', 'sys.account.captchaEnabled', 'false', 'Y', 'admin', '2026-03-15 16:16:26', '', '2026-03-16 11:32:41', '是否开启验证码功能（true开启，false关闭）');
INSERT INTO `sys_config` VALUES (5, '账号自助-是否开启用户注册功能', 'sys.account.registerUser', 'false', 'Y', 'admin', '2026-03-15 16:16:26', '', NULL, '是否开启注册用户功能（true开启，false关闭）');
INSERT INTO `sys_config` VALUES (6, '用户登录-黑名单列表', 'sys.login.blackIPList', '', 'Y', 'admin', '2026-03-15 16:16:26', '', NULL, '设置登录IP黑名单限制，多个匹配项以;分隔，支持匹配（*通配、网段）');
INSERT INTO `sys_config` VALUES (7, '用户管理-初始密码修改策略', 'sys.account.initPasswordModify', '1', 'Y', 'admin', '2026-03-15 16:16:26', '', NULL, '0：初始密码修改策略关闭，没有任何提示，1：提醒用户，如果未修改初始密码，则在登录时就会提醒修改密码对话框');
INSERT INTO `sys_config` VALUES (8, '用户管理-账号密码更新周期', 'sys.account.passwordValidateDays', '0', 'Y', 'admin', '2026-03-15 16:16:26', '', NULL, '密码更新周期（填写数字，数据初始化值为0不限制，若修改必须为大于0小于365的正整数），如果超过这个周期登录系统时，则在登录时就会提醒修改密码对话框');

-- ----------------------------
-- Table structure for sys_dept
-- ----------------------------
DROP TABLE IF EXISTS `sys_dept`;
CREATE TABLE `sys_dept`  (
  `dept_id` bigint NOT NULL AUTO_INCREMENT COMMENT '部门id',
  `parent_id` bigint NULL DEFAULT 0 COMMENT '父部门id',
  `ancestors` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '祖级列表',
  `dept_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '部门名称',
  `order_num` int NULL DEFAULT 0 COMMENT '显示顺序',
  `leader` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '负责人',
  `phone` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '联系电话',
  `email` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '邮箱',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '部门状态（0正常 1停用）',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`dept_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 200 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '部门表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_dept
-- ----------------------------
INSERT INTO `sys_dept` VALUES (100, 0, '0', '若依科技', 0, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2026-03-15 16:16:26', '', NULL);
INSERT INTO `sys_dept` VALUES (101, 100, '0,100', '深圳总公司', 1, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2026-03-15 16:16:26', '', NULL);
INSERT INTO `sys_dept` VALUES (102, 100, '0,100', '长沙分公司', 2, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2026-03-15 16:16:26', '', NULL);
INSERT INTO `sys_dept` VALUES (103, 101, '0,100,101', '研发部门', 1, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2026-03-15 16:16:26', '', NULL);
INSERT INTO `sys_dept` VALUES (104, 101, '0,100,101', '市场部门', 2, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2026-03-15 16:16:26', '', NULL);
INSERT INTO `sys_dept` VALUES (105, 101, '0,100,101', '测试部门', 3, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2026-03-15 16:16:26', '', NULL);
INSERT INTO `sys_dept` VALUES (106, 101, '0,100,101', '财务部门', 4, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2026-03-15 16:16:26', '', NULL);
INSERT INTO `sys_dept` VALUES (107, 101, '0,100,101', '运维部门', 5, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2026-03-15 16:16:26', '', NULL);
INSERT INTO `sys_dept` VALUES (108, 102, '0,100,102', '市场部门', 1, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2026-03-15 16:16:26', '', NULL);
INSERT INTO `sys_dept` VALUES (109, 102, '0,100,102', '财务部门', 2, '若依', '15888888888', 'ry@qq.com', '0', '0', 'admin', '2026-03-15 16:16:26', '', NULL);

-- ----------------------------
-- Table structure for sys_dict_data
-- ----------------------------
DROP TABLE IF EXISTS `sys_dict_data`;
CREATE TABLE `sys_dict_data`  (
  `dict_code` bigint NOT NULL AUTO_INCREMENT COMMENT '字典编码',
  `dict_sort` int NULL DEFAULT 0 COMMENT '字典排序',
  `dict_label` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '字典标签',
  `dict_value` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '字典键值',
  `dict_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '字典类型',
  `css_class` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '样式属性（其他样式扩展）',
  `list_class` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '表格回显样式',
  `is_default` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT 'N' COMMENT '是否默认（Y是 N否）',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`dict_code`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 100 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '字典数据表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_dict_data
-- ----------------------------
INSERT INTO `sys_dict_data` VALUES (1, 1, '男', '0', 'sys_user_sex', '', '', 'Y', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '性别男');
INSERT INTO `sys_dict_data` VALUES (2, 2, '女', '1', 'sys_user_sex', '', '', 'N', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '性别女');
INSERT INTO `sys_dict_data` VALUES (3, 3, '未知', '2', 'sys_user_sex', '', '', 'N', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '性别未知');
INSERT INTO `sys_dict_data` VALUES (4, 1, '显示', '0', 'sys_show_hide', '', 'primary', 'Y', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '显示菜单');
INSERT INTO `sys_dict_data` VALUES (5, 2, '隐藏', '1', 'sys_show_hide', '', 'danger', 'N', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '隐藏菜单');
INSERT INTO `sys_dict_data` VALUES (6, 1, '正常', '0', 'sys_normal_disable', '', 'primary', 'Y', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (7, 2, '停用', '1', 'sys_normal_disable', '', 'danger', 'N', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '停用状态');
INSERT INTO `sys_dict_data` VALUES (8, 1, '正常', '0', 'sys_job_status', '', 'primary', 'Y', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (9, 2, '暂停', '1', 'sys_job_status', '', 'danger', 'N', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '停用状态');
INSERT INTO `sys_dict_data` VALUES (10, 1, '默认', 'DEFAULT', 'sys_job_group', '', '', 'Y', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '默认分组');
INSERT INTO `sys_dict_data` VALUES (11, 2, '系统', 'SYSTEM', 'sys_job_group', '', '', 'N', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '系统分组');
INSERT INTO `sys_dict_data` VALUES (12, 1, '是', 'Y', 'sys_yes_no', '', 'primary', 'Y', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '系统默认是');
INSERT INTO `sys_dict_data` VALUES (13, 2, '否', 'N', 'sys_yes_no', '', 'danger', 'N', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '系统默认否');
INSERT INTO `sys_dict_data` VALUES (14, 1, '通知', '1', 'sys_notice_type', '', 'warning', 'Y', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '通知');
INSERT INTO `sys_dict_data` VALUES (15, 2, '公告', '2', 'sys_notice_type', '', 'success', 'N', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '公告');
INSERT INTO `sys_dict_data` VALUES (16, 1, '正常', '0', 'sys_notice_status', '', 'primary', 'Y', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (17, 2, '关闭', '1', 'sys_notice_status', '', 'danger', 'N', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '关闭状态');
INSERT INTO `sys_dict_data` VALUES (18, 99, '其他', '0', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '其他操作');
INSERT INTO `sys_dict_data` VALUES (19, 1, '新增', '1', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '新增操作');
INSERT INTO `sys_dict_data` VALUES (20, 2, '修改', '2', 'sys_oper_type', '', 'info', 'N', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '修改操作');
INSERT INTO `sys_dict_data` VALUES (21, 3, '删除', '3', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '删除操作');
INSERT INTO `sys_dict_data` VALUES (22, 4, '授权', '4', 'sys_oper_type', '', 'primary', 'N', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '授权操作');
INSERT INTO `sys_dict_data` VALUES (23, 5, '导出', '5', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '导出操作');
INSERT INTO `sys_dict_data` VALUES (24, 6, '导入', '6', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '导入操作');
INSERT INTO `sys_dict_data` VALUES (25, 7, '强退', '7', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '强退操作');
INSERT INTO `sys_dict_data` VALUES (26, 8, '生成代码', '8', 'sys_oper_type', '', 'warning', 'N', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '生成操作');
INSERT INTO `sys_dict_data` VALUES (27, 9, '清空数据', '9', 'sys_oper_type', '', 'danger', 'N', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '清空操作');
INSERT INTO `sys_dict_data` VALUES (28, 1, '成功', '0', 'sys_common_status', '', 'primary', 'N', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '正常状态');
INSERT INTO `sys_dict_data` VALUES (29, 2, '失败', '1', 'sys_common_status', '', 'danger', 'N', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '停用状态');

-- ----------------------------
-- Table structure for sys_dict_type
-- ----------------------------
DROP TABLE IF EXISTS `sys_dict_type`;
CREATE TABLE `sys_dict_type`  (
  `dict_id` bigint NOT NULL AUTO_INCREMENT COMMENT '字典主键',
  `dict_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '字典名称',
  `dict_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '字典类型',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '状态（0正常 1停用）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`dict_id`) USING BTREE,
  UNIQUE INDEX `dict_type`(`dict_type` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 100 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '字典类型表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_dict_type
-- ----------------------------
INSERT INTO `sys_dict_type` VALUES (1, '用户性别', 'sys_user_sex', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '用户性别列表');
INSERT INTO `sys_dict_type` VALUES (2, '菜单状态', 'sys_show_hide', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '菜单状态列表');
INSERT INTO `sys_dict_type` VALUES (3, '系统开关', 'sys_normal_disable', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '系统开关列表');
INSERT INTO `sys_dict_type` VALUES (4, '任务状态', 'sys_job_status', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '任务状态列表');
INSERT INTO `sys_dict_type` VALUES (5, '任务分组', 'sys_job_group', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '任务分组列表');
INSERT INTO `sys_dict_type` VALUES (6, '系统是否', 'sys_yes_no', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '系统是否列表');
INSERT INTO `sys_dict_type` VALUES (7, '通知类型', 'sys_notice_type', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '通知类型列表');
INSERT INTO `sys_dict_type` VALUES (8, '通知状态', 'sys_notice_status', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '通知状态列表');
INSERT INTO `sys_dict_type` VALUES (9, '操作类型', 'sys_oper_type', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '操作类型列表');
INSERT INTO `sys_dict_type` VALUES (10, '系统状态', 'sys_common_status', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '登录状态列表');

-- ----------------------------
-- Table structure for sys_job
-- ----------------------------
DROP TABLE IF EXISTS `sys_job`;
CREATE TABLE `sys_job`  (
  `job_id` bigint NOT NULL AUTO_INCREMENT COMMENT '任务ID',
  `job_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT '' COMMENT '任务名称',
  `job_group` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL DEFAULT 'DEFAULT' COMMENT '任务组名',
  `invoke_target` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '调用目标字符串',
  `cron_expression` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT 'cron执行表达式',
  `misfire_policy` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '3' COMMENT '计划执行错误策略（1立即执行 2执行一次 3放弃执行）',
  `concurrent` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '1' COMMENT '是否并发执行（0允许 1禁止）',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '状态（0正常 1暂停）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '备注信息',
  PRIMARY KEY (`job_id`, `job_name`, `job_group`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 100 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '定时任务调度表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_job
-- ----------------------------
INSERT INTO `sys_job` VALUES (1, '系统默认（无参）', 'DEFAULT', 'ryTask.ryNoParams', '0/10 * * * * ?', '3', '1', '1', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_job` VALUES (2, '系统默认（有参）', 'DEFAULT', 'ryTask.ryParams(\'ry\')', '0/15 * * * * ?', '3', '1', '1', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_job` VALUES (3, '系统默认（多参）', 'DEFAULT', 'ryTask.ryMultipleParams(\'ry\', true, 2000L, 316.50D, 100)', '0/20 * * * * ?', '3', '1', '1', 'admin', '2026-03-15 16:16:26', '', NULL, '');

-- ----------------------------
-- Table structure for sys_job_log
-- ----------------------------
DROP TABLE IF EXISTS `sys_job_log`;
CREATE TABLE `sys_job_log`  (
  `job_log_id` bigint NOT NULL AUTO_INCREMENT COMMENT '任务日志ID',
  `job_name` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '任务名称',
  `job_group` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '任务组名',
  `invoke_target` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '调用目标字符串',
  `job_message` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '日志信息',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '执行状态（0正常 1失败）',
  `exception_info` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '异常信息',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`job_log_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '定时任务调度日志表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_job_log
-- ----------------------------

-- ----------------------------
-- Table structure for sys_logininfor
-- ----------------------------
DROP TABLE IF EXISTS `sys_logininfor`;
CREATE TABLE `sys_logininfor`  (
  `info_id` bigint NOT NULL AUTO_INCREMENT COMMENT '访问ID',
  `user_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '用户账号',
  `ipaddr` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '登录IP地址',
  `login_location` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '登录地点',
  `browser` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '浏览器类型',
  `os` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '操作系统',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '登录状态（0成功 1失败）',
  `msg` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '提示消息',
  `login_time` datetime NULL DEFAULT NULL COMMENT '访问时间',
  PRIMARY KEY (`info_id`) USING BTREE,
  INDEX `idx_sys_logininfor_s`(`status` ASC) USING BTREE,
  INDEX `idx_sys_logininfor_lt`(`login_time` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 157 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '系统访问记录' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_logininfor
-- ----------------------------
INSERT INTO `sys_logininfor` VALUES (100, 'admin', '127.0.0.1', '内网IP', 'Chrome 145', 'Windows10', '0', '登录成功', '2026-03-15 16:41:08');
INSERT INTO `sys_logininfor` VALUES (101, 'admin', '127.0.0.1', '内网IP', 'Chrome 145', 'Windows10', '0', '登录成功', '2026-03-15 16:41:36');
INSERT INTO `sys_logininfor` VALUES (102, 'admin', '127.0.0.1', '内网IP', 'PowerShell 7.5.4', 'Windows 10.0', '1', '验证码已失效', '2026-03-15 16:48:46');
INSERT INTO `sys_logininfor` VALUES (103, 'admin', '127.0.0.1', '内网IP', 'Chrome 145', 'Windows10', '0', '登录成功', '2026-03-15 18:24:02');
INSERT INTO `sys_logininfor` VALUES (104, 'admin', '127.0.0.1', '内网IP', 'Chrome 145', 'Windows10', '0', '登录成功', '2026-03-15 18:24:05');
INSERT INTO `sys_logininfor` VALUES (105, 'admin', '127.0.0.1', '内网IP', 'Chrome 145', 'Windows10', '0', '登录成功', '2026-03-16 08:46:23');
INSERT INTO `sys_logininfor` VALUES (106, 'admin', '127.0.0.1', '内网IP', 'Chrome 145', 'Windows10', '1', '验证码错误', '2026-03-16 08:46:23');
INSERT INTO `sys_logininfor` VALUES (107, 'admin', '127.0.0.1', '内网IP', 'Chrome 145', 'Windows10', '0', '登录成功', '2026-03-16 08:46:35');
INSERT INTO `sys_logininfor` VALUES (108, 'admin', '127.0.0.1', '内网IP', 'Hacker', 'Hacker', '1', '验证码已失效', '2026-03-16 11:17:16');
INSERT INTO `sys_logininfor` VALUES (109, 'admin', '127.0.0.1', '内网IP', 'Hacker', 'Hacker', '1', '验证码已失效', '2026-03-16 11:17:16');
INSERT INTO `sys_logininfor` VALUES (110, 'admin', '127.0.0.1', '内网IP', 'Hacker', 'Hacker', '1', '验证码已失效', '2026-03-16 11:17:16');
INSERT INTO `sys_logininfor` VALUES (111, 'admin', '127.0.0.1', '内网IP', 'Hacker', 'Hacker', '1', '验证码已失效', '2026-03-16 11:17:16');
INSERT INTO `sys_logininfor` VALUES (112, 'admin', '127.0.0.1', '内网IP', 'Hacker', 'Hacker', '1', '验证码错误', '2026-03-16 11:17:16');
INSERT INTO `sys_logininfor` VALUES (113, 'admin', '127.0.0.1', '内网IP', 'Hacker', 'Hacker', '1', '验证码已失效', '2026-03-16 11:17:16');
INSERT INTO `sys_logininfor` VALUES (114, 'admin', '127.0.0.1', '内网IP', 'Hacker', 'Hacker', '1', '验证码已失效', '2026-03-16 11:17:16');
INSERT INTO `sys_logininfor` VALUES (115, 'admin', '127.0.0.1', '内网IP', 'Hacker', 'Hacker', '1', '验证码已失效', '2026-03-16 11:17:16');
INSERT INTO `sys_logininfor` VALUES (116, 'admin', '127.0.0.1', '内网IP', 'Hacker', 'Hacker', '1', '验证码已失效', '2026-03-16 11:17:16');
INSERT INTO `sys_logininfor` VALUES (117, 'admin', '127.0.0.1', '内网IP', 'Hacker', 'Hacker', '1', '验证码已失效', '2026-03-16 11:17:16');
INSERT INTO `sys_logininfor` VALUES (118, 'admin', '127.0.0.1', '内网IP', 'Hacker', 'Hacker', '1', '验证码已失效', '2026-03-16 11:17:17');
INSERT INTO `sys_logininfor` VALUES (119, 'admin', '127.0.0.1', '内网IP', 'Hacker', 'Hacker', '1', '验证码已失效', '2026-03-16 11:17:17');
INSERT INTO `sys_logininfor` VALUES (120, 'admin', '127.0.0.1', '内网IP', 'Hacker', 'Hacker', '1', '验证码已失效', '2026-03-16 11:17:17');
INSERT INTO `sys_logininfor` VALUES (121, 'admin', '127.0.0.1', '内网IP', 'Hacker', 'Hacker', '1', '验证码已失效', '2026-03-16 11:17:17');
INSERT INTO `sys_logininfor` VALUES (122, 'admin', '127.0.0.1', '内网IP', 'Hacker', 'Hacker', '1', '验证码已失效', '2026-03-16 11:17:17');
INSERT INTO `sys_logininfor` VALUES (123, 'admin', '127.0.0.1', '内网IP', 'Hacker', 'Hacker', '1', '验证码已失效', '2026-03-16 11:17:17');
INSERT INTO `sys_logininfor` VALUES (124, 'admin', '127.0.0.1', '内网IP', 'Hacker', 'Hacker', '1', '验证码已失效', '2026-03-16 11:17:17');
INSERT INTO `sys_logininfor` VALUES (125, 'admin', '127.0.0.1', '内网IP', 'Hacker', 'Hacker', '1', '验证码已失效', '2026-03-16 11:17:17');
INSERT INTO `sys_logininfor` VALUES (126, 'admin', '127.0.0.1', '内网IP', 'Hacker', 'Hacker', '1', '验证码已失效', '2026-03-16 11:17:17');
INSERT INTO `sys_logininfor` VALUES (127, 'admin', '127.0.0.1', '内网IP', 'Hacker', 'Hacker', '1', '验证码已失效', '2026-03-16 11:17:17');
INSERT INTO `sys_logininfor` VALUES (128, 'admin', '127.0.0.1', '内网IP', 'Hacker', 'Hacker', '1', '验证码已失效', '2026-03-16 11:17:17');
INSERT INTO `sys_logininfor` VALUES (129, 'admin', '127.0.0.1', '内网IP', 'Hacker', 'Hacker', '1', '验证码已失效', '2026-03-16 11:17:17');
INSERT INTO `sys_logininfor` VALUES (130, 'admin', '127.0.0.1', '内网IP', 'Hacker', 'Hacker', '1', '验证码已失效', '2026-03-16 11:17:17');
INSERT INTO `sys_logininfor` VALUES (131, 'admin', '127.0.0.1', '内网IP', 'Hacker', 'Hacker', '1', '验证码已失效', '2026-03-16 11:17:17');
INSERT INTO `sys_logininfor` VALUES (132, 'admin', '127.0.0.1', '内网IP', 'Hacker', 'Hacker', '1', '验证码已失效', '2026-03-16 11:17:17');
INSERT INTO `sys_logininfor` VALUES (133, 'admin', '127.0.0.1', '内网IP', 'Hacker', 'Hacker', '1', '验证码已失效', '2026-03-16 11:17:17');
INSERT INTO `sys_logininfor` VALUES (134, 'admin', '127.0.0.1', '内网IP', 'Hacker', 'Hacker', '1', '验证码已失效', '2026-03-16 11:17:17');
INSERT INTO `sys_logininfor` VALUES (135, 'admin', '127.0.0.1', '内网IP', 'Hacker', 'Hacker', '1', '验证码已失效', '2026-03-16 11:17:17');
INSERT INTO `sys_logininfor` VALUES (136, 'admin', '127.0.0.1', '内网IP', 'Hacker', 'Hacker', '1', '验证码已失效', '2026-03-16 11:17:17');
INSERT INTO `sys_logininfor` VALUES (137, 'admin', '127.0.0.1', '内网IP', 'Hacker', 'Hacker', '1', '验证码已失效', '2026-03-16 11:17:17');
INSERT INTO `sys_logininfor` VALUES (138, 'admin', '127.0.0.1', '内网IP', 'Hacker', 'Hacker', '0', '登录成功', '2026-03-16 11:22:42');
INSERT INTO `sys_logininfor` VALUES (139, 'admin', '127.0.0.1', '内网IP', 'Chrome 145', 'Windows10', '0', '登录成功', '2026-03-16 12:38:48');
INSERT INTO `sys_logininfor` VALUES (140, 'admin', '127.0.0.1', '内网IP', 'Chrome 145', 'Windows10', '0', '登录成功', '2026-03-16 18:41:55');
INSERT INTO `sys_logininfor` VALUES (141, 'admin', '127.0.0.1', '内网IP', 'Chrome 145', 'Windows10', '0', '登录成功', '2026-03-16 18:43:40');
INSERT INTO `sys_logininfor` VALUES (142, 'admin', '127.0.0.1', '内网IP', 'Edge 146', 'Windows >=10', '0', '登录成功', '2026-03-20 13:08:55');
INSERT INTO `sys_logininfor` VALUES (143, 'ry', '127.0.0.1', '内网IP', 'Edge 146', 'Windows >=10', '0', '登录成功', '2026-03-20 13:15:03');
INSERT INTO `sys_logininfor` VALUES (144, 'admin', '127.0.0.1', '内网IP', 'Chrome 146', 'Windows10', '0', '登录成功', '2026-03-20 15:24:23');
INSERT INTO `sys_logininfor` VALUES (145, 'admin', '127.0.0.1', '内网IP', 'Edge 146', 'Windows >=10', '0', '登录成功', '2026-03-20 16:28:37');
INSERT INTO `sys_logininfor` VALUES (146, 'admin', '127.0.0.1', '内网IP', 'Chrome 146', 'Windows10', '0', '登录成功', '2026-03-20 16:48:31');
INSERT INTO `sys_logininfor` VALUES (147, 'admin', '127.0.0.1', '内网IP', 'Chrome 146', 'Windows10', '0', '登录成功', '2026-03-20 16:48:34');
INSERT INTO `sys_logininfor` VALUES (148, 'admin', '127.0.0.1', '内网IP', 'Chrome 146', 'Windows10', '0', '登录成功', '2026-03-20 17:43:03');
INSERT INTO `sys_logininfor` VALUES (149, 'ry', '127.0.0.1', '内网IP', 'Edge 146', 'Windows >=10', '0', '登录成功', '2026-03-20 17:43:44');
INSERT INTO `sys_logininfor` VALUES (150, 'admin', '127.0.0.1', '内网IP', 'Chrome 146', 'Windows10', '0', '登录成功', '2026-03-20 18:53:39');
INSERT INTO `sys_logininfor` VALUES (151, 'admin', '127.0.0.1', '内网IP', 'Edge 146', 'Windows >=10', '0', '登录成功', '2026-03-20 19:00:39');
INSERT INTO `sys_logininfor` VALUES (152, 'ry', '127.0.0.1', '内网IP', 'Edge 146', 'Windows >=10', '0', '登录成功', '2026-03-20 19:00:45');
INSERT INTO `sys_logininfor` VALUES (153, 'admin', '127.0.0.1', '内网IP', 'Edge 146', 'Windows >=10', '0', '登录成功', '2026-03-20 20:04:54');
INSERT INTO `sys_logininfor` VALUES (154, 'ry', '127.0.0.1', '内网IP', 'Edge 146', 'Windows >=10', '0', '登录成功', '2026-03-20 20:05:38');
INSERT INTO `sys_logininfor` VALUES (155, 'admin', '127.0.0.1', '内网IP', 'Chrome 146', 'Windows10', '0', '登录成功', '2026-03-20 20:24:54');
INSERT INTO `sys_logininfor` VALUES (156, 'admin', '127.0.0.1', '内网IP', 'Edge 146', 'Windows >=10', '0', '登录成功', '2026-03-20 20:53:19');

-- ----------------------------
-- Table structure for sys_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_menu`;
CREATE TABLE `sys_menu`  (
  `menu_id` bigint NOT NULL AUTO_INCREMENT COMMENT '菜单ID',
  `menu_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '菜单名称',
  `parent_id` bigint NULL DEFAULT 0 COMMENT '父菜单ID',
  `order_num` int NULL DEFAULT 0 COMMENT '显示顺序',
  `path` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '路由地址',
  `component` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '组件路径',
  `query` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '路由参数',
  `route_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '路由名称',
  `is_frame` int NULL DEFAULT 1 COMMENT '是否为外链（0是 1否）',
  `is_cache` int NULL DEFAULT 0 COMMENT '是否缓存（0缓存 1不缓存）',
  `menu_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '菜单类型（M目录 C菜单 F按钮）',
  `visible` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '菜单状态（0显示 1隐藏）',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '菜单状态（0正常 1停用）',
  `perms` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '权限标识',
  `icon` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '#' COMMENT '菜单图标',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '备注',
  PRIMARY KEY (`menu_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2135 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '菜单权限表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_menu
-- ----------------------------
INSERT INTO `sys_menu` VALUES (1, '系统管理', 0, 1, 'system', NULL, '', '', 1, 0, 'M', '0', '0', '', 'system', 'admin', '2026-03-15 16:16:26', '', NULL, '系统管理目录');
INSERT INTO `sys_menu` VALUES (2, '系统监控', 0, 2, 'monitor', NULL, '', '', 1, 0, 'M', '0', '0', '', 'monitor', 'admin', '2026-03-15 16:16:26', '', NULL, '系统监控目录');
INSERT INTO `sys_menu` VALUES (3, '系统工具', 0, 3, 'tool', NULL, '', '', 1, 0, 'M', '0', '0', '', 'tool', 'admin', '2026-03-15 16:16:26', '', NULL, '系统工具目录');
INSERT INTO `sys_menu` VALUES (4, '若依官网', 0, 4, 'http://ruoyi.vip', NULL, '', '', 0, 0, 'M', '0', '0', '', 'guide', 'admin', '2026-03-15 16:16:26', '', NULL, '若依官网地址');
INSERT INTO `sys_menu` VALUES (100, '用户管理', 1, 1, 'user', 'system/user/index', '', '', 1, 0, 'C', '0', '0', 'system:user:list', 'user', 'admin', '2026-03-15 16:16:26', '', NULL, '用户管理菜单');
INSERT INTO `sys_menu` VALUES (101, '角色管理', 1, 2, 'role', 'system/role/index', '', '', 1, 0, 'C', '0', '0', 'system:role:list', 'peoples', 'admin', '2026-03-15 16:16:26', '', NULL, '角色管理菜单');
INSERT INTO `sys_menu` VALUES (102, '菜单管理', 1, 3, 'menu', 'system/menu/index', '', '', 1, 0, 'C', '0', '0', 'system:menu:list', 'tree-table', 'admin', '2026-03-15 16:16:26', '', NULL, '菜单管理菜单');
INSERT INTO `sys_menu` VALUES (103, '部门管理', 1, 4, 'dept', 'system/dept/index', '', '', 1, 0, 'C', '0', '0', 'system:dept:list', 'tree', 'admin', '2026-03-15 16:16:26', '', NULL, '部门管理菜单');
INSERT INTO `sys_menu` VALUES (104, '岗位管理', 1, 5, 'post', 'system/post/index', '', '', 1, 0, 'C', '0', '0', 'system:post:list', 'post', 'admin', '2026-03-15 16:16:26', '', NULL, '岗位管理菜单');
INSERT INTO `sys_menu` VALUES (105, '字典管理', 1, 6, 'dict', 'system/dict/index', '', '', 1, 0, 'C', '0', '0', 'system:dict:list', 'dict', 'admin', '2026-03-15 16:16:26', '', NULL, '字典管理菜单');
INSERT INTO `sys_menu` VALUES (106, '参数设置', 1, 7, 'config', 'system/config/index', '', '', 1, 0, 'C', '0', '0', 'system:config:list', 'edit', 'admin', '2026-03-15 16:16:26', '', NULL, '参数设置菜单');
INSERT INTO `sys_menu` VALUES (107, '通知公告', 1, 8, 'notice', 'system/notice/index', '', '', 1, 0, 'C', '0', '0', 'system:notice:list', 'message', 'admin', '2026-03-15 16:16:26', '', NULL, '通知公告菜单');
INSERT INTO `sys_menu` VALUES (108, '日志管理', 1, 9, 'log', '', '', '', 1, 0, 'M', '0', '0', '', 'log', 'admin', '2026-03-15 16:16:26', '', NULL, '日志管理菜单');
INSERT INTO `sys_menu` VALUES (109, '在线用户', 2, 1, 'online', 'monitor/online/index', '', '', 1, 0, 'C', '0', '0', 'monitor:online:list', 'online', 'admin', '2026-03-15 16:16:26', '', NULL, '在线用户菜单');
INSERT INTO `sys_menu` VALUES (110, '定时任务', 2, 2, 'job', 'monitor/job/index', '', '', 1, 0, 'C', '0', '0', 'monitor:job:list', 'job', 'admin', '2026-03-15 16:16:26', '', NULL, '定时任务菜单');
INSERT INTO `sys_menu` VALUES (111, '数据监控', 2, 3, 'druid', 'monitor/druid/index', '', '', 1, 0, 'C', '0', '0', 'monitor:druid:list', 'druid', 'admin', '2026-03-15 16:16:26', '', NULL, '数据监控菜单');
INSERT INTO `sys_menu` VALUES (112, '服务监控', 2, 4, 'server', 'monitor/server/index', '', '', 1, 0, 'C', '0', '0', 'monitor:server:list', 'server', 'admin', '2026-03-15 16:16:26', '', NULL, '服务监控菜单');
INSERT INTO `sys_menu` VALUES (113, '缓存监控', 2, 5, 'cache', 'monitor/cache/index', '', '', 1, 0, 'C', '0', '0', 'monitor:cache:list', 'redis', 'admin', '2026-03-15 16:16:26', '', NULL, '缓存监控菜单');
INSERT INTO `sys_menu` VALUES (114, '缓存列表', 2, 6, 'cacheList', 'monitor/cache/list', '', '', 1, 0, 'C', '0', '0', 'monitor:cache:list', 'redis-list', 'admin', '2026-03-15 16:16:26', '', NULL, '缓存列表菜单');
INSERT INTO `sys_menu` VALUES (115, '表单构建', 3, 1, 'build', 'tool/build/index', '', '', 1, 0, 'C', '0', '0', 'tool:build:list', 'build', 'admin', '2026-03-15 16:16:26', '', NULL, '表单构建菜单');
INSERT INTO `sys_menu` VALUES (116, '代码生成', 3, 2, 'gen', 'tool/gen/index', '', '', 1, 0, 'C', '0', '0', 'tool:gen:list', 'code', 'admin', '2026-03-15 16:16:26', '', NULL, '代码生成菜单');
INSERT INTO `sys_menu` VALUES (117, '系统接口', 3, 3, 'swagger', 'tool/swagger/index', '', '', 1, 0, 'C', '0', '0', 'tool:swagger:list', 'swagger', 'admin', '2026-03-15 16:16:26', '', NULL, '系统接口菜单');
INSERT INTO `sys_menu` VALUES (500, '操作日志', 108, 1, 'operlog', 'monitor/operlog/index', '', '', 1, 0, 'C', '0', '0', 'monitor:operlog:list', 'form', 'admin', '2026-03-15 16:16:26', '', NULL, '操作日志菜单');
INSERT INTO `sys_menu` VALUES (501, '登录日志', 108, 2, 'logininfor', 'monitor/logininfor/index', '', '', 1, 0, 'C', '0', '0', 'monitor:logininfor:list', 'logininfor', 'admin', '2026-03-15 16:16:26', '', NULL, '登录日志菜单');
INSERT INTO `sys_menu` VALUES (1000, '用户查询', 100, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'system:user:query', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1001, '用户新增', 100, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'system:user:add', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1002, '用户修改', 100, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'system:user:edit', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1003, '用户删除', 100, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'system:user:remove', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1004, '用户导出', 100, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'system:user:export', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1005, '用户导入', 100, 6, '', '', '', '', 1, 0, 'F', '0', '0', 'system:user:import', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1006, '重置密码', 100, 7, '', '', '', '', 1, 0, 'F', '0', '0', 'system:user:resetPwd', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1007, '角色查询', 101, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'system:role:query', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1008, '角色新增', 101, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'system:role:add', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1009, '角色修改', 101, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'system:role:edit', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1010, '角色删除', 101, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'system:role:remove', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1011, '角色导出', 101, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'system:role:export', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1012, '菜单查询', 102, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'system:menu:query', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1013, '菜单新增', 102, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'system:menu:add', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1014, '菜单修改', 102, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'system:menu:edit', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1015, '菜单删除', 102, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'system:menu:remove', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1016, '部门查询', 103, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'system:dept:query', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1017, '部门新增', 103, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'system:dept:add', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1018, '部门修改', 103, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'system:dept:edit', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1019, '部门删除', 103, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'system:dept:remove', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1020, '岗位查询', 104, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'system:post:query', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1021, '岗位新增', 104, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'system:post:add', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1022, '岗位修改', 104, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'system:post:edit', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1023, '岗位删除', 104, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'system:post:remove', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1024, '岗位导出', 104, 5, '', '', '', '', 1, 0, 'F', '0', '0', 'system:post:export', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1025, '字典查询', 105, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:dict:query', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1026, '字典新增', 105, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:dict:add', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1027, '字典修改', 105, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:dict:edit', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1028, '字典删除', 105, 4, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:dict:remove', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1029, '字典导出', 105, 5, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:dict:export', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1030, '参数查询', 106, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:config:query', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1031, '参数新增', 106, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:config:add', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1032, '参数修改', 106, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:config:edit', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1033, '参数删除', 106, 4, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:config:remove', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1034, '参数导出', 106, 5, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:config:export', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1035, '公告查询', 107, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:notice:query', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1036, '公告新增', 107, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:notice:add', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1037, '公告修改', 107, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:notice:edit', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1038, '公告删除', 107, 4, '#', '', '', '', 1, 0, 'F', '0', '0', 'system:notice:remove', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1039, '操作查询', 500, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:query', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1040, '操作删除', 500, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:remove', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1041, '日志导出', 500, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:operlog:export', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1042, '登录查询', 501, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:query', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1043, '登录删除', 501, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:remove', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1044, '日志导出', 501, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:export', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1045, '账户解锁', 501, 4, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:logininfor:unlock', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1046, '在线查询', 109, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:online:query', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1047, '批量强退', 109, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:online:batchLogout', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1048, '单条强退', 109, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:online:forceLogout', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1049, '任务查询', 110, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:job:query', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1050, '任务新增', 110, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:job:add', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1051, '任务修改', 110, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:job:edit', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1052, '任务删除', 110, 4, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:job:remove', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1053, '状态修改', 110, 5, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:job:changeStatus', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1054, '任务导出', 110, 6, '#', '', '', '', 1, 0, 'F', '0', '0', 'monitor:job:export', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1055, '生成查询', 116, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'tool:gen:query', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1056, '生成修改', 116, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'tool:gen:edit', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1057, '生成删除', 116, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'tool:gen:remove', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1058, '导入代码', 116, 4, '#', '', '', '', 1, 0, 'F', '0', '0', 'tool:gen:import', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1059, '预览代码', 116, 5, '#', '', '', '', 1, 0, 'F', '0', '0', 'tool:gen:preview', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (1060, '生成代码', 116, 6, '#', '', '', '', 1, 0, 'F', '0', '0', 'tool:gen:code', '#', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2000, '宠物ERP', 0, 6, 'pet', NULL, NULL, '', 1, 0, 'M', '0', '0', '', 'shop', 'admin', '2026-03-15 16:16:27', '', NULL, '宠物经销商ERP根菜单');
INSERT INTO `sys_menu` VALUES (2001, '仪表盘', 2000, 1, 'dashboard', 'pet/dashboard/index', NULL, '', 1, 0, 'C', '0', '0', 'pet:dashboard:view', 'dashboard', 'admin', '2026-03-15 16:16:27', '', NULL, 'ERP首页');
INSERT INTO `sys_menu` VALUES (2002, '客户管理', 2000, 2, 'customer', NULL, NULL, '', 1, 0, 'M', '0', '0', '', 'peoples', 'admin', '2026-03-15 16:16:27', '', NULL, '客户管理');
INSERT INTO `sys_menu` VALUES (2003, '销售管理', 2000, 3, 'sale', NULL, NULL, '', 1, 0, 'M', '0', '0', '', 'form', 'admin', '2026-03-15 16:16:27', '', NULL, '销售管理');
INSERT INTO `sys_menu` VALUES (2004, '采购管理', 2000, 4, 'purchase', NULL, NULL, '', 1, 0, 'M', '0', '0', '', 'shopping', 'admin', '2026-03-15 16:16:27', '', NULL, '采购管理');
INSERT INTO `sys_menu` VALUES (2005, '库存管理', 2000, 5, 'inventory', NULL, NULL, '', 1, 0, 'M', '0', '0', '', 'build', 'admin', '2026-03-15 16:16:27', '', NULL, '库存管理');
INSERT INTO `sys_menu` VALUES (2006, '财务管理', 2000, 6, 'finance', NULL, NULL, '', 1, 0, 'M', '0', '0', '', 'money', 'admin', '2026-03-15 16:16:27', '', NULL, '财务管理');
INSERT INTO `sys_menu` VALUES (2007, '基础数据', 2000, 7, 'base', NULL, NULL, '', 1, 0, 'M', '0', '0', '', 'tree-table', 'admin', '2026-03-15 16:16:27', '', NULL, '基础资料');
INSERT INTO `sys_menu` VALUES (2008, '客户档案', 2002, 1, 'archive', 'pet/base/customer/index', NULL, '', 1, 0, 'C', '0', '0', 'pet:customer:list', 'user', 'admin', '2026-03-15 16:16:27', '', NULL, '客户档案');
INSERT INTO `sys_menu` VALUES (2009, '销售订单', 2003, 1, 'order', 'pet/sale/order/index', NULL, '', 1, 0, 'C', '0', '0', 'pet:saleOrder:list', 'edit', 'admin', '2026-03-15 16:16:27', '', NULL, '销售订单');
INSERT INTO `sys_menu` VALUES (2010, '销售出库', 2003, 2, 'outbound', 'pet/sale/outbound/index', NULL, '', 1, 0, 'C', '0', '0', 'pet:saleOutbound:list', 'upload', 'admin', '2026-03-15 16:16:27', '', NULL, '销售出库');
INSERT INTO `sys_menu` VALUES (2011, '销售退货', 2003, 3, 'return', 'pet/sale/return/index', NULL, '', 1, 0, 'C', '0', '0', 'pet:saleReturn:list', 'undo', 'admin', '2026-03-15 16:16:27', '', NULL, '销售退货');
INSERT INTO `sys_menu` VALUES (2012, '销售换货', 2003, 4, 'exchange', 'pet/sale/exchange/index', NULL, '', 1, 0, 'C', '0', '0', 'pet:saleExchange:list', 'refresh', 'admin', '2026-03-15 16:16:27', '', NULL, '销售换货');
INSERT INTO `sys_menu` VALUES (2013, '销售报表', 2003, 5, 'report', 'pet/sale/report/index', NULL, '', 1, 0, 'C', '0', '0', 'pet:saleReport:view', 'chart', 'admin', '2026-03-15 16:16:27', '', NULL, '销售报表');
INSERT INTO `sys_menu` VALUES (2014, '采购订单', 2004, 1, 'order', 'pet/purchase/order/index', NULL, '', 1, 0, 'C', '0', '0', 'pet:purchaseOrder:list', 'documentation', 'admin', '2026-03-15 16:16:27', '', NULL, '采购订单');
INSERT INTO `sys_menu` VALUES (2015, '采购入库', 2004, 2, 'receipt', 'pet/purchase/receipt/index', NULL, '', 1, 0, 'C', '0', '0', 'pet:purchaseReceipt:list', 'clipboard', 'admin', '2026-03-15 16:16:27', '', NULL, '采购入库');
INSERT INTO `sys_menu` VALUES (2016, '采购退货', 2004, 3, 'return', 'pet/purchase/return/index', NULL, '', 1, 0, 'C', '0', '0', 'pet:purchaseReturn:list', 'exit-fullscreen', 'admin', '2026-03-15 16:16:27', '', NULL, '采购退货');
INSERT INTO `sys_menu` VALUES (2017, '采购报表', 2004, 4, 'report', 'pet/purchase/report/index', NULL, '', 1, 0, 'C', '0', '0', 'pet:purchaseReport:view', 'chart', 'admin', '2026-03-15 16:16:27', '', NULL, '采购报表');
INSERT INTO `sys_menu` VALUES (2018, '库存台账', 2005, 1, 'stock', 'pet/inventory/stock/index', NULL, '', 1, 0, 'C', '0', '0', 'pet:stock:list', 'clipboard', 'admin', '2026-03-15 16:16:27', '', NULL, '库存台账');
INSERT INTO `sys_menu` VALUES (2019, '库存流水', 2005, 2, 'flow', 'pet/inventory/flow/index', NULL, '', 1, 0, 'C', '0', '0', 'pet:stockTxn:list', 'documentation', 'admin', '2026-03-15 16:16:27', '', NULL, '库存流水');
INSERT INTO `sys_menu` VALUES (2020, '调拨管理', 2005, 3, 'transfer', 'pet/inventory/transfer/index', NULL, '', 1, 0, 'C', '0', '0', 'pet:transfer:list', 'switch', 'admin', '2026-03-15 16:16:27', '', NULL, '库存调拨');
INSERT INTO `sys_menu` VALUES (2021, '库存预警', 2005, 4, 'alert', 'pet/inventory/alert/index', NULL, '', 1, 0, 'C', '0', '0', 'pet:inventoryAlert:list', 'warning', 'admin', '2026-03-15 16:16:27', '', NULL, '库存预警');
INSERT INTO `sys_menu` VALUES (2022, '库存报表', 2005, 5, 'report', 'pet/inventory/report/index', NULL, '', 1, 0, 'C', '0', '0', 'pet:inventoryReport:view', 'list', 'admin', '2026-03-15 16:16:27', '', NULL, '库存报表');
INSERT INTO `sys_menu` VALUES (2023, '收款单', 2006, 1, 'receipt', 'pet/finance/receipt/index', NULL, '', 1, 0, 'C', '0', '0', 'pet:receipt:list', 'money', 'admin', '2026-03-15 16:16:27', '', NULL, '收款单');
INSERT INTO `sys_menu` VALUES (2024, '付款单', 2006, 2, 'payment', 'pet/finance/payment/index', NULL, '', 1, 0, 'C', '0', '0', 'pet:payment:list', 'wallet', 'admin', '2026-03-15 16:16:27', '', NULL, '付款单');
INSERT INTO `sys_menu` VALUES (2025, '应收账款', 2006, 3, 'ar', 'pet/finance/ar/index', NULL, '', 1, 0, 'C', '0', '0', 'pet:ar:list', 'date', 'admin', '2026-03-15 16:16:27', '', NULL, '应收账款');
INSERT INTO `sys_menu` VALUES (2026, '应付账款', 2006, 4, 'ap', 'pet/finance/ap/index', NULL, '', 1, 0, 'C', '0', '0', 'pet:ap:list', 'date', 'admin', '2026-03-15 16:16:27', '', NULL, '应付账款');
INSERT INTO `sys_menu` VALUES (2027, '其他收入', 2006, 5, 'income', 'pet/finance/income/index', NULL, '', 1, 0, 'C', '0', '0', 'pet:income:list', 'education', 'admin', '2026-03-15 16:16:27', '', NULL, '其他收入');
INSERT INTO `sys_menu` VALUES (2028, '商品管理', 2007, 1, 'product', 'pet/base/product/index', NULL, '', 1, 0, 'C', '0', '0', 'pet:product:list', 'goods', 'admin', '2026-03-15 16:16:27', '', NULL, '商品管理');
INSERT INTO `sys_menu` VALUES (2029, '供应商管理', 2007, 2, 'supplier', 'pet/base/supplier/index', NULL, '', 1, 0, 'C', '0', '0', 'pet:supplier:list', 'peoples', 'admin', '2026-03-15 16:16:27', '', NULL, '供应商管理');
INSERT INTO `sys_menu` VALUES (2030, '仓库管理', 2007, 4, 'warehouse', 'pet/base/warehouse/index', NULL, '', 1, 0, 'C', '0', '0', 'pet:warehouse:list', 'home', 'admin', '2026-03-15 16:16:27', '', NULL, '仓库管理');
INSERT INTO `sys_menu` VALUES (2031, '客户跟进', 2002, 2, 'follow', 'pet/customer/follow/index', NULL, '', 1, 0, 'C', '0', '0', 'pet:customerFollow:list', 'notebook-2', 'admin', '2026-03-15 16:16:27', '', NULL, '客户跟进记录');
INSERT INTO `sys_menu` VALUES (2032, '客户查询', 2008, 1, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:customer:query', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2033, '客户新增', 2008, 2, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:customer:add', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2034, '客户修改', 2008, 3, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:customer:edit', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2035, '客户删除', 2008, 4, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:customer:remove', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2036, '客户导出', 2008, 5, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:customer:export', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2037, '客户导入', 2008, 6, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:customer:import', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2038, '客户跟进查询', 2031, 1, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:customerFollow:query', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2039, '客户跟进新增', 2031, 2, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:customerFollow:add', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2040, '客户跟进修改', 2031, 3, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:customerFollow:edit', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2041, '客户跟进删除', 2031, 4, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:customerFollow:remove', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2042, '客户跟进导出', 2031, 5, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:customerFollow:export', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2043, '销售订单查询', 2009, 1, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:saleOrder:query', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2044, '销售订单新增', 2009, 2, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:saleOrder:add', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2045, '销售订单修改', 2009, 3, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:saleOrder:edit', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2046, '销售订单删除', 2009, 4, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:saleOrder:remove', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2047, '销售订单提交', 2009, 5, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:saleOrder:submit', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2048, '销售订单审批', 2009, 6, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:saleOrder:approve', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2049, '销售订单出库', 2009, 7, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:saleOrder:outbound', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2050, '销售订单导出', 2009, 8, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:saleOrder:export', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2135, '销售订单驳回', 2009, 9, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:saleOrder:reject', '#', 'admin', '2026-03-20 21:10:00', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2051, '销售出库查询', 2010, 1, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:saleOutbound:query', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2052, '销售出库新增', 2010, 2, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:saleOutbound:add', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2053, '销售出库修改', 2010, 3, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:saleOutbound:edit', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2054, '销售出库删除', 2010, 4, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:saleOutbound:remove', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2055, '销售出库导出', 2010, 5, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:saleOutbound:export', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2056, '销售出库执行', 2010, 6, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:saleOutbound:outbound', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2057, '销售退货查询', 2011, 1, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:saleReturn:query', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2058, '销售退货新增', 2011, 2, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:saleReturn:add', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2059, '销售退货修改', 2011, 3, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:saleReturn:edit', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2060, '销售退货删除', 2011, 4, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:saleReturn:remove', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2061, '销售退货导出', 2011, 5, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:saleReturn:export', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2062, '销售退货审批', 2011, 6, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:saleReturn:approve', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2063, '销售退货入库', 2011, 7, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:saleReturn:inbound', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2064, '销售换货查询', 2012, 1, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:saleExchange:query', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2065, '销售换货新增', 2012, 2, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:saleExchange:add', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2066, '销售换货修改', 2012, 3, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:saleExchange:edit', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2067, '销售换货删除', 2012, 4, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:saleExchange:remove', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2068, '销售换货导出', 2012, 5, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:saleExchange:export', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2069, '销售换货审批', 2012, 6, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:saleExchange:approve', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2070, '销售换货驳回', 2012, 7, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:saleExchange:reject', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2071, '采购订单查询', 2014, 1, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:purchaseOrder:query', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2072, '采购订单新增', 2014, 2, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:purchaseOrder:add', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2073, '采购订单修改', 2014, 3, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:purchaseOrder:edit', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2074, '采购订单审批', 2014, 6, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:purchaseOrder:approve', '#', 'admin', '2026-03-15 16:16:27', 'admin', '2026-03-20 13:20:51', '');
INSERT INTO `sys_menu` VALUES (2075, '采购订单导出', 2014, 8, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:purchaseOrder:export', '#', 'admin', '2026-03-15 16:16:27', 'admin', '2026-03-20 13:21:09', '');
INSERT INTO `sys_menu` VALUES (2076, '采购入库查询', 2015, 1, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:purchaseReceipt:query', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2077, '采购入库新增', 2015, 2, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:purchaseReceipt:add', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2078, '采购入库执行', 2015, 3, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:purchaseReceipt:inbound', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2079, '采购退货查询', 2016, 1, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:purchaseReturn:query', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2080, '采购退货新增', 2016, 2, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:purchaseReturn:add', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2081, '采购退货修改', 2016, 3, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:purchaseReturn:edit', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2082, '采购退货删除', 2016, 4, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:purchaseReturn:remove', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2083, '采购退货导出', 2016, 5, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:purchaseReturn:export', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2084, '采购退货审批', 2016, 6, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:purchaseReturn:approve', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2085, '采购退货出库', 2016, 7, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:purchaseReturn:outbound', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2086, '库存台账查询', 2018, 1, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:stock:query', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2087, '库存台账导出', 2018, 2, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:stock:export', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2088, '库存流水查询', 2019, 1, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:stockTxn:query', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2089, '库存流水导出', 2019, 2, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:stockTxn:export', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2090, '调拨查询', 2020, 1, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:transfer:query', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2091, '调拨新增', 2020, 2, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:transfer:add', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2092, '调拨修改', 2020, 3, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:transfer:edit', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2093, '调拨删除', 2020, 4, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:transfer:remove', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2094, '调拨导出', 2020, 5, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:transfer:export', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2095, '调拨审批', 2020, 6, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:transfer:approve', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2096, '调拨调出', 2020, 7, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:transfer:outbound', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2097, '调拨调入', 2020, 8, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:transfer:inbound', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2098, '收款单查询', 2023, 1, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:receipt:query', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2099, '收款单新增', 2023, 2, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:receipt:add', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2100, '收款单核销', 2023, 3, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:receipt:settle', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2101, '付款单查询', 2024, 1, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:payment:query', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2102, '付款单新增', 2024, 2, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:payment:add', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2103, '付款单核销', 2024, 3, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:payment:settle', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2104, '其他收入查询', 2027, 1, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:income:query', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2105, '其他收入新增', 2027, 2, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:income:add', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2106, '其他收入修改', 2027, 3, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:income:edit', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2107, '其他收入删除', 2027, 4, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:income:remove', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2108, '其他收入导出', 2027, 5, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:income:export', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2109, '商品查询', 2028, 1, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:product:query', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2110, '商品新增', 2028, 2, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:product:add', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2111, '商品修改', 2028, 3, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:product:edit', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2112, '商品删除', 2028, 4, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:product:remove', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2113, '商品导入', 2028, 5, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:product:import', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2114, '商品导出', 2028, 6, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:product:export', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2115, '供应商查询', 2029, 1, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:supplier:query', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2116, '供应商新增', 2029, 2, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:supplier:add', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2117, '供应商修改', 2029, 3, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:supplier:edit', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2118, '供应商删除', 2029, 4, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:supplier:remove', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2119, '仓库查询', 2030, 1, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:warehouse:query', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2120, '仓库新增', 2030, 2, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:warehouse:add', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2121, '仓库修改', 2030, 3, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:warehouse:edit', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2122, '仓库删除', 2030, 4, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:warehouse:remove', '#', 'admin', '2026-03-15 16:16:27', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2123, '组织架构', 2007, 3, 'org', 'pet/base/org/index', NULL, '', 1, 0, 'C', '0', '0', 'pet:org:view', 'tree', 'admin', '2026-03-15 17:00:14', '', NULL, '组织架构（部门/岗位/职员）');
INSERT INTO `sys_menu` VALUES (2124, '采购订单提交', 2014, 5, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:purchaseOrder:submit', '#', 'admin', '2026-03-20 13:18:50', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2125, '采购订单删除', 2014, 4, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:purchaseOrder:delete', '#', 'admin', '2026-03-20 13:20:39', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2126, '采购订单出库', 2014, 7, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:purchaseOrder:outbound', '#', 'admin', '2026-03-20 13:21:51', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2127, '商品分类', 2007, 5, 'category', 'pet/base/category/index', NULL, '', 1, 0, 'C', '0', '0', 'pet:category:list', 'cascader', 'admin', '2026-03-20 15:45:09', 'admin', '2026-03-20 15:45:47', '');
INSERT INTO `sys_menu` VALUES (2128, '分类查询', 2127, 1, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:category:query', '#', 'admin', '2026-03-20 15:47:46', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2129, '分类新增', 2127, 2, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:category:add', '#', 'admin', '2026-03-20 15:48:43', 'admin', '2026-03-20 15:50:10', '');
INSERT INTO `sys_menu` VALUES (2130, '分类修改', 2127, 3, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:category:edit', '#', 'admin', '2026-03-20 15:49:10', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2131, '分类删除', 2127, 4, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:category:remove', '#', 'admin', '2026-03-20 15:49:44', 'admin', '2026-03-20 15:50:18', '');
INSERT INTO `sys_menu` VALUES (2132, '分类导入', 2127, 5, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:category:import', '#', 'admin', '2026-03-20 15:50:46', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2133, '分类导出', 2127, 6, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:category:export', '#', 'admin', '2026-03-20 15:51:16', '', NULL, '');
INSERT INTO `sys_menu` VALUES (2134, '客户详情', 2008, 7, '', NULL, NULL, '', 1, 0, 'F', '0', '0', 'pet:customer:detail', '#', 'admin', '2026-03-20 17:42:02', 'admin', '2026-03-20 19:01:44', '');

-- ----------------------------
-- Table structure for sys_notice
-- ----------------------------
DROP TABLE IF EXISTS `sys_notice`;
CREATE TABLE `sys_notice`  (
  `notice_id` int NOT NULL AUTO_INCREMENT COMMENT '公告ID',
  `notice_title` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '公告标题',
  `notice_type` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '公告类型（1通知 2公告）',
  `notice_content` longblob NULL COMMENT '公告内容',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '公告状态（0正常 1关闭）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`notice_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '通知公告表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_notice
-- ----------------------------
INSERT INTO `sys_notice` VALUES (1, '温馨提醒：2018-07-01 若依新版本发布啦', '2', 0xE696B0E78988E69CACE58685E5AEB9, '0', 'admin', '2026-03-15 16:16:26', '', NULL, '管理员');
INSERT INTO `sys_notice` VALUES (2, '维护通知：2018-07-01 若依系统凌晨维护', '1', 0xE7BBB4E68AA4E58685E5AEB9, '0', 'admin', '2026-03-15 16:16:26', '', NULL, '管理员');

-- ----------------------------
-- Table structure for sys_oper_log
-- ----------------------------
DROP TABLE IF EXISTS `sys_oper_log`;
CREATE TABLE `sys_oper_log`  (
  `oper_id` bigint NOT NULL AUTO_INCREMENT COMMENT '日志主键',
  `title` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '模块标题',
  `business_type` int NULL DEFAULT 0 COMMENT '业务类型（0其它 1新增 2修改 3删除）',
  `method` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '方法名称',
  `request_method` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '请求方式',
  `operator_type` int NULL DEFAULT 0 COMMENT '操作类别（0其它 1后台用户 2手机端用户）',
  `oper_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '操作人员',
  `dept_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '部门名称',
  `oper_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '请求URL',
  `oper_ip` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '主机地址',
  `oper_location` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '操作地点',
  `oper_param` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '请求参数',
  `json_result` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '返回参数',
  `status` int NULL DEFAULT 0 COMMENT '操作状态（0正常 1异常）',
  `error_msg` varchar(2000) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '错误消息',
  `oper_time` datetime NULL DEFAULT NULL COMMENT '操作时间',
  `cost_time` bigint NULL DEFAULT 0 COMMENT '消耗时间',
  PRIMARY KEY (`oper_id`) USING BTREE,
  INDEX `idx_sys_oper_log_bt`(`business_type` ASC) USING BTREE,
  INDEX `idx_sys_oper_log_s`(`status` ASC) USING BTREE,
  INDEX `idx_sys_oper_log_ot`(`oper_time` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 223 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '操作日志记录' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_oper_log
-- ----------------------------
INSERT INTO `sys_oper_log` VALUES (100, '用户管理', 1, 'com.ruoyi.web.controller.system.SysUserController.add()', 'POST', 1, 'admin', '研发部门', '/system/user', '127.0.0.1', '内网IP', '{\"admin\":false,\"createBy\":\"admin\",\"email\":\"test@pawnexus.com\",\"nickName\":\"自动化测试用户\",\"params\":{},\"phonenumber\":\"13800138000\",\"postIds\":[],\"roleIds\":[],\"sex\":\"0\",\"status\":\"0\",\"userId\":100,\"userName\":\"test_auto_001\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-16 11:23:47', 294);
INSERT INTO `sys_oper_log` VALUES (101, '商品分类', 1, 'com.ruoyi.web.controller.pet.PetProductCategoryController.add()', 'POST', 1, 'admin', '研发部门', '/pet/category', '127.0.0.1', '内网IP', '{\"ancestors\":\"0\",\"categoryId\":1,\"categoryName\":\"测试分类_自动化\",\"children\":[],\"createBy\":\"admin\",\"orderNum\":99,\"params\":{},\"parentId\":0,\"status\":\"0\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-16 11:24:52', 72);
INSERT INTO `sys_oper_log` VALUES (102, '仓库档案', 1, 'com.ruoyi.web.controller.pet.PetWarehouseController.add()', 'POST', 1, 'admin', '研发部门', '/pet/warehouse', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"params\":{},\"status\":\"0\",\"warehouseCode\":\"AUTO_001\",\"warehouseId\":1,\"warehouseName\":\"测试仓库_自动化\",\"warehouseType\":\"NORMAL\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-16 11:24:52', 48);
INSERT INTO `sys_oper_log` VALUES (103, '供应商档案', 1, 'com.ruoyi.web.controller.pet.PetSupplierController.add()', 'POST', 1, 'admin', '研发部门', '/pet/supplier', '127.0.0.1', '内网IP', '{\"contactName\":\"张三\",\"contactPhone\":\"13800138000\",\"createBy\":\"admin\",\"creditLimit\":0,\"params\":{},\"status\":\"0\",\"supplierCode\":\"SUP_AUTO_001\",\"supplierId\":1,\"supplierName\":\"测试供应商_自动化\",\"supplierType\":\"NORMAL\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-16 11:24:52', 68);
INSERT INTO `sys_oper_log` VALUES (104, '客户档案', 1, 'com.ruoyi.web.controller.pet.PetCustomerController.add()', 'POST', 1, 'admin', '研发部门', '/pet/customer', '127.0.0.1', '内网IP', '{\"contactName\":\"王五\",\"contactPhone\":\"13800138002\",\"createBy\":\"admin\",\"creditLimit\":0,\"customerCode\":\"CUS_AUTO_001\",\"customerId\":1,\"customerName\":\"测试客户_自动化\",\"customerType\":\"NORMAL\",\"params\":{},\"status\":\"0\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-16 11:24:52', 59);
INSERT INTO `sys_oper_log` VALUES (105, '商品档案', 1, 'com.ruoyi.web.controller.pet.PetProductController.add()', 'POST', 1, 'admin', '研发部门', '/pet/product', '127.0.0.1', '内网IP', '{\"costPrice\":0,\"createBy\":\"admin\",\"params\":{},\"productCode\":\"PRD_AUTO_001\",\"productId\":1,\"productName\":\"测试商品_自动化\",\"retailPrice\":0,\"status\":\"0\",\"unit\":\"只\",\"wholesalePrice\":0} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-16 11:24:52', 69);
INSERT INTO `sys_oper_log` VALUES (106, '商品分类', 1, 'com.ruoyi.web.controller.pet.PetProductCategoryController.add()', 'POST', 1, 'admin', '研发部门', '/pet/category', '127.0.0.1', '内网IP', '{\"ancestors\":\"0\",\"categoryId\":2,\"categoryName\":\"AUTO_猫粮分类\",\"children\":[],\"createBy\":\"admin\",\"orderNum\":99,\"params\":{},\"parentId\":0,\"status\":\"0\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-16 11:26:16', 47);
INSERT INTO `sys_oper_log` VALUES (107, '商品分类', 1, 'com.ruoyi.web.controller.pet.PetProductCategoryController.add()', 'POST', 1, 'admin', '研发部门', '/pet/category', '127.0.0.1', '内网IP', '{\"categoryName\":\"AUTO_猫粮分类\",\"children\":[],\"orderNum\":99,\"params\":{},\"status\":\"0\"} ', '{\"msg\":\"新增分类失败，同级分类名称已存在\",\"code\":500}', 0, NULL, '2026-03-16 11:26:29', 12);
INSERT INTO `sys_oper_log` VALUES (108, '仓库档案', 1, 'com.ruoyi.web.controller.pet.PetWarehouseController.add()', 'POST', 1, 'admin', '研发部门', '/pet/warehouse', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"params\":{},\"status\":\"0\",\"warehouseCode\":\"AUTO_WH001\",\"warehouseId\":2,\"warehouseName\":\"AUTO_测试仓库\",\"warehouseType\":\"NORMAL\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-16 11:26:29', 23);
INSERT INTO `sys_oper_log` VALUES (109, '仓库档案', 2, 'com.ruoyi.web.controller.pet.PetWarehouseController.edit()', 'PUT', 1, 'admin', '研发部门', '/pet/warehouse', '127.0.0.1', '内网IP', '{\"params\":{},\"status\":\"0\",\"updateBy\":\"admin\",\"warehouseCode\":\"AUTO_WH001\",\"warehouseId\":2,\"warehouseName\":\"AUTO_测试仓库(已修改)\",\"warehouseType\":\"NORMAL\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-16 11:26:29', 14);
INSERT INTO `sys_oper_log` VALUES (110, '仓库档案', 3, 'com.ruoyi.web.controller.pet.PetWarehouseController.remove()', 'DELETE', 1, 'admin', '研发部门', '/pet/warehouse/2', '127.0.0.1', '内网IP', '[2] ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-16 11:26:29', 14);
INSERT INTO `sys_oper_log` VALUES (111, '供应商档案', 1, 'com.ruoyi.web.controller.pet.PetSupplierController.add()', 'POST', 1, 'admin', '研发部门', '/pet/supplier', '127.0.0.1', '内网IP', '{\"contactName\":\"张三\",\"contactPhone\":\"13900000001\",\"createBy\":\"admin\",\"creditLimit\":0,\"params\":{},\"status\":\"0\",\"supplierCode\":\"AUTO_SUP001\",\"supplierId\":2,\"supplierName\":\"AUTO_宠物食品有限公司\",\"supplierType\":\"NORMAL\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-16 11:26:29', 19);
INSERT INTO `sys_oper_log` VALUES (112, '供应商档案', 2, 'com.ruoyi.web.controller.pet.PetSupplierController.edit()', 'PUT', 1, 'admin', '研发部门', '/pet/supplier', '127.0.0.1', '内网IP', '{\"contactName\":\"李四\",\"contactPhone\":\"13900000002\",\"creditLimit\":0,\"params\":{},\"status\":\"0\",\"supplierCode\":\"AUTO_SUP001\",\"supplierId\":2,\"supplierName\":\"AUTO_宠物食品(已修改)\",\"supplierType\":\"NORMAL\",\"updateBy\":\"admin\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-16 11:26:29', 27);
INSERT INTO `sys_oper_log` VALUES (113, '供应商档案', 3, 'com.ruoyi.web.controller.pet.PetSupplierController.remove()', 'DELETE', 1, 'admin', '研发部门', '/pet/supplier/2', '127.0.0.1', '内网IP', '[2] ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-16 11:26:29', 18);
INSERT INTO `sys_oper_log` VALUES (114, '客户档案', 1, 'com.ruoyi.web.controller.pet.PetCustomerController.add()', 'POST', 1, 'admin', '研发部门', '/pet/customer', '127.0.0.1', '内网IP', '{\"contactName\":\"王五\",\"contactPhone\":\"13900000003\",\"createBy\":\"admin\",\"creditLimit\":0,\"customerCode\":\"AUTO_CUS001\",\"customerId\":2,\"customerName\":\"AUTO_测试宠物店\",\"customerType\":\"NORMAL\",\"params\":{},\"status\":\"0\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-16 11:26:29', 20);
INSERT INTO `sys_oper_log` VALUES (115, '客户档案', 2, 'com.ruoyi.web.controller.pet.PetCustomerController.edit()', 'PUT', 1, 'admin', '研发部门', '/pet/customer', '127.0.0.1', '内网IP', '{\"contactName\":\"赵六\",\"contactPhone\":\"13900000004\",\"creditLimit\":0,\"customerCode\":\"AUTO_CUS001\",\"customerId\":2,\"customerName\":\"AUTO_测试宠物店(已修改)\",\"customerType\":\"NORMAL\",\"params\":{},\"status\":\"0\",\"updateBy\":\"admin\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-16 11:26:29', 17);
INSERT INTO `sys_oper_log` VALUES (116, '客户档案', 3, 'com.ruoyi.web.controller.pet.PetCustomerController.remove()', 'DELETE', 1, 'admin', '研发部门', '/pet/customer/2', '127.0.0.1', '内网IP', '[2] ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-16 11:26:29', 17);
INSERT INTO `sys_oper_log` VALUES (117, '商品档案', 1, 'com.ruoyi.web.controller.pet.PetProductController.add()', 'POST', 1, 'admin', '研发部门', '/pet/product', '127.0.0.1', '内网IP', '{\"costPrice\":0,\"createBy\":\"admin\",\"params\":{},\"productCode\":\"AUTO_PRD001\",\"productId\":2,\"productName\":\"AUTO_皇家猫粮2kg\",\"retailPrice\":0,\"status\":\"0\",\"unit\":\"袋\",\"wholesalePrice\":0} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-16 11:26:29', 21);
INSERT INTO `sys_oper_log` VALUES (118, '商品档案', 2, 'com.ruoyi.web.controller.pet.PetProductController.edit()', 'PUT', 1, 'admin', '研发部门', '/pet/product', '127.0.0.1', '内网IP', '{\"costPrice\":0,\"params\":{},\"productCode\":\"AUTO_PRD001\",\"productId\":2,\"productName\":\"AUTO_皇家猫粮2kg(已修改)\",\"retailPrice\":0,\"status\":\"0\",\"unit\":\"袋\",\"updateBy\":\"admin\",\"wholesalePrice\":0} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-16 11:26:29', 21);
INSERT INTO `sys_oper_log` VALUES (119, '商品档案', 3, 'com.ruoyi.web.controller.pet.PetProductController.remove()', 'DELETE', 1, 'admin', '研发部门', '/pet/product/2', '127.0.0.1', '内网IP', '[2] ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-16 11:26:29', 13);
INSERT INTO `sys_oper_log` VALUES (120, '采购订单', 1, 'com.ruoyi.web.controller.pet.PetPurchaseOrderController.add()', 'POST', 1, 'admin', '研发部门', '/pet/purchaseOrder', '127.0.0.1', '内网IP', '{\"approvalStatus\":\"draft\",\"createBy\":\"admin\",\"itemList\":[{\"lineAmount\":2.00,\"lineNo\":1,\"orderId\":1,\"params\":{},\"productCode\":\"PRD_AUTO_001\",\"productId\":1,\"productName\":\"测试商品_自动化\",\"qty\":1,\"receivedQty\":0.000,\"returnedQty\":0.000,\"taxAmount\":1.00,\"taxRate\":0.00,\"unit\":\"只\",\"unitPrice\":1.00}],\"orderDate\":\"2026-03-20\",\"orderId\":1,\"orderNo\":\"PO202603201311403AC6\",\"paidAmount\":2.00,\"params\":{},\"purchaserId\":1,\"purchaserName\":\"若依\",\"receiptStatus\":\"pending\",\"status\":\"draft\",\"supplierId\":1,\"supplierName\":\"测试供应商_自动化\",\"totalAmount\":2.00,\"totalQty\":1.000,\"warehouseId\":1,\"warehouseName\":\"测试仓库_自动化\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 13:11:40', 152);
INSERT INTO `sys_oper_log` VALUES (121, '采购订单', 2, 'com.ruoyi.web.controller.pet.PetPurchaseOrderController.submit()', 'POST', 1, 'admin', '研发部门', '/pet/purchaseOrder/submit/1', '127.0.0.1', '内网IP', '1 ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 13:12:07', 58);
INSERT INTO `sys_oper_log` VALUES (122, '采购订单', 2, 'com.ruoyi.web.controller.pet.PetPurchaseOrderController.approve()', 'POST', 1, 'admin', '研发部门', '/pet/purchaseOrder/approve/1', '127.0.0.1', '内网IP', '1 ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 13:13:26', 47);
INSERT INTO `sys_oper_log` VALUES (123, '采购入库单', 1, 'com.ruoyi.web.controller.pet.PetPurchaseReceiptController.add()', 'POST', 1, 'admin', '研发部门', '/pet/purchaseReceipt', '127.0.0.1', '内网IP', '{\"apAmount\":1.00,\"createBy\":\"admin\",\"itemList\":[{\"lineAmount\":1.00,\"lineNo\":1,\"params\":{},\"productCode\":\"PRD_AUTO_001\",\"productId\":1,\"productName\":\"测试商品_自动化\",\"purchaseOrderItemId\":1,\"qty\":1.000,\"receiptId\":1,\"unit\":\"只\",\"unitPrice\":1.00}],\"operatorId\":1,\"operatorName\":\"若依\",\"params\":{},\"purchaseOrderId\":1,\"purchaseOrderNo\":\"PO202603201311403AC6\",\"receiptDate\":\"2026-03-20\",\"receiptId\":1,\"receiptNo\":\"PR20260320131340E222\",\"status\":\"draft\",\"supplierId\":1,\"supplierName\":\"测试供应商_自动化\",\"totalAmount\":1.00,\"totalQty\":1.000,\"warehouseId\":1,\"warehouseName\":\"测试仓库_自动化\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 13:13:40', 86);
INSERT INTO `sys_oper_log` VALUES (124, '采购入库单', 2, 'com.ruoyi.web.controller.pet.PetPurchaseReceiptController.inbound()', 'POST', 1, 'admin', '研发部门', '/pet/purchaseReceipt/inbound/1', '127.0.0.1', '内网IP', '1 ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 13:13:45', 148);
INSERT INTO `sys_oper_log` VALUES (125, '用户管理', 2, 'com.ruoyi.web.controller.system.SysUserController.resetPwd()', 'PUT', 1, 'admin', '研发部门', '/system/user/resetPwd', '127.0.0.1', '内网IP', '{\"admin\":false,\"params\":{},\"updateBy\":\"admin\",\"userId\":2} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 13:14:26', 166);
INSERT INTO `sys_oper_log` VALUES (126, '角色管理', 2, 'com.ruoyi.web.controller.system.SysRoleController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/role', '127.0.0.1', '内网IP', '{\"admin\":false,\"createTime\":\"2026-03-15 16:16:26\",\"dataScope\":\"2\",\"delFlag\":\"0\",\"deptCheckStrictly\":true,\"flag\":false,\"menuCheckStrictly\":true,\"menuIds\":[2000,2004,2014,2071,2072,2073,2074,2075,2015,2076,2077,2078,2016,2079,2080,2081,2082,2083,2084,2085,2017],\"params\":{},\"remark\":\"普通角色\",\"roleId\":2,\"roleKey\":\"common\",\"roleName\":\"普通角色\",\"roleSort\":2,\"status\":\"0\",\"updateBy\":\"admin\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 13:14:40', 65);
INSERT INTO `sys_oper_log` VALUES (127, '角色管理', 2, 'com.ruoyi.web.controller.system.SysRoleController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/role', '127.0.0.1', '内网IP', '{\"admin\":false,\"createTime\":\"2026-03-15 16:16:26\",\"dataScope\":\"2\",\"delFlag\":\"0\",\"deptCheckStrictly\":true,\"flag\":false,\"menuCheckStrictly\":true,\"menuIds\":[2000,2004,2014,2071,2072,2073,2074,2075,2015,2076,2077,2078,2016,2079,2080,2081,2082,2083,2084,2085,2017,2005,2018,2086,2087,2019,2088,2089,2020,2090,2091,2092,2093,2094,2095,2096,2097,2021,2022],\"params\":{},\"remark\":\"普通角色\",\"roleId\":2,\"roleKey\":\"common\",\"roleName\":\"普通角色\",\"roleSort\":2,\"status\":\"0\",\"updateBy\":\"admin\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 13:14:51', 56);
INSERT INTO `sys_oper_log` VALUES (128, '角色管理', 2, 'com.ruoyi.web.controller.system.SysRoleController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/role', '127.0.0.1', '内网IP', '{\"admin\":false,\"createTime\":\"2026-03-15 16:16:26\",\"dataScope\":\"2\",\"delFlag\":\"0\",\"deptCheckStrictly\":true,\"flag\":false,\"menuCheckStrictly\":true,\"menuIds\":[2000,2001,2002,2008,2032,2033,2034,2035,2036,2037,2031,2038,2039,2040,2041,2042,2003,2009,2043,2044,2045,2046,2047,2048,2049,2050,2010,2051,2052,2053,2054,2055,2056,2011,2057,2058,2059,2060,2061,2062,2063,2012,2064,2065,2066,2067,2068,2069,2070,2013,2004,2014,2071,2072,2073,2074,2075,2015,2076,2077,2078,2016,2079,2080,2081,2082,2083,2084,2085,2017,2005,2018,2086,2087,2019,2088,2089,2020,2090,2091,2092,2093,2094,2095,2096,2097,2021,2022,2006,2023,2098,2099,2100,2024,2101,2102,2103,2025,2026,2027,2104,2105,2106,2107,2108,2007,2028,2109,2110,2111,2112,2113,2114,2029,2115,2116,2117,2118,2123,2030,2119,2120,2121,2122],\"params\":{},\"remark\":\"普通角色\",\"roleId\":2,\"roleKey\":\"common\",\"roleName\":\"普通角色\",\"roleSort\":2,\"status\":\"0\",\"updateBy\":\"admin\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 13:15:58', 61);
INSERT INTO `sys_oper_log` VALUES (129, '采购订单', 1, 'com.ruoyi.web.controller.pet.PetPurchaseOrderController.add()', 'POST', 1, 'ry', '测试部门', '/pet/purchaseOrder', '127.0.0.1', '内网IP', '{\"approvalStatus\":\"draft\",\"createBy\":\"ry\",\"itemList\":[{\"lineAmount\":6.00,\"lineNo\":1,\"orderId\":2,\"params\":{},\"productCode\":\"PRD_AUTO_001\",\"productId\":1,\"productName\":\"测试商品_自动化\",\"qty\":2,\"receivedQty\":0.000,\"returnedQty\":0.000,\"taxAmount\":2.00,\"taxRate\":0.00,\"unit\":\"只\",\"unitPrice\":2.00}],\"orderDate\":\"2026-03-20\",\"orderId\":2,\"orderNo\":\"PO20260320131627BA35\",\"paidAmount\":6.00,\"params\":{},\"purchaserId\":2,\"purchaserName\":\"若依\",\"receiptStatus\":\"pending\",\"status\":\"draft\",\"supplierId\":1,\"supplierName\":\"测试供应商_自动化\",\"totalAmount\":6.00,\"totalQty\":2.000,\"warehouseId\":1,\"warehouseName\":\"测试仓库_自动化\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 13:16:27', 62);
INSERT INTO `sys_oper_log` VALUES (130, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"采购订单提交\",\"menuType\":\"F\",\"orderNum\":5,\"params\":{},\"parentId\":2014,\"perms\":\"pet:purchaseOrder:submit\",\"status\":\"0\",\"visible\":\"0\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 13:18:50', 67);
INSERT INTO `sys_oper_log` VALUES (131, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"采购订单删除\",\"menuType\":\"F\",\"orderNum\":4,\"params\":{},\"parentId\":2014,\"perms\":\"pet:purchaseOrder:delete\",\"status\":\"0\",\"visible\":\"0\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 13:20:39', 73);
INSERT INTO `sys_oper_log` VALUES (132, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createTime\":\"2026-03-15 16:16:27\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2074,\"menuName\":\"采购订单审批\",\"menuType\":\"F\",\"orderNum\":6,\"params\":{},\"parentId\":2014,\"path\":\"\",\"perms\":\"pet:purchaseOrder:approve\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 13:20:51', 44);
INSERT INTO `sys_oper_log` VALUES (133, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createTime\":\"2026-03-15 16:16:27\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2075,\"menuName\":\"采购订单导出\",\"menuType\":\"F\",\"orderNum\":8,\"params\":{},\"parentId\":2014,\"path\":\"\",\"perms\":\"pet:purchaseOrder:export\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 13:21:09', 48);
INSERT INTO `sys_oper_log` VALUES (134, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"采购订单出库\",\"menuType\":\"F\",\"orderNum\":7,\"params\":{},\"parentId\":2014,\"perms\":\"pet:purchaseOrder:outbound\",\"status\":\"0\",\"visible\":\"0\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 13:21:51', 30);
INSERT INTO `sys_oper_log` VALUES (135, '角色管理', 2, 'com.ruoyi.web.controller.system.SysRoleController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/role', '127.0.0.1', '内网IP', '{\"admin\":false,\"createTime\":\"2026-03-15 16:16:26\",\"dataScope\":\"2\",\"delFlag\":\"0\",\"deptCheckStrictly\":true,\"flag\":false,\"menuCheckStrictly\":true,\"menuIds\":[2000,2001,2002,2008,2032,2033,2034,2035,2036,2037,2031,2038,2039,2040,2041,2042,2003,2009,2043,2044,2045,2046,2047,2048,2049,2050,2010,2051,2052,2053,2054,2055,2056,2011,2057,2058,2059,2060,2061,2062,2063,2012,2064,2065,2066,2067,2068,2069,2070,2013,2004,2014,2071,2072,2073,2125,2124,2074,2126,2075,2015,2076,2077,2078,2016,2079,2080,2081,2082,2083,2084,2085,2017,2005,2018,2086,2087,2019,2088,2089,2020,2090,2091,2092,2093,2094,2095,2096,2097,2021,2022,2006,2023,2098,2099,2100,2024,2101,2102,2103,2025,2026,2027,2104,2105,2106,2107,2108,2007,2028,2109,2110,2111,2112,2113,2114,2029,2115,2116,2117,2118,2123,2030,2119,2120,2121,2122],\"params\":{},\"remark\":\"普通角色\",\"roleId\":2,\"roleKey\":\"common\",\"roleName\":\"普通角色\",\"roleSort\":2,\"status\":\"0\",\"updateBy\":\"admin\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 13:22:31', 51);
INSERT INTO `sys_oper_log` VALUES (136, '采购订单', 2, 'com.ruoyi.web.controller.pet.PetPurchaseOrderController.submit()', 'POST', 1, 'ry', '测试部门', '/pet/purchaseOrder/submit/2', '127.0.0.1', '内网IP', '2 ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 13:22:38', 48);
INSERT INTO `sys_oper_log` VALUES (137, '采购订单', 2, 'com.ruoyi.web.controller.pet.PetPurchaseOrderController.approve()', 'POST', 1, 'ry', '测试部门', '/pet/purchaseOrder/approve/2', '127.0.0.1', '内网IP', '2 ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 13:22:40', 40);
INSERT INTO `sys_oper_log` VALUES (138, '采购入库单', 1, 'com.ruoyi.web.controller.pet.PetPurchaseReceiptController.add()', 'POST', 1, 'ry', '测试部门', '/pet/purchaseReceipt', '127.0.0.1', '内网IP', '{\"apAmount\":4.00,\"createBy\":\"ry\",\"itemList\":[{\"lineAmount\":4.00,\"lineNo\":1,\"params\":{},\"productCode\":\"PRD_AUTO_001\",\"productId\":1,\"productName\":\"测试商品_自动化\",\"purchaseOrderItemId\":2,\"qty\":2.000,\"receiptId\":2,\"unit\":\"只\",\"unitPrice\":2.00}],\"operatorId\":2,\"operatorName\":\"若依\",\"params\":{},\"purchaseOrderId\":2,\"purchaseOrderNo\":\"PO20260320131627BA35\",\"receiptDate\":\"2026-03-20\",\"receiptId\":2,\"receiptNo\":\"PR2026032013224556CA\",\"status\":\"draft\",\"supplierId\":1,\"supplierName\":\"测试供应商_自动化\",\"totalAmount\":4.00,\"totalQty\":2.000,\"warehouseId\":1,\"warehouseName\":\"测试仓库_自动化\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 13:22:45', 44);
INSERT INTO `sys_oper_log` VALUES (139, '采购入库单', 2, 'com.ruoyi.web.controller.pet.PetPurchaseReceiptController.inbound()', 'POST', 1, 'ry', '测试部门', '/pet/purchaseReceipt/inbound/2', '127.0.0.1', '内网IP', '2 ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 13:22:49', 81);
INSERT INTO `sys_oper_log` VALUES (140, '客户档案', 1, 'com.ruoyi.web.controller.pet.PetCustomerController.add()', 'POST', 1, 'ry', '测试部门', '/pet/customer', '127.0.0.1', '内网IP', '{\"address\":\"详细地址\",\"city\":\"市\",\"contactName\":\"测试联系人2\",\"contactPhone\":\"ascasfsdvgbfdb\",\"createBy\":\"ry\",\"creditLimit\":0,\"customerCode\":\"CUS_AUTO_02\",\"customerId\":3,\"customerName\":\"测试客户2\",\"customerType\":\"NORMAL\",\"district\":\"区\",\"params\":{},\"province\":\"省\",\"remark\":\"备注\",\"salespersonName\":\"测试业务员2\",\"status\":\"0\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 13:26:24', 54);
INSERT INTO `sys_oper_log` VALUES (141, '客户跟进', 1, 'com.ruoyi.web.controller.pet.PetCustomerFollowController.add()', 'POST', 1, 'admin', '研发部门', '/pet/customer/follow', '127.0.0.1', '内网IP', '{\"content\":\"跟进内容\",\"createBy\":\"admin\",\"customerId\":3,\"customerName\":\"测试客户2\",\"followDate\":\"2026-03-20 13:32:37\",\"followId\":1,\"followType\":\"PHONE\",\"nextFollowTime\":\"2026-03-20 13:32:41\",\"ownerName\":\"测试跟进人\",\"params\":{},\"remark\":\"备注\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 13:32:54', 48);
INSERT INTO `sys_oper_log` VALUES (142, '销售订单', 1, 'com.ruoyi.web.controller.pet.PetSaleOrderController.add()', 'POST', 1, 'admin', '研发部门', '/pet/saleOrder', '127.0.0.1', '内网IP', '{\"approvalStatus\":\"draft\",\"createBy\":\"admin\",\"customerId\":3,\"customerName\":\"测试客户2\",\"discountAmount\":0.00,\"itemList\":[{\"discountAmount\":0.00,\"lineAmount\":2.00,\"lineNo\":1,\"orderId\":1,\"params\":{},\"productCode\":\"PRD_AUTO_001\",\"productId\":1,\"productName\":\"测试商品_自动化\",\"qty\":1,\"returnedQty\":0.000,\"shippedQty\":0.000,\"taxAmount\":1.00,\"taxRate\":0.00,\"unit\":\"只\",\"unitPrice\":1.00}],\"orderDate\":\"2026-03-20\",\"orderId\":1,\"orderNo\":\"SO202603201335448198\",\"outboundStatus\":\"pending\",\"paidAmount\":0.00,\"params\":{},\"receivableAmount\":2.00,\"remark\":\"备注\",\"salespersonId\":1,\"salespersonName\":\"若依\",\"status\":\"draft\",\"totalAmount\":2.00,\"totalQty\":1.000,\"warehouseId\":1,\"warehouseName\":\"测试仓库_自动化\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 13:35:44', 94);
INSERT INTO `sys_oper_log` VALUES (143, '销售订单', 2, 'com.ruoyi.web.controller.pet.PetSaleOrderController.submit()', 'POST', 1, 'admin', '研发部门', '/pet/saleOrder/submit/1', '127.0.0.1', '内网IP', '1 ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 13:35:48', 54);
INSERT INTO `sys_oper_log` VALUES (144, '销售订单', 2, 'com.ruoyi.web.controller.pet.PetSaleOrderController.reject()', 'POST', 1, 'admin', '研发部门', '/pet/saleOrder/reject/1', '127.0.0.1', '内网IP', '1 ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 13:37:40', 50);
INSERT INTO `sys_oper_log` VALUES (145, '仓库档案', 1, 'com.ruoyi.web.controller.pet.PetWarehouseController.add()', 'POST', 1, 'admin', '研发部门', '/pet/warehouse', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"params\":{},\"status\":\"0\",\"warehouseCode\":\"100\",\"warehouseId\":3,\"warehouseName\":\"调入\",\"warehouseType\":\"NORMAL\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 15:25:09', 163);
INSERT INTO `sys_oper_log` VALUES (146, '仓库档案', 1, 'com.ruoyi.web.controller.pet.PetWarehouseController.add()', 'POST', 1, 'admin', '研发部门', '/pet/warehouse', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"params\":{},\"status\":\"0\",\"warehouseCode\":\"101\",\"warehouseId\":4,\"warehouseName\":\"调出\",\"warehouseType\":\"NORMAL\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 15:25:16', 140);
INSERT INTO `sys_oper_log` VALUES (147, '商品档案', 1, 'com.ruoyi.web.controller.pet.PetProductController.add()', 'POST', 1, 'admin', '研发部门', '/pet/product', '127.0.0.1', '内网IP', '{\"categoryId\":1,\"categoryName\":\"测试分类_自动化\",\"costPrice\":0,\"createBy\":\"admin\",\"params\":{},\"productCode\":\"100\",\"productId\":3,\"productName\":\"河马肉\",\"retailPrice\":0,\"status\":\"0\",\"wholesalePrice\":0} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 15:26:01', 211);
INSERT INTO `sys_oper_log` VALUES (148, '供应商档案', 1, 'com.ruoyi.web.controller.pet.PetSupplierController.add()', 'POST', 1, 'admin', '研发部门', '/pet/supplier', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"creditLimit\":0,\"params\":{},\"status\":\"0\",\"supplierCode\":\"100\",\"supplierId\":3,\"supplierName\":\"河马生鲜\",\"supplierType\":\"NORMAL\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 15:26:25', 141);
INSERT INTO `sys_oper_log` VALUES (149, '采购订单', 1, 'com.ruoyi.web.controller.pet.PetPurchaseOrderController.add()', 'POST', 1, 'admin', '研发部门', '/pet/purchaseOrder', '127.0.0.1', '内网IP', '{\"approvalStatus\":\"draft\",\"createBy\":\"admin\",\"itemList\":[{\"lineAmount\":0.00,\"lineNo\":1,\"orderId\":3,\"params\":{},\"productCode\":\"100\",\"productId\":3,\"productName\":\"河马肉\",\"qty\":1000,\"receivedQty\":0.000,\"returnedQty\":0.000,\"taxAmount\":0.00,\"taxRate\":0.00,\"unitPrice\":0.00}],\"orderDate\":\"2026-03-20\",\"orderId\":3,\"orderNo\":\"PO20260320152649990D\",\"paidAmount\":0.00,\"params\":{},\"purchaserId\":1,\"purchaserName\":\"若依\",\"receiptStatus\":\"pending\",\"status\":\"draft\",\"supplierId\":3,\"supplierName\":\"河马生鲜\",\"totalAmount\":0.00,\"totalQty\":1000.000,\"warehouseId\":3,\"warehouseName\":\"调入\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 15:26:51', 538);
INSERT INTO `sys_oper_log` VALUES (150, '采购订单', 2, 'com.ruoyi.web.controller.pet.PetPurchaseOrderController.submit()', 'POST', 1, 'admin', '研发部门', '/pet/purchaseOrder/submit/3', '127.0.0.1', '内网IP', '3 ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 15:26:56', 358);
INSERT INTO `sys_oper_log` VALUES (151, '采购订单', 2, 'com.ruoyi.web.controller.pet.PetPurchaseOrderController.approve()', 'POST', 1, 'admin', '研发部门', '/pet/purchaseOrder/approve/3', '127.0.0.1', '内网IP', '3 ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 15:26:59', 266);
INSERT INTO `sys_oper_log` VALUES (152, '采购入库单', 1, 'com.ruoyi.web.controller.pet.PetPurchaseReceiptController.add()', 'POST', 1, 'admin', '研发部门', '/pet/purchaseReceipt', '127.0.0.1', '内网IP', '{\"apAmount\":0.00,\"createBy\":\"admin\",\"itemList\":[{\"lineAmount\":0.00,\"lineNo\":1,\"params\":{},\"productCode\":\"100\",\"productId\":3,\"productName\":\"河马肉\",\"purchaseOrderItemId\":3,\"qty\":1000.000,\"receiptId\":3,\"unitPrice\":0.00}],\"operatorId\":1,\"operatorName\":\"若依\",\"params\":{},\"purchaseOrderId\":3,\"purchaseOrderNo\":\"PO20260320152649990D\",\"receiptDate\":\"2026-03-20\",\"receiptId\":3,\"receiptNo\":\"PR202603201527107795\",\"status\":\"draft\",\"supplierId\":3,\"supplierName\":\"河马生鲜\",\"totalAmount\":0.00,\"totalQty\":1000.000,\"warehouseId\":3,\"warehouseName\":\"调入\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 15:27:12', 402);
INSERT INTO `sys_oper_log` VALUES (153, '库存调拨单', 1, 'com.ruoyi.web.controller.pet.PetTransferOrderController.add()', 'POST', 1, 'admin', '研发部门', '/pet/transfer', '127.0.0.1', '内网IP', '{\"approvalStatus\":\"draft\",\"createBy\":\"admin\",\"inWarehouseId\":4,\"inWarehouseName\":\"调出\",\"itemList\":[{\"lineAmount\":5.01,\"lineNo\":1,\"params\":{},\"productCode\":\"PRD_AUTO_001\",\"productId\":1,\"productName\":\"测试商品_自动化\",\"qty\":3.000,\"transferId\":1,\"unit\":\"只\",\"unitPrice\":1.67}],\"outWarehouseId\":1,\"outWarehouseName\":\"测试仓库_自动化\",\"params\":{},\"status\":\"draft\",\"totalAmount\":5.01,\"totalQty\":3.000,\"transferDate\":\"2026-03-20\",\"transferId\":1,\"transferNo\":\"TO202603201527477CF4\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 15:27:49', 818);
INSERT INTO `sys_oper_log` VALUES (154, '采购入库单', 2, 'com.ruoyi.web.controller.pet.PetPurchaseReceiptController.inbound()', 'POST', 1, 'admin', '研发部门', '/pet/purchaseReceipt/inbound/3', '127.0.0.1', '内网IP', '3 ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 15:28:06', 905);
INSERT INTO `sys_oper_log` VALUES (155, '库存调拨单', 2, 'com.ruoyi.web.controller.pet.PetTransferOrderController.approve()', 'POST', 1, 'admin', '研发部门', '/pet/transfer/approve/1', '127.0.0.1', '内网IP', '1 ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 15:28:21', 1064);
INSERT INTO `sys_oper_log` VALUES (156, '库存调拨单', 2, 'com.ruoyi.web.controller.pet.PetTransferOrderController.outbound()', 'POST', 1, 'admin', '研发部门', '/pet/transfer/outbound/1', '127.0.0.1', '内网IP', '1 ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 15:28:25', 994);
INSERT INTO `sys_oper_log` VALUES (157, '库存调拨单', 2, 'com.ruoyi.web.controller.pet.PetTransferOrderController.inbound()', 'POST', 1, 'admin', '研发部门', '/pet/transfer/inbound/1', '127.0.0.1', '内网IP', '1 ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 15:28:32', 554);
INSERT INTO `sys_oper_log` VALUES (158, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"/\",\"createBy\":\"admin\",\"icon\":\"cascader\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"商品分类\",\"menuType\":\"C\",\"orderNum\":5,\"params\":{},\"parentId\":2007,\"path\":\"category\",\"status\":\"0\",\"visible\":\"0\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 15:45:09', 519);
INSERT INTO `sys_oper_log` VALUES (159, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"pet/base/category/index\",\"createTime\":\"2026-03-20 15:45:09\",\"icon\":\"cascader\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2127,\"menuName\":\"商品分类\",\"menuType\":\"C\",\"orderNum\":5,\"params\":{},\"parentId\":2007,\"path\":\"category\",\"perms\":\"\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 15:45:28', 451);
INSERT INTO `sys_oper_log` VALUES (160, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"pet/base/category/index\",\"createTime\":\"2026-03-20 15:45:09\",\"icon\":\"cascader\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2127,\"menuName\":\"商品分类\",\"menuType\":\"C\",\"orderNum\":5,\"params\":{},\"parentId\":2007,\"path\":\"category\",\"perms\":\"pet:category:list\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 15:45:40', 180);
INSERT INTO `sys_oper_log` VALUES (161, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"component\":\"pet/base/category/index\",\"createTime\":\"2026-03-20 15:45:09\",\"icon\":\"cascader\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2127,\"menuName\":\"商品分类\",\"menuType\":\"C\",\"orderNum\":5,\"params\":{},\"parentId\":2007,\"path\":\"category\",\"perms\":\"pet:category:list\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 15:45:47', 166);
INSERT INTO `sys_oper_log` VALUES (162, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"分类查询\",\"menuType\":\"F\",\"orderNum\":1,\"params\":{},\"parentId\":2127,\"perms\":\"pet:category:query\",\"status\":\"0\",\"visible\":\"0\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 15:47:46', 179);
INSERT INTO `sys_oper_log` VALUES (163, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"pet:category:add\",\"menuType\":\"F\",\"orderNum\":2,\"params\":{},\"parentId\":2127,\"status\":\"0\",\"visible\":\"0\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 15:48:43', 197);
INSERT INTO `sys_oper_log` VALUES (164, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"分类修改\",\"menuType\":\"F\",\"orderNum\":3,\"params\":{},\"parentId\":2127,\"perms\":\"pet:category:edit\",\"status\":\"0\",\"visible\":\"0\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 15:49:10', 180);
INSERT INTO `sys_oper_log` VALUES (165, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"分类删除\",\"menuType\":\"F\",\"orderNum\":4,\"params\":{},\"parentId\":2127,\"perms\":\"pet:category:delete\",\"status\":\"0\",\"visible\":\"0\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 15:49:44', 426);
INSERT INTO `sys_oper_log` VALUES (166, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createTime\":\"2026-03-20 15:48:43\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2129,\"menuName\":\"分类新增\",\"menuType\":\"F\",\"orderNum\":2,\"params\":{},\"parentId\":2127,\"path\":\"\",\"perms\":\"pet:category:add\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 15:50:10', 171);
INSERT INTO `sys_oper_log` VALUES (167, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createTime\":\"2026-03-20 15:49:44\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2131,\"menuName\":\"分类删除\",\"menuType\":\"F\",\"orderNum\":4,\"params\":{},\"parentId\":2127,\"path\":\"\",\"perms\":\"pet:category:remove\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 15:50:18', 240);
INSERT INTO `sys_oper_log` VALUES (168, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"分类导入\",\"menuType\":\"F\",\"orderNum\":5,\"params\":{},\"parentId\":2127,\"perms\":\"pet:category:import\",\"status\":\"0\",\"visible\":\"0\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 15:50:46', 160);
INSERT INTO `sys_oper_log` VALUES (169, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"分类导出\",\"menuType\":\"F\",\"orderNum\":6,\"params\":{},\"parentId\":2127,\"perms\":\"pet:category:export\",\"status\":\"0\",\"visible\":\"0\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 15:51:16', 449);
INSERT INTO `sys_oper_log` VALUES (170, '商品分类', 1, 'com.ruoyi.web.controller.pet.PetProductCategoryController.add()', 'POST', 1, 'admin', '研发部门', '/pet/category', '127.0.0.1', '内网IP', '{\"ancestors\":\"0\",\"categoryId\":3,\"categoryName\":\"河马副产品\",\"children\":[],\"createBy\":\"admin\",\"orderNum\":3,\"params\":{},\"parentId\":0,\"status\":\"0\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 15:52:19', 142);
INSERT INTO `sys_oper_log` VALUES (171, '商品档案', 2, 'com.ruoyi.web.controller.pet.PetProductController.edit()', 'PUT', 1, 'admin', '研发部门', '/pet/product', '127.0.0.1', '内网IP', '{\"categoryId\":3,\"categoryName\":\"河马副产品\",\"costPrice\":0,\"createBy\":\"admin\",\"createTime\":\"2026-03-20 15:26:01\",\"delFlag\":\"0\",\"params\":{},\"productCode\":\"100\",\"productId\":3,\"productName\":\"河马肉\",\"retailPrice\":0,\"status\":\"0\",\"updateBy\":\"admin\",\"updateTime\":\"2026-03-20 15:26:01\",\"wholesalePrice\":0} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 15:52:39', 192);
INSERT INTO `sys_oper_log` VALUES (172, '客户档案', 2, 'com.ruoyi.web.controller.pet.PetCustomerController.edit()', 'PUT', 1, 'admin', '研发部门', '/pet/customer', '127.0.0.1', '内网IP', '{\"address\":\"详细地址\",\"city\":\"市\",\"contactName\":\"测试联系人2\",\"contactPhone\":\"adadacasc\",\"createBy\":\"ry\",\"createTime\":\"2026-03-20 13:26:24\",\"creditLimit\":0,\"customerCode\":\"CUS_AUTO_02\",\"customerId\":3,\"customerName\":\"测试客户2\",\"customerType\":\"NORMAL\",\"delFlag\":\"0\",\"district\":\"区\",\"params\":{},\"province\":\"省\",\"remark\":\"备注\",\"salespersonName\":\"测试业务员2\",\"status\":\"0\",\"updateBy\":\"admin\",\"updateTime\":\"2026-03-20 13:26:24\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 16:37:36', 118);
INSERT INTO `sys_oper_log` VALUES (173, '客户档案', 2, 'com.ruoyi.web.controller.pet.PetCustomerController.edit()', 'PUT', 1, 'admin', '研发部门', '/pet/customer', '127.0.0.1', '内网IP', '{\"address\":\"详细地址\",\"city\":\"市\",\"contactName\":\"测试联系人2\",\"contactPhone\":\"adadacasc\",\"createBy\":\"ry\",\"createTime\":\"2026-03-20 13:26:24\",\"creditLimit\":0,\"customerCode\":\"CUS_AUTO_002\",\"customerId\":3,\"customerName\":\"测试客户2\",\"customerType\":\"NORMAL\",\"delFlag\":\"0\",\"district\":\"区\",\"params\":{},\"province\":\"省\",\"remark\":\"备注\",\"salespersonName\":\"测试业务员2\",\"status\":\"0\",\"updateBy\":\"admin\",\"updateTime\":\"2026-03-20 16:37:36\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 16:38:51', 84);
INSERT INTO `sys_oper_log` VALUES (174, '客户档案', 2, 'com.ruoyi.web.controller.pet.PetCustomerController.edit()', 'PUT', 1, 'admin', '研发部门', '/pet/customer', '127.0.0.1', '内网IP', '{\"address\":\"详细地址\",\"city\":\"市\",\"contactName\":\"测试联系人2\",\"contactPhone\":\"adwaxaxasdw\",\"createBy\":\"ry\",\"createTime\":\"2026-03-20 13:26:24\",\"creditLimit\":0,\"customerCode\":\"CUS_AUTO_002\",\"customerId\":3,\"customerName\":\"测试客户2\",\"customerType\":\"NORMAL\",\"delFlag\":\"0\",\"district\":\"区\",\"params\":{},\"province\":\"省\",\"remark\":\"备注\",\"salespersonName\":\"测试业务员2\",\"status\":\"0\",\"updateBy\":\"admin\",\"updateTime\":\"2026-03-20 16:38:51\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 16:40:31', 345);
INSERT INTO `sys_oper_log` VALUES (175, '客户档案', 2, 'com.ruoyi.web.controller.pet.PetCustomerController.edit()', 'PUT', 1, 'admin', '研发部门', '/pet/customer', '127.0.0.1', '内网IP', '{\"address\":\"详细地址\",\"city\":\"市\",\"contactName\":\"测试联系人2\",\"contactPhone\":\"cascaw\",\"createBy\":\"ry\",\"createTime\":\"2026-03-20 13:26:24\",\"creditLimit\":0,\"customerCode\":\"CUS_AUTO_002\",\"customerId\":3,\"customerName\":\"测试客户2\",\"customerType\":\"NORMAL\",\"delFlag\":\"0\",\"district\":\"区\",\"params\":{},\"province\":\"省\",\"remark\":\"备注\",\"salespersonName\":\"测试业务员2\",\"status\":\"0\",\"updateBy\":\"admin\",\"updateTime\":\"2026-03-20 16:40:31\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 16:43:44', 103);
INSERT INTO `sys_oper_log` VALUES (176, '客户档案', 2, 'com.ruoyi.web.controller.pet.PetCustomerController.edit()', 'PUT', 1, 'admin', '研发部门', '/pet/customer', '127.0.0.1', '内网IP', '{\"address\":\"详细地址\",\"city\":\"市\",\"contactName\":\"测试联系人2\",\"contactPhone\":\"13245678910\",\"createBy\":\"ry\",\"createTime\":\"2026-03-20 13:26:24\",\"creditLimit\":0,\"customerCode\":\"CUS_AUTO_002\",\"customerId\":3,\"customerName\":\"测试客户2\",\"customerType\":\"NORMAL\",\"delFlag\":\"0\",\"district\":\"区\",\"params\":{},\"province\":\"省\",\"remark\":\"备注\",\"salespersonName\":\"测试业务员2\",\"status\":\"0\",\"updateBy\":\"admin\",\"updateTime\":\"2026-03-20 16:43:44\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 16:44:45', 83);
INSERT INTO `sys_oper_log` VALUES (177, '客户档案', 5, 'com.ruoyi.web.controller.pet.PetCustomerController.export()', 'POST', 1, 'admin', '研发部门', '/pet/customer/export', '127.0.0.1', '内网IP', '{\"pageSize\":\"10\",\"pageNum\":\"1\"}', NULL, 0, NULL, '2026-03-20 16:45:51', 515);
INSERT INTO `sys_oper_log` VALUES (178, '仓库档案', 1, 'com.ruoyi.web.controller.pet.PetWarehouseController.add()', 'POST', 1, 'admin', '研发部门', '/pet/warehouse', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"params\":{},\"status\":\"0\",\"warehouseCode\":\"4\",\"warehouseId\":5,\"warehouseName\":\"测试\",\"warehouseType\":\"NORMAL\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 16:49:00', 1409);
INSERT INTO `sys_oper_log` VALUES (179, '库存调拨单', 1, 'com.ruoyi.web.controller.pet.PetTransferOrderController.add()', 'POST', 1, 'admin', '研发部门', '/pet/transfer', '127.0.0.1', '内网IP', '{\"approvalStatus\":\"draft\",\"createBy\":\"admin\",\"inWarehouseId\":5,\"inWarehouseName\":\"测试\",\"itemList\":[{\"lineAmount\":0.00,\"lineNo\":1,\"params\":{},\"productCode\":\"100\",\"productId\":3,\"productName\":\"河马肉\",\"qty\":100.000,\"transferId\":2,\"unitPrice\":0.00}],\"outWarehouseId\":3,\"outWarehouseName\":\"调入\",\"params\":{},\"status\":\"draft\",\"totalAmount\":0.00,\"totalQty\":100.000,\"transferDate\":\"2026-03-20\",\"transferId\":2,\"transferNo\":\"TO20260320164928F382\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 16:49:36', 6165);
INSERT INTO `sys_oper_log` VALUES (180, '库存调拨单', 1, 'com.ruoyi.web.controller.pet.PetTransferOrderController.add()', 'POST', 1, 'admin', '研发部门', '/pet/transfer', '127.0.0.1', '内网IP', '{\"approvalStatus\":\"draft\",\"createBy\":\"admin\",\"inWarehouseId\":5,\"inWarehouseName\":\"测试\",\"itemList\":[{\"lineAmount\":0.00,\"lineNo\":1,\"params\":{},\"productCode\":\"100\",\"productId\":3,\"productName\":\"河马肉\",\"qty\":100.000,\"transferId\":3,\"unitPrice\":0.00}],\"outWarehouseId\":3,\"outWarehouseName\":\"调入\",\"params\":{},\"status\":\"draft\",\"totalAmount\":0.00,\"totalQty\":100.000,\"transferDate\":\"2026-03-20\",\"transferId\":3,\"transferNo\":\"TO202603201649301956\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 16:49:38', 6255);
INSERT INTO `sys_oper_log` VALUES (181, '库存调拨单', 1, 'com.ruoyi.web.controller.pet.PetTransferOrderController.add()', 'POST', 1, 'admin', '研发部门', '/pet/transfer', '127.0.0.1', '内网IP', '{\"approvalStatus\":\"draft\",\"createBy\":\"admin\",\"inWarehouseId\":5,\"inWarehouseName\":\"测试\",\"itemList\":[{\"lineAmount\":0.00,\"lineNo\":1,\"params\":{},\"productCode\":\"100\",\"productId\":3,\"productName\":\"河马肉\",\"qty\":100.000,\"transferId\":4,\"unitPrice\":0.00}],\"outWarehouseId\":3,\"outWarehouseName\":\"调入\",\"params\":{},\"status\":\"draft\",\"totalAmount\":0.00,\"totalQty\":100.000,\"transferDate\":\"2026-03-20\",\"transferId\":4,\"transferNo\":\"TO202603201649312C9A\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 16:49:39', 5817);
INSERT INTO `sys_oper_log` VALUES (182, '库存调拨单', 2, 'com.ruoyi.web.controller.pet.PetTransferOrderController.approve()', 'POST', 1, 'admin', '研发部门', '/pet/transfer/approve/2', '127.0.0.1', '内网IP', '2 ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 16:50:01', 9181);
INSERT INTO `sys_oper_log` VALUES (183, '库存调拨单', 2, 'com.ruoyi.web.controller.pet.PetTransferOrderController.outbound()', 'POST', 1, 'admin', '研发部门', '/pet/transfer/outbound/2', '127.0.0.1', '内网IP', '2 ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 16:50:19', 11786);
INSERT INTO `sys_oper_log` VALUES (184, '库存调拨单', 2, 'com.ruoyi.web.controller.pet.PetTransferOrderController.outbound()', 'POST', 1, 'admin', '研发部门', '/pet/transfer/outbound/2', '127.0.0.1', '内网IP', '2 ', NULL, 1, '只有已审核调拨单才能执行调出', '2026-03-20 16:50:19', 3335);
INSERT INTO `sys_oper_log` VALUES (185, '库存调拨单', 2, 'com.ruoyi.web.controller.pet.PetTransferOrderController.outbound()', 'POST', 1, 'admin', '研发部门', '/pet/transfer/outbound/2', '127.0.0.1', '内网IP', '2 ', NULL, 1, '只有已审核调拨单才能执行调出', '2026-03-20 16:50:26', 3297);
INSERT INTO `sys_oper_log` VALUES (186, '库存调拨单', 2, 'com.ruoyi.web.controller.pet.PetTransferOrderController.approve()', 'POST', 1, 'admin', '研发部门', '/pet/transfer/approve/3', '127.0.0.1', '内网IP', '3 ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 16:50:27', 9882);
INSERT INTO `sys_oper_log` VALUES (187, '库存调拨单', 2, 'com.ruoyi.web.controller.pet.PetTransferOrderController.inbound()', 'POST', 1, 'admin', '研发部门', '/pet/transfer/inbound/2', '127.0.0.1', '内网IP', '2 ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 16:50:40', 5975);
INSERT INTO `sys_oper_log` VALUES (188, '仓库档案', 3, 'com.ruoyi.web.controller.pet.PetWarehouseController.remove()', 'DELETE', 1, 'admin', '研发部门', '/pet/warehouse/5', '127.0.0.1', '内网IP', '[5] ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 16:51:16', 1439);
INSERT INTO `sys_oper_log` VALUES (189, '库存调拨单', 2, 'com.ruoyi.web.controller.pet.PetTransferOrderController.outbound()', 'POST', 1, 'admin', '研发部门', '/pet/transfer/outbound/3', '127.0.0.1', '内网IP', '3 ', NULL, 1, '调入仓不存在', '2026-03-20 16:56:35', 4265);
INSERT INTO `sys_oper_log` VALUES (190, '库存调拨单', 2, 'com.ruoyi.web.controller.pet.PetTransferOrderController.approve()', 'POST', 1, 'admin', '研发部门', '/pet/transfer/approve/4', '127.0.0.1', '内网IP', '4 ', NULL, 1, '调入仓不存在', '2026-03-20 16:57:01', 4810);
INSERT INTO `sys_oper_log` VALUES (191, '库存调拨单', 3, 'com.ruoyi.web.controller.pet.PetTransferOrderController.remove()', 'DELETE', 1, 'admin', '研发部门', '/pet/transfer/4', '127.0.0.1', '内网IP', '[4] ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 16:57:08', 4729);
INSERT INTO `sys_oper_log` VALUES (192, '客户档案', 5, 'com.ruoyi.web.controller.pet.PetCustomerController.export()', 'POST', 1, 'admin', '研发部门', '/pet/customer/export', '127.0.0.1', '内网IP', '{\"pageSize\":\"10\",\"pageNum\":\"1\"}', NULL, 0, NULL, '2026-03-20 17:01:12', 447);
INSERT INTO `sys_oper_log` VALUES (193, '客户跟进', 2, 'com.ruoyi.web.controller.pet.PetCustomerFollowController.edit()', 'PUT', 1, 'admin', '研发部门', '/pet/customer/follow', '127.0.0.1', '内网IP', '{\"content\":\"跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容跟进内容\",\"createBy\":\"admin\",\"createTime\":\"2026-03-20 13:32:54\",\"customerId\":3,\"customerName\":\"测试客户2\",\"followDate\":\"2026-03-20 13:32:37\",\"followId\":1,\"followType\":\"PHONE\",\"nextFollowTime\":\"2026-03-20 13:32:41\",\"ownerName\":\"测试跟进人\",\"params\":{},\"remark\":\"备注\",\"updateBy\":\"admin\",\"updateTime\":\"2026-03-20 13:32:54\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 17:38:27', 68);
INSERT INTO `sys_oper_log` VALUES (194, '菜单管理', 1, 'com.ruoyi.web.controller.system.SysMenuController.add()', 'POST', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createBy\":\"admin\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuName\":\"客户详情\",\"menuType\":\"F\",\"orderNum\":7,\"params\":{},\"parentId\":2008,\"perms\":\"pet:customer:detail\",\"status\":\"0\",\"visible\":\"0\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 17:42:02', 116);
INSERT INTO `sys_oper_log` VALUES (195, '仓库档案', 1, 'com.ruoyi.web.controller.pet.PetWarehouseController.add()', 'POST', 1, 'admin', '研发部门', '/pet/warehouse', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"params\":{},\"status\":\"0\",\"warehouseCode\":\"河马\",\"warehouseId\":6,\"warehouseName\":\"河马\",\"warehouseType\":\"NORMAL\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 17:43:27', 173);
INSERT INTO `sys_oper_log` VALUES (196, '库存调拨单', 1, 'com.ruoyi.web.controller.pet.PetTransferOrderController.add()', 'POST', 1, 'admin', '研发部门', '/pet/transfer', '127.0.0.1', '内网IP', '{\"approvalStatus\":\"draft\",\"createBy\":\"admin\",\"inWarehouseId\":6,\"inWarehouseName\":\"河马\",\"itemList\":[{\"lineAmount\":0.00,\"lineNo\":1,\"params\":{},\"productCode\":\"100\",\"productId\":3,\"productName\":\"河马肉\",\"qty\":100.000,\"transferId\":5,\"unitPrice\":0.00}],\"outWarehouseId\":3,\"outWarehouseName\":\"调入\",\"params\":{},\"status\":\"draft\",\"totalAmount\":0.00,\"totalQty\":100.000,\"transferDate\":\"2026-03-20\",\"transferId\":5,\"transferNo\":\"TO20260320174353BF0C\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 17:43:53', 561);
INSERT INTO `sys_oper_log` VALUES (197, '库存调拨单', 2, 'com.ruoyi.web.controller.pet.PetTransferOrderController.approve()', 'POST', 1, 'admin', '研发部门', '/pet/transfer/approve/5', '127.0.0.1', '内网IP', '5 ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 17:43:59', 752);
INSERT INTO `sys_oper_log` VALUES (198, '库存调拨单', 2, 'com.ruoyi.web.controller.pet.PetTransferOrderController.outbound()', 'POST', 1, 'admin', '研发部门', '/pet/transfer/outbound/5', '127.0.0.1', '内网IP', '5 ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 17:44:04', 1379);
INSERT INTO `sys_oper_log` VALUES (199, '仓库档案', 3, 'com.ruoyi.web.controller.pet.PetWarehouseController.remove()', 'DELETE', 1, 'admin', '研发部门', '/pet/warehouse/6', '127.0.0.1', '内网IP', '[6] ', NULL, 1, '仓库[河马 / 河马]已被未完成的调拨单使用，不允许删除', '2026-03-20 17:44:29', 156);
INSERT INTO `sys_oper_log` VALUES (200, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createTime\":\"2026-03-20 17:42:02\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2134,\"menuName\":\"客户详情\",\"menuType\":\"F\",\"orderNum\":7,\"params\":{},\"parentId\":2008,\"path\":\"\",\"perms\":\"\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 17:54:30', 429);
INSERT INTO `sys_oper_log` VALUES (201, '角色管理', 2, 'com.ruoyi.web.controller.system.SysRoleController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/role', '127.0.0.1', '内网IP', '{\"admin\":false,\"createTime\":\"2026-03-15 16:16:26\",\"dataScope\":\"2\",\"delFlag\":\"0\",\"deptCheckStrictly\":true,\"flag\":false,\"menuCheckStrictly\":true,\"menuIds\":[2000,2002,2008,2001,2033,2034,2035,2036,2037,2134,2031,2038,2039,2040,2041,2042,2003,2009,2043,2044,2045,2046,2047,2048,2049,2050,2010,2051,2052,2053,2054,2055,2056,2011,2057,2058,2059,2060,2061,2062,2063,2012,2064,2065,2066,2067,2068,2069,2070,2013,2004,2014,2071,2072,2073,2125,2124,2074,2126,2075,2015,2076,2077,2078,2016,2079,2080,2081,2082,2083,2084,2085,2017,2005,2018,2086,2087,2019,2088,2089,2020,2090,2091,2092,2093,2094,2095,2096,2097,2021,2022,2006,2023,2098,2099,2100,2024,2101,2102,2103,2025,2026,2027,2104,2105,2106,2107,2108,2007,2028,2109,2110,2111,2112,2113,2114,2029,2115,2116,2117,2118,2123,2030,2119,2120,2121,2122,2127,2128,2129,2130,2131,2132,2133],\"params\":{},\"remark\":\"普通角色\",\"roleId\":2,\"roleKey\":\"common\",\"roleName\":\"普通角色\",\"roleSort\":2,\"status\":\"0\",\"updateBy\":\"admin\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 17:55:07', 278);
INSERT INTO `sys_oper_log` VALUES (202, '角色管理', 2, 'com.ruoyi.web.controller.system.SysRoleController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/role', '127.0.0.1', '内网IP', '{\"admin\":false,\"createTime\":\"2026-03-15 16:16:26\",\"dataScope\":\"2\",\"delFlag\":\"0\",\"deptCheckStrictly\":true,\"flag\":false,\"menuCheckStrictly\":true,\"menuIds\":[2000,2001,2002,2008,2032,2033,2034,2035,2036,2037,2134,2031,2038,2039,2040,2041,2042,2003,2009,2043,2044,2045,2046,2047,2048,2049,2050,2010,2051,2052,2053,2054,2055,2056,2011,2057,2058,2059,2060,2061,2062,2063,2012,2064,2065,2066,2067,2068,2069,2070,2013,2004,2014,2071,2072,2073,2125,2124,2074,2126,2075,2015,2076,2077,2078,2016,2079,2080,2081,2082,2083,2084,2085,2017,2005,2018,2086,2087,2019,2088,2089,2020,2090,2091,2092,2093,2094,2095,2096,2097,2021,2022,2006,2023,2098,2099,2100,2024,2101,2102,2103,2025,2026,2027,2104,2105,2106,2107,2108,2007,2028,2109,2110,2111,2112,2113,2114,2029,2115,2116,2117,2118,2123,2030,2119,2120,2121,2122,2127,2128,2129,2130,2131,2132,2133],\"params\":{},\"remark\":\"普通角色\",\"roleId\":2,\"roleKey\":\"common\",\"roleName\":\"普通角色\",\"roleSort\":2,\"status\":\"0\",\"updateBy\":\"admin\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 17:55:28', 508);
INSERT INTO `sys_oper_log` VALUES (203, '角色管理', 2, 'com.ruoyi.web.controller.system.SysRoleController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/role', '127.0.0.1', '内网IP', '{\"admin\":false,\"createTime\":\"2026-03-15 16:16:26\",\"dataScope\":\"2\",\"delFlag\":\"0\",\"deptCheckStrictly\":true,\"flag\":false,\"menuCheckStrictly\":true,\"menuIds\":[2000,2002,2001,2008,2032,2033,2034,2035,2036,2037,2134,2003,2009,2043,2044,2045,2046,2047,2048,2049,2050,2010,2051,2052,2053,2054,2055,2056,2011,2057,2058,2059,2060,2061,2062,2063,2012,2064,2065,2066,2067,2068,2069,2070,2013,2004,2014,2071,2072,2073,2125,2124,2074,2126,2075,2015,2076,2077,2078,2016,2079,2080,2081,2082,2083,2084,2085,2017,2005,2018,2086,2087,2019,2088,2089,2020,2090,2091,2092,2093,2094,2095,2096,2097,2021,2022,2006,2023,2098,2099,2100,2024,2101,2102,2103,2025,2026,2027,2104,2105,2106,2107,2108,2007,2028,2109,2110,2111,2112,2113,2114,2029,2115,2116,2117,2118,2123,2030,2119,2120,2121,2122,2127,2128,2129,2130,2131,2132,2133],\"params\":{},\"remark\":\"普通角色\",\"roleId\":2,\"roleKey\":\"common\",\"roleName\":\"普通角色\",\"roleSort\":2,\"status\":\"0\",\"updateBy\":\"admin\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 17:58:23', 283);
INSERT INTO `sys_oper_log` VALUES (204, '角色管理', 2, 'com.ruoyi.web.controller.system.SysRoleController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/role', '127.0.0.1', '内网IP', '{\"admin\":false,\"createTime\":\"2026-03-15 16:16:26\",\"dataScope\":\"2\",\"delFlag\":\"0\",\"deptCheckStrictly\":true,\"flag\":false,\"menuCheckStrictly\":true,\"menuIds\":[2000,2001,2002,2008,2032,2033,2034,2035,2036,2037,2134,2031,2038,2039,2040,2041,2042,2003,2009,2043,2044,2045,2046,2047,2048,2049,2050,2010,2051,2052,2053,2054,2055,2056,2011,2057,2058,2059,2060,2061,2062,2063,2012,2064,2065,2066,2067,2068,2069,2070,2013,2004,2014,2071,2072,2073,2125,2124,2074,2126,2075,2015,2076,2077,2078,2016,2079,2080,2081,2082,2083,2084,2085,2017,2005,2018,2086,2087,2019,2088,2089,2020,2090,2091,2092,2093,2094,2095,2096,2097,2021,2022,2006,2023,2098,2099,2100,2024,2101,2102,2103,2025,2026,2027,2104,2105,2106,2107,2108,2007,2028,2109,2110,2111,2112,2113,2114,2029,2115,2116,2117,2118,2123,2030,2119,2120,2121,2122,2127,2128,2129,2130,2131,2132,2133],\"params\":{},\"remark\":\"普通角色\",\"roleId\":2,\"roleKey\":\"common\",\"roleName\":\"普通角色\",\"roleSort\":2,\"status\":\"0\",\"updateBy\":\"admin\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 19:01:20', 563);
INSERT INTO `sys_oper_log` VALUES (205, '角色管理', 2, 'com.ruoyi.web.controller.system.SysRoleController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/role', '127.0.0.1', '内网IP', '{\"admin\":false,\"createTime\":\"2026-03-15 16:16:26\",\"dataScope\":\"2\",\"delFlag\":\"0\",\"deptCheckStrictly\":true,\"flag\":false,\"menuCheckStrictly\":true,\"menuIds\":[2000,2001,2002,2008,2032,2033,2034,2035,2036,2037,2134,2031,2038,2039,2040,2041,2042,2003,2009,2043,2044,2045,2046,2047,2048,2049,2050,2010,2051,2052,2053,2054,2055,2056,2011,2057,2058,2059,2060,2061,2062,2063,2012,2064,2065,2066,2067,2068,2069,2070,2013,2004,2014,2071,2072,2073,2125,2124,2074,2126,2075,2015,2076,2077,2078,2016,2079,2080,2081,2082,2083,2084,2085,2017,2005,2018,2086,2087,2019,2088,2089,2020,2090,2091,2092,2093,2094,2095,2096,2097,2021,2022,2006,2023,2098,2099,2100,2024,2101,2102,2103,2025,2026,2027,2104,2105,2106,2107,2108,2007,2028,2109,2110,2111,2112,2113,2114,2029,2115,2116,2117,2118,2123,2030,2119,2120,2121,2122,2127,2128,2129,2130,2131,2132,2133],\"params\":{},\"remark\":\"普通角色\",\"roleId\":2,\"roleKey\":\"common\",\"roleName\":\"普通角色\",\"roleSort\":2,\"status\":\"0\",\"updateBy\":\"admin\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 19:01:20', 553);
INSERT INTO `sys_oper_log` VALUES (206, '菜单管理', 2, 'com.ruoyi.web.controller.system.SysMenuController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/menu', '127.0.0.1', '内网IP', '{\"children\":[],\"createTime\":\"2026-03-20 17:42:02\",\"icon\":\"#\",\"isCache\":\"0\",\"isFrame\":\"1\",\"menuId\":2134,\"menuName\":\"客户详情\",\"menuType\":\"F\",\"orderNum\":7,\"params\":{},\"parentId\":2008,\"path\":\"\",\"perms\":\"pet:customer:detail\",\"routeName\":\"\",\"status\":\"0\",\"updateBy\":\"admin\",\"visible\":\"0\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 19:01:44', 695);
INSERT INTO `sys_oper_log` VALUES (207, '角色管理', 2, 'com.ruoyi.web.controller.system.SysRoleController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/role', '127.0.0.1', '内网IP', '{\"admin\":false,\"createTime\":\"2026-03-15 16:16:26\",\"dataScope\":\"2\",\"delFlag\":\"0\",\"deptCheckStrictly\":true,\"flag\":false,\"menuCheckStrictly\":true,\"menuIds\":[2000,2002,2008,2001,2032,2033,2034,2035,2036,2037,2031,2038,2039,2040,2041,2042,2003,2009,2043,2044,2045,2046,2047,2048,2049,2050,2010,2051,2052,2053,2054,2055,2056,2011,2057,2058,2059,2060,2061,2062,2063,2012,2064,2065,2066,2067,2068,2069,2070,2013,2004,2014,2071,2072,2073,2125,2124,2074,2126,2075,2015,2076,2077,2078,2016,2079,2080,2081,2082,2083,2084,2085,2017,2005,2018,2086,2087,2019,2088,2089,2020,2090,2091,2092,2093,2094,2095,2096,2097,2021,2022,2006,2023,2098,2099,2100,2024,2101,2102,2103,2025,2026,2027,2104,2105,2106,2107,2108,2007,2028,2109,2110,2111,2112,2113,2114,2029,2115,2116,2117,2118,2123,2030,2119,2120,2121,2122,2127,2128,2129,2130,2131,2132,2133],\"params\":{},\"remark\":\"普通角色\",\"roleId\":2,\"roleKey\":\"common\",\"roleName\":\"普通角色\",\"roleSort\":2,\"status\":\"0\",\"updateBy\":\"admin\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 19:01:59', 542);
INSERT INTO `sys_oper_log` VALUES (208, '角色管理', 2, 'com.ruoyi.web.controller.system.SysRoleController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/role', '127.0.0.1', '内网IP', '{\"admin\":false,\"createTime\":\"2026-03-15 16:16:26\",\"dataScope\":\"2\",\"delFlag\":\"0\",\"deptCheckStrictly\":true,\"flag\":false,\"menuCheckStrictly\":true,\"menuIds\":[2000,2001,2002,2008,2032,2033,2034,2035,2036,2037,2134,2031,2038,2039,2040,2041,2042,2003,2009,2043,2044,2045,2046,2047,2048,2049,2050,2010,2051,2052,2053,2054,2055,2056,2011,2057,2058,2059,2060,2061,2062,2063,2012,2064,2065,2066,2067,2068,2069,2070,2013,2004,2014,2071,2072,2073,2125,2124,2074,2126,2075,2015,2076,2077,2078,2016,2079,2080,2081,2082,2083,2084,2085,2017,2005,2018,2086,2087,2019,2088,2089,2020,2090,2091,2092,2093,2094,2095,2096,2097,2021,2022,2006,2023,2098,2099,2100,2024,2101,2102,2103,2025,2026,2027,2104,2105,2106,2107,2108,2007,2028,2109,2110,2111,2112,2113,2114,2029,2115,2116,2117,2118,2123,2030,2119,2120,2121,2122,2127,2128,2129,2130,2131,2132,2133],\"params\":{},\"remark\":\"普通角色\",\"roleId\":2,\"roleKey\":\"common\",\"roleName\":\"普通角色\",\"roleSort\":2,\"status\":\"0\",\"updateBy\":\"admin\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 20:05:04', 558);
INSERT INTO `sys_oper_log` VALUES (209, '角色管理', 2, 'com.ruoyi.web.controller.system.SysRoleController.edit()', 'PUT', 1, 'admin', '研发部门', '/system/role', '127.0.0.1', '内网IP', '{\"admin\":false,\"createTime\":\"2026-03-15 16:16:26\",\"dataScope\":\"2\",\"delFlag\":\"0\",\"deptCheckStrictly\":true,\"flag\":false,\"menuCheckStrictly\":true,\"menuIds\":[2000,2001,2002,2008,2032,2033,2034,2035,2036,2037,2134,2031,2038,2039,2040,2041,2042,2003,2009,2043,2044,2045,2046,2047,2048,2049,2050,2010,2051,2052,2053,2054,2055,2056,2011,2057,2058,2059,2060,2061,2062,2063,2012,2064,2065,2066,2067,2068,2069,2070,2013,2004,2014,2071,2072,2073,2125,2124,2074,2126,2075,2015,2076,2077,2078,2016,2079,2080,2081,2082,2083,2084,2085,2017,2005,2018,2086,2087,2019,2088,2089,2020,2090,2091,2092,2093,2094,2095,2096,2097,2021,2022,2006,2023,2098,2099,2100,2024,2101,2102,2103,2025,2026,2027,2104,2105,2106,2107,2108,2007,2028,2109,2110,2111,2112,2113,2114,2029,2115,2116,2117,2118,2123,2030,2119,2120,2121,2122,2127,2128,2129,2130,2131,2132,2133],\"params\":{},\"remark\":\"普通角色\",\"roleId\":2,\"roleKey\":\"common\",\"roleName\":\"普通角色\",\"roleSort\":2,\"status\":\"0\",\"updateBy\":\"admin\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 20:05:28', 449);
INSERT INTO `sys_oper_log` VALUES (210, '客户档案', 1, 'com.ruoyi.web.controller.pet.PetCustomerController.add()', 'POST', 1, 'admin', '研发部门', '/pet/customer', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"creditLimit\":0,\"customerCode\":\"2\",\"customerId\":4,\"customerName\":\"河马\",\"customerType\":\"NORMAL\",\"params\":{},\"status\":\"0\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 20:25:54', 280);
INSERT INTO `sys_oper_log` VALUES (211, '销售订单', 1, 'com.ruoyi.web.controller.pet.PetSaleOrderController.add()', 'POST', 1, 'admin', '研发部门', '/pet/saleOrder', '127.0.0.1', '内网IP', '{\"approvalStatus\":\"draft\",\"createBy\":\"admin\",\"customerId\":4,\"customerName\":\"河马\",\"discountAmount\":0.00,\"itemList\":[{\"discountAmount\":0.00,\"lineAmount\":50000.00,\"lineNo\":1,\"orderId\":2,\"params\":{},\"productCode\":\"100\",\"productId\":3,\"productName\":\"河马肉\",\"qty\":10000,\"returnedQty\":0.000,\"shippedQty\":0.000,\"taxAmount\":0.00,\"taxRate\":0.00,\"unitPrice\":5.00}],\"orderDate\":\"2026-03-20\",\"orderId\":2,\"orderNo\":\"SO20260320203832C7D0\",\"outboundStatus\":\"pending\",\"paidAmount\":0.00,\"params\":{},\"receivableAmount\":50000.00,\"salespersonId\":1,\"salespersonName\":\"若依\",\"status\":\"draft\",\"totalAmount\":50000.00,\"totalQty\":10000.000,\"warehouseId\":6,\"warehouseName\":\"河马\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 20:38:32', 285);
INSERT INTO `sys_oper_log` VALUES (212, '销售订单', 2, 'com.ruoyi.web.controller.pet.PetSaleOrderController.submit()', 'POST', 1, 'admin', '研发部门', '/pet/saleOrder/submit/2', '127.0.0.1', '内网IP', '2 ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 20:38:43', 196);
INSERT INTO `sys_oper_log` VALUES (213, '销售订单', 2, 'com.ruoyi.web.controller.pet.PetSaleOrderController.approve()', 'POST', 1, 'admin', '研发部门', '/pet/saleOrder/approve/2', '127.0.0.1', '内网IP', '2 ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 20:39:00', 12525);
INSERT INTO `sys_oper_log` VALUES (214, '销售订单', 2, 'com.ruoyi.web.controller.pet.PetSaleOrderController.approve()', 'POST', 1, 'admin', '研发部门', '/pet/saleOrder/approve/2', '127.0.0.1', '内网IP', '2 ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 20:39:00', 11715);
INSERT INTO `sys_oper_log` VALUES (215, '收款单', 1, 'com.ruoyi.web.controller.pet.PetReceiptOrderController.add()', 'POST', 1, 'admin', '研发部门', '/pet/receipt', '127.0.0.1', '内网IP', '{\"amount\":0.01,\"createBy\":\"admin\",\"params\":{},\"payMethod\":\"bank\",\"receiptDate\":\"2026-03-20\",\"receiptNo\":\"RC20260320203945285B\",\"settledAmount\":0.00,\"sourceId\":1,\"sourceType\":\"SALE_ORDER\",\"status\":\"draft\"} ', NULL, 1, '只有已审核销售订单才能生成收款单', '2026-03-20 20:39:45', 102);
INSERT INTO `sys_oper_log` VALUES (216, '收款单', 1, 'com.ruoyi.web.controller.pet.PetReceiptOrderController.add()', 'POST', 1, 'admin', '研发部门', '/pet/receipt', '127.0.0.1', '内网IP', '{\"amount\":0.01,\"createBy\":\"admin\",\"params\":{},\"payMethod\":\"bank\",\"receiptDate\":\"2026-03-20\",\"receiptNo\":\"RC20260320203952F3CE\",\"settledAmount\":0.00,\"sourceId\":1,\"sourceType\":\"SALE_ORDER\",\"status\":\"draft\"} ', NULL, 1, '只有已审核销售订单才能生成收款单', '2026-03-20 20:39:52', 93);
INSERT INTO `sys_oper_log` VALUES (217, '收款单', 1, 'com.ruoyi.web.controller.pet.PetReceiptOrderController.add()', 'POST', 1, 'admin', '研发部门', '/pet/receipt', '127.0.0.1', '内网IP', '{\"amount\":0.01,\"createBy\":\"admin\",\"customerId\":4,\"customerName\":\"河马\",\"params\":{},\"payMethod\":\"bank\",\"receiptDate\":\"2026-03-20\",\"receiptId\":1,\"receiptNo\":\"RC202603202040110065\",\"salespersonId\":1,\"salespersonName\":\"若依\",\"settledAmount\":0.00,\"sourceId\":2,\"sourceNo\":\"SO20260320203832C7D0\",\"sourceType\":\"SALE_ORDER\",\"status\":\"draft\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 20:40:19', 9686);
INSERT INTO `sys_oper_log` VALUES (218, '销售出库单', 1, 'com.ruoyi.web.controller.pet.PetSaleOutboundController.add()', 'POST', 1, 'admin', '研发部门', '/pet/saleOutbound', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"customerId\":4,\"customerName\":\"河马\",\"itemList\":[{\"lineAmount\":5.00,\"lineNo\":1,\"outboundId\":1,\"params\":{},\"productCode\":\"100\",\"productId\":3,\"productName\":\"河马肉\",\"qty\":1.000,\"saleOrderItemId\":2,\"unitPrice\":5.00}],\"operatorId\":1,\"operatorName\":\"若依\",\"outboundDate\":\"2026-03-20\",\"outboundId\":1,\"outboundNo\":\"SOB202603202041182F14\",\"params\":{},\"saleOrderId\":2,\"saleOrderNo\":\"SO20260320203832C7D0\",\"status\":\"draft\",\"totalAmount\":5.00,\"totalQty\":1.000,\"warehouseId\":6,\"warehouseName\":\"河马\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 20:41:18', 238);
INSERT INTO `sys_oper_log` VALUES (219, '收款单', 1, 'com.ruoyi.web.controller.pet.PetReceiptOrderController.add()', 'POST', 1, 'admin', '研发部门', '/pet/receipt', '127.0.0.1', '内网IP', '{\"amount\":0.01,\"createBy\":\"admin\",\"params\":{},\"payMethod\":\"bank\",\"receiptDate\":\"2026-03-20\",\"receiptNo\":\"RC202603202041460E1A\",\"settledAmount\":0.00,\"sourceId\":1,\"sourceType\":\"SALE_ORDER\",\"status\":\"draft\"} ', NULL, 1, '只有已审核销售订单才能生成收款单', '2026-03-20 20:41:47', 120);
INSERT INTO `sys_oper_log` VALUES (220, '客户档案', 6, 'com.ruoyi.web.controller.pet.PetCustomerController.importData()', 'POST', 1, 'admin', '研发部门', '/pet/customer/importData', '127.0.0.1', '内网IP', '{\"updateSupport\":\"0\"}', '{\"msg\":\"恭喜您，数据已全部导入成功！共 1 条，详情如下：<br/>1、客户 CUS_AUTO_003 导入成功\",\"code\":200}', 0, NULL, '2026-03-20 20:54:49', 649);
INSERT INTO `sys_oper_log` VALUES (221, '客户档案', 6, 'com.ruoyi.web.controller.pet.PetCustomerController.importData()', 'POST', 1, 'admin', '研发部门', '/pet/customer/importData', '127.0.0.1', '内网IP', '{\"updateSupport\":\"0\"}', '{\"msg\":\"恭喜您，数据已全部导入成功！共 1 条，详情如下：<br/>1、客户 CUS_AUTO_004 导入成功\",\"code\":200}', 0, NULL, '2026-03-20 20:55:40', 99);
INSERT INTO `sys_oper_log` VALUES (222, '销售出库单', 1, 'com.ruoyi.web.controller.pet.PetSaleOutboundController.add()', 'POST', 1, 'admin', '研发部门', '/pet/saleOutbound', '127.0.0.1', '内网IP', '{\"createBy\":\"admin\",\"customerId\":4,\"customerName\":\"河马\",\"itemList\":[{\"lineAmount\":5.00,\"lineNo\":1,\"outboundId\":2,\"params\":{},\"productCode\":\"100\",\"productId\":3,\"productName\":\"河马肉\",\"qty\":1.000,\"saleOrderItemId\":2,\"unitPrice\":5.00}],\"operatorId\":1,\"operatorName\":\"若依\",\"outboundDate\":\"2026-03-20\",\"outboundId\":2,\"outboundNo\":\"SOB202603202102187637\",\"params\":{},\"saleOrderId\":2,\"saleOrderNo\":\"SO20260320203832C7D0\",\"status\":\"draft\",\"totalAmount\":5.00,\"totalQty\":1.000,\"warehouseId\":6,\"warehouseName\":\"河马\"} ', '{\"msg\":\"操作成功\",\"code\":200}', 0, NULL, '2026-03-20 21:02:16', 280);

-- ----------------------------
-- Table structure for sys_post
-- ----------------------------
DROP TABLE IF EXISTS `sys_post`;
CREATE TABLE `sys_post`  (
  `post_id` bigint NOT NULL AUTO_INCREMENT COMMENT '岗位ID',
  `post_code` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '岗位编码',
  `post_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '岗位名称',
  `post_sort` int NOT NULL COMMENT '显示顺序',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '状态（0正常 1停用）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`post_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '岗位信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_post
-- ----------------------------
INSERT INTO `sys_post` VALUES (1, 'ceo', '董事长', 1, '0', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_post` VALUES (2, 'se', '项目经理', 2, '0', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_post` VALUES (3, 'hr', '人力资源', 3, '0', 'admin', '2026-03-15 16:16:26', '', NULL, '');
INSERT INTO `sys_post` VALUES (4, 'user', '普通员工', 4, '0', 'admin', '2026-03-15 16:16:26', '', NULL, '');

-- ----------------------------
-- Table structure for sys_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role`  (
  `role_id` bigint NOT NULL AUTO_INCREMENT COMMENT '角色ID',
  `role_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '角色名称',
  `role_key` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '角色权限字符串',
  `role_sort` int NOT NULL COMMENT '显示顺序',
  `data_scope` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '1' COMMENT '数据范围（1：全部数据权限 2：自定数据权限 3：本部门数据权限 4：本部门及以下数据权限）',
  `menu_check_strictly` tinyint(1) NULL DEFAULT 1 COMMENT '菜单树选择项是否关联显示',
  `dept_check_strictly` tinyint(1) NULL DEFAULT 1 COMMENT '部门树选择项是否关联显示',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '角色状态（0正常 1停用）',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`role_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 100 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '角色信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_role
-- ----------------------------
INSERT INTO `sys_role` VALUES (1, '超级管理员', 'admin', 1, '1', 1, 1, '0', '0', 'admin', '2026-03-15 16:16:26', '', NULL, '超级管理员');
INSERT INTO `sys_role` VALUES (2, '普通角色', 'common', 2, '2', 1, 1, '0', '0', 'admin', '2026-03-15 16:16:26', 'admin', '2026-03-20 20:05:27', '普通角色');

-- ----------------------------
-- Table structure for sys_role_dept
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_dept`;
CREATE TABLE `sys_role_dept`  (
  `role_id` bigint NOT NULL COMMENT '角色ID',
  `dept_id` bigint NOT NULL COMMENT '部门ID',
  PRIMARY KEY (`role_id`, `dept_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '角色和部门关联表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_role_dept
-- ----------------------------
INSERT INTO `sys_role_dept` VALUES (2, 100);
INSERT INTO `sys_role_dept` VALUES (2, 101);
INSERT INTO `sys_role_dept` VALUES (2, 105);

-- ----------------------------
-- Table structure for sys_role_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_menu`;
CREATE TABLE `sys_role_menu`  (
  `role_id` bigint NOT NULL COMMENT '角色ID',
  `menu_id` bigint NOT NULL COMMENT '菜单ID',
  PRIMARY KEY (`role_id`, `menu_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '角色和菜单关联表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_role_menu
-- ----------------------------
INSERT INTO `sys_role_menu` VALUES (2, 2000);
INSERT INTO `sys_role_menu` VALUES (2, 2001);
INSERT INTO `sys_role_menu` VALUES (2, 2002);
INSERT INTO `sys_role_menu` VALUES (2, 2003);
INSERT INTO `sys_role_menu` VALUES (2, 2004);
INSERT INTO `sys_role_menu` VALUES (2, 2005);
INSERT INTO `sys_role_menu` VALUES (2, 2006);
INSERT INTO `sys_role_menu` VALUES (2, 2007);
INSERT INTO `sys_role_menu` VALUES (2, 2008);
INSERT INTO `sys_role_menu` VALUES (2, 2009);
INSERT INTO `sys_role_menu` VALUES (2, 2010);
INSERT INTO `sys_role_menu` VALUES (2, 2011);
INSERT INTO `sys_role_menu` VALUES (2, 2012);
INSERT INTO `sys_role_menu` VALUES (2, 2013);
INSERT INTO `sys_role_menu` VALUES (2, 2014);
INSERT INTO `sys_role_menu` VALUES (2, 2015);
INSERT INTO `sys_role_menu` VALUES (2, 2016);
INSERT INTO `sys_role_menu` VALUES (2, 2017);
INSERT INTO `sys_role_menu` VALUES (2, 2018);
INSERT INTO `sys_role_menu` VALUES (2, 2019);
INSERT INTO `sys_role_menu` VALUES (2, 2020);
INSERT INTO `sys_role_menu` VALUES (2, 2021);
INSERT INTO `sys_role_menu` VALUES (2, 2022);
INSERT INTO `sys_role_menu` VALUES (2, 2023);
INSERT INTO `sys_role_menu` VALUES (2, 2024);
INSERT INTO `sys_role_menu` VALUES (2, 2025);
INSERT INTO `sys_role_menu` VALUES (2, 2026);
INSERT INTO `sys_role_menu` VALUES (2, 2027);
INSERT INTO `sys_role_menu` VALUES (2, 2028);
INSERT INTO `sys_role_menu` VALUES (2, 2029);
INSERT INTO `sys_role_menu` VALUES (2, 2030);
INSERT INTO `sys_role_menu` VALUES (2, 2031);
INSERT INTO `sys_role_menu` VALUES (2, 2032);
INSERT INTO `sys_role_menu` VALUES (2, 2033);
INSERT INTO `sys_role_menu` VALUES (2, 2034);
INSERT INTO `sys_role_menu` VALUES (2, 2035);
INSERT INTO `sys_role_menu` VALUES (2, 2036);
INSERT INTO `sys_role_menu` VALUES (2, 2037);
INSERT INTO `sys_role_menu` VALUES (2, 2038);
INSERT INTO `sys_role_menu` VALUES (2, 2039);
INSERT INTO `sys_role_menu` VALUES (2, 2040);
INSERT INTO `sys_role_menu` VALUES (2, 2041);
INSERT INTO `sys_role_menu` VALUES (2, 2042);
INSERT INTO `sys_role_menu` VALUES (2, 2043);
INSERT INTO `sys_role_menu` VALUES (2, 2044);
INSERT INTO `sys_role_menu` VALUES (2, 2045);
INSERT INTO `sys_role_menu` VALUES (2, 2046);
INSERT INTO `sys_role_menu` VALUES (2, 2047);
INSERT INTO `sys_role_menu` VALUES (2, 2048);
INSERT INTO `sys_role_menu` VALUES (2, 2049);
INSERT INTO `sys_role_menu` VALUES (2, 2050);
INSERT INTO `sys_role_menu` VALUES (2, 2051);
INSERT INTO `sys_role_menu` VALUES (2, 2052);
INSERT INTO `sys_role_menu` VALUES (2, 2053);
INSERT INTO `sys_role_menu` VALUES (2, 2054);
INSERT INTO `sys_role_menu` VALUES (2, 2055);
INSERT INTO `sys_role_menu` VALUES (2, 2056);
INSERT INTO `sys_role_menu` VALUES (2, 2057);
INSERT INTO `sys_role_menu` VALUES (2, 2058);
INSERT INTO `sys_role_menu` VALUES (2, 2059);
INSERT INTO `sys_role_menu` VALUES (2, 2060);
INSERT INTO `sys_role_menu` VALUES (2, 2061);
INSERT INTO `sys_role_menu` VALUES (2, 2062);
INSERT INTO `sys_role_menu` VALUES (2, 2063);
INSERT INTO `sys_role_menu` VALUES (2, 2064);
INSERT INTO `sys_role_menu` VALUES (2, 2065);
INSERT INTO `sys_role_menu` VALUES (2, 2066);
INSERT INTO `sys_role_menu` VALUES (2, 2067);
INSERT INTO `sys_role_menu` VALUES (2, 2068);
INSERT INTO `sys_role_menu` VALUES (2, 2069);
INSERT INTO `sys_role_menu` VALUES (2, 2070);
INSERT INTO `sys_role_menu` VALUES (2, 2071);
INSERT INTO `sys_role_menu` VALUES (2, 2072);
INSERT INTO `sys_role_menu` VALUES (2, 2073);
INSERT INTO `sys_role_menu` VALUES (2, 2074);
INSERT INTO `sys_role_menu` VALUES (2, 2075);
INSERT INTO `sys_role_menu` VALUES (2, 2076);
INSERT INTO `sys_role_menu` VALUES (2, 2077);
INSERT INTO `sys_role_menu` VALUES (2, 2078);
INSERT INTO `sys_role_menu` VALUES (2, 2079);
INSERT INTO `sys_role_menu` VALUES (2, 2080);
INSERT INTO `sys_role_menu` VALUES (2, 2081);
INSERT INTO `sys_role_menu` VALUES (2, 2082);
INSERT INTO `sys_role_menu` VALUES (2, 2083);
INSERT INTO `sys_role_menu` VALUES (2, 2084);
INSERT INTO `sys_role_menu` VALUES (2, 2085);
INSERT INTO `sys_role_menu` VALUES (2, 2086);
INSERT INTO `sys_role_menu` VALUES (2, 2087);
INSERT INTO `sys_role_menu` VALUES (2, 2088);
INSERT INTO `sys_role_menu` VALUES (2, 2089);
INSERT INTO `sys_role_menu` VALUES (2, 2090);
INSERT INTO `sys_role_menu` VALUES (2, 2091);
INSERT INTO `sys_role_menu` VALUES (2, 2092);
INSERT INTO `sys_role_menu` VALUES (2, 2093);
INSERT INTO `sys_role_menu` VALUES (2, 2094);
INSERT INTO `sys_role_menu` VALUES (2, 2095);
INSERT INTO `sys_role_menu` VALUES (2, 2096);
INSERT INTO `sys_role_menu` VALUES (2, 2097);
INSERT INTO `sys_role_menu` VALUES (2, 2098);
INSERT INTO `sys_role_menu` VALUES (2, 2099);
INSERT INTO `sys_role_menu` VALUES (2, 2100);
INSERT INTO `sys_role_menu` VALUES (2, 2101);
INSERT INTO `sys_role_menu` VALUES (2, 2102);
INSERT INTO `sys_role_menu` VALUES (2, 2103);
INSERT INTO `sys_role_menu` VALUES (2, 2104);
INSERT INTO `sys_role_menu` VALUES (2, 2105);
INSERT INTO `sys_role_menu` VALUES (2, 2106);
INSERT INTO `sys_role_menu` VALUES (2, 2107);
INSERT INTO `sys_role_menu` VALUES (2, 2108);
INSERT INTO `sys_role_menu` VALUES (2, 2109);
INSERT INTO `sys_role_menu` VALUES (2, 2110);
INSERT INTO `sys_role_menu` VALUES (2, 2111);
INSERT INTO `sys_role_menu` VALUES (2, 2112);
INSERT INTO `sys_role_menu` VALUES (2, 2113);
INSERT INTO `sys_role_menu` VALUES (2, 2114);
INSERT INTO `sys_role_menu` VALUES (2, 2115);
INSERT INTO `sys_role_menu` VALUES (2, 2116);
INSERT INTO `sys_role_menu` VALUES (2, 2117);
INSERT INTO `sys_role_menu` VALUES (2, 2118);
INSERT INTO `sys_role_menu` VALUES (2, 2119);
INSERT INTO `sys_role_menu` VALUES (2, 2120);
INSERT INTO `sys_role_menu` VALUES (2, 2121);
INSERT INTO `sys_role_menu` VALUES (2, 2122);
INSERT INTO `sys_role_menu` VALUES (2, 2123);
INSERT INTO `sys_role_menu` VALUES (2, 2124);
INSERT INTO `sys_role_menu` VALUES (2, 2125);
INSERT INTO `sys_role_menu` VALUES (2, 2126);
INSERT INTO `sys_role_menu` VALUES (2, 2127);
INSERT INTO `sys_role_menu` VALUES (2, 2128);
INSERT INTO `sys_role_menu` VALUES (2, 2129);
INSERT INTO `sys_role_menu` VALUES (2, 2130);
INSERT INTO `sys_role_menu` VALUES (2, 2131);
INSERT INTO `sys_role_menu` VALUES (2, 2132);
INSERT INTO `sys_role_menu` VALUES (2, 2133);
INSERT INTO `sys_role_menu` VALUES (2, 2134);
INSERT INTO `sys_role_menu` VALUES (2, 2135);

-- ----------------------------
-- Table structure for sys_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user`  (
  `user_id` bigint NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `dept_id` bigint NULL DEFAULT NULL COMMENT '部门ID',
  `user_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '用户账号',
  `nick_name` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '用户昵称',
  `user_type` varchar(2) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '00' COMMENT '用户类型（00系统用户）',
  `email` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '用户邮箱',
  `phonenumber` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '手机号码',
  `sex` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '用户性别（0男 1女 2未知）',
  `avatar` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '头像地址',
  `password` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '密码',
  `status` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '账号状态（0正常 1停用）',
  `del_flag` char(1) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '0' COMMENT '删除标志（0代表存在 2代表删除）',
  `login_ip` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '最后登录IP',
  `login_date` datetime NULL DEFAULT NULL COMMENT '最后登录时间',
  `pwd_update_date` datetime NULL DEFAULT NULL COMMENT '密码最后更新时间',
  `create_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '创建者',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT '' COMMENT '更新者',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (`user_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 101 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户信息表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user` VALUES (1, 103, 'admin', '若依', '00', 'ry@163.com', '15888888888', '1', '', '$2a$10$7JB720yubVSZvUI0rEqK/.VqGOZTH.ulu33dHOiBE8ByOhJIrdAu2', '0', '0', '127.0.0.1', '2026-03-20 20:53:19', '2026-03-15 16:16:26', 'admin', '2026-03-15 16:16:26', '', NULL, '管理员');
INSERT INTO `sys_user` VALUES (2, 105, 'ry', '若依', '00', 'ry@qq.com', '15666666666', '1', '', '$2a$10$rgVJ9jfhPqWhIFRSsd2kleerhov8i9cx5theYQzCbFZG1mY7VPl4u', '0', '0', '127.0.0.1', '2026-03-20 20:05:41', '2026-03-20 13:14:26', 'admin', '2026-03-15 16:16:26', '', '2026-03-20 13:14:26', '测试员');
INSERT INTO `sys_user` VALUES (100, NULL, 'test_auto_001', '自动化测试用户', '00', 'test@pawnexus.com', '13800138000', '0', '', '$2a$10$/r3UowJLj8JjP4IKfjuFA.XVqai/9W1UGg8UEUHMs6yrlRVGBx5du', '0', '0', '', NULL, NULL, 'admin', '2026-03-16 11:23:47', '', NULL, NULL);

-- ----------------------------
-- Table structure for sys_user_post
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_post`;
CREATE TABLE `sys_user_post`  (
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `post_id` bigint NOT NULL COMMENT '岗位ID',
  PRIMARY KEY (`user_id`, `post_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户与岗位关联表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_user_post
-- ----------------------------
INSERT INTO `sys_user_post` VALUES (1, 1);
INSERT INTO `sys_user_post` VALUES (2, 2);

-- ----------------------------
-- Table structure for sys_user_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_role`;
CREATE TABLE `sys_user_role`  (
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `role_id` bigint NOT NULL COMMENT '角色ID',
  PRIMARY KEY (`user_id`, `role_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户和角色关联表' ROW_FORMAT = DYNAMIC;

-- ----------------------------
-- Records of sys_user_role
-- ----------------------------
INSERT INTO `sys_user_role` VALUES (1, 1);
INSERT INTO `sys_user_role` VALUES (2, 2);

SET FOREIGN_KEY_CHECKS = 1;
