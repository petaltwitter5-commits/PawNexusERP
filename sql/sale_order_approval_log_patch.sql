CREATE TABLE IF NOT EXISTS `pet_approval_log` (
  `log_id` bigint NOT NULL AUTO_INCREMENT COMMENT '审批记录ID',
  `biz_type` varchar(30) NOT NULL COMMENT '业务类型',
  `biz_id` bigint NOT NULL COMMENT '业务单ID',
  `biz_no` varchar(32) DEFAULT NULL COMMENT '业务单号',
  `step_no` int DEFAULT 1 COMMENT '审批步骤',
  `approver_id` bigint DEFAULT NULL COMMENT '审批人ID',
  `approver_name` varchar(64) DEFAULT NULL COMMENT '审批人',
  `action` varchar(30) NOT NULL COMMENT '动作',
  `from_status` varchar(30) DEFAULT NULL COMMENT '原状态',
  `to_status` varchar(30) DEFAULT NULL COMMENT '目标状态',
  `opinion` varchar(500) DEFAULT NULL COMMENT '审批意见',
  `action_time` datetime NOT NULL COMMENT '审批时间',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`log_id`),
  KEY `idx_pet_approval_log_biz` (`biz_type`, `biz_id`),
  KEY `idx_pet_approval_log_time` (`action_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='审批记录';

INSERT INTO `sys_menu` (
  `menu_name`, `parent_id`, `order_num`, `path`, `component`, `is_frame`, `is_cache`,
  `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `remark`
)
SELECT
  '销售订单驳回', parent_menu.menu_id, 9, '', NULL, 1, 0,
  'F', '0', '0', 'pet:saleOrder:reject', '#', 'admin', NOW(), ''
FROM (
  SELECT `menu_id`
  FROM `sys_menu`
  WHERE `perms` = 'pet:saleOrder:list'
  ORDER BY `menu_id` DESC
  LIMIT 1
) parent_menu
WHERE NOT EXISTS (
  SELECT 1 FROM `sys_menu` WHERE `perms` = 'pet:saleOrder:reject'
);

INSERT INTO `sys_role_menu` (`role_id`, `menu_id`)
SELECT 2, m.menu_id
FROM `sys_menu` m
WHERE m.`perms` = 'pet:saleOrder:reject'
  AND NOT EXISTS (
    SELECT 1
    FROM `sys_role_menu` rm
    WHERE rm.`role_id` = 2
      AND rm.`menu_id` = m.`menu_id`
  );
