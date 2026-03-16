DELETE FROM sys_menu WHERE perms LIKE 'pet:purchaseOrder:%';
DELETE FROM sys_menu WHERE component = 'pet/purchase/order/index';
DELETE FROM sys_menu WHERE menu_name = '采购订单' AND path = 'order';

INSERT INTO sys_menu (
  menu_name, parent_id, order_num, path, component, is_frame, is_cache,
  menu_type, visible, status, perms, icon, create_by, create_time, remark
)
SELECT
  '采购管理', pet.menu_id, 3, 'purchase', NULL, 1, 0,
  'M', '0', '0', '', 'shopping', 'admin', NOW(), 'ERP采购管理'
FROM (
  SELECT menu_id
  FROM sys_menu
  WHERE menu_name = '宠物ERP' AND path = 'pet'
  ORDER BY menu_id DESC
  LIMIT 1
) pet
WHERE NOT EXISTS (
  SELECT 1 FROM sys_menu WHERE menu_name = '采购管理' AND path = 'purchase'
);

SET @purchase_root_id := (
  SELECT menu_id
  FROM sys_menu
  WHERE menu_name = '采购管理' AND path = 'purchase'
  ORDER BY menu_id DESC
  LIMIT 1
);

INSERT INTO sys_menu (
  menu_name, parent_id, order_num, path, component, is_frame, is_cache,
  menu_type, visible, status, perms, icon, create_by, create_time, remark
) VALUES (
  '采购订单', @purchase_root_id, 1, 'order', 'pet/purchase/order/index', 1, 0,
  'C', '0', '0', 'pet:purchaseOrder:list', 'documentation', 'admin', NOW(), '采购订单'
);

SET @purchase_order_menu_id := (
  SELECT menu_id
  FROM sys_menu
  WHERE parent_id = @purchase_root_id AND menu_name = '采购订单'
  ORDER BY menu_id DESC
  LIMIT 1
);

INSERT INTO sys_menu (
  menu_name, parent_id, order_num, path, component, is_frame, is_cache,
  menu_type, visible, status, perms, icon, create_by, create_time, remark
) VALUES
('采购订单查询', @purchase_order_menu_id, 1, '', NULL, 1, 0, 'F', '0', '0', 'pet:purchaseOrder:query', '#', 'admin', NOW(), ''),
('采购订单新增', @purchase_order_menu_id, 2, '', NULL, 1, 0, 'F', '0', '0', 'pet:purchaseOrder:add', '#', 'admin', NOW(), ''),
('采购订单修改', @purchase_order_menu_id, 3, '', NULL, 1, 0, 'F', '0', '0', 'pet:purchaseOrder:edit', '#', 'admin', NOW(), ''),
('采购订单删除', @purchase_order_menu_id, 4, '', NULL, 1, 0, 'F', '0', '0', 'pet:purchaseOrder:remove', '#', 'admin', NOW(), ''),
('采购订单导出', @purchase_order_menu_id, 5, '', NULL, 1, 0, 'F', '0', '0', 'pet:purchaseOrder:export', '#', 'admin', NOW(), ''),
('采购订单提交', @purchase_order_menu_id, 6, '', NULL, 1, 0, 'F', '0', '0', 'pet:purchaseOrder:submit', '#', 'admin', NOW(), ''),
('采购订单审批', @purchase_order_menu_id, 7, '', NULL, 1, 0, 'F', '0', '0', 'pet:purchaseOrder:approve', '#', 'admin', NOW(), ''),
('采购订单驳回', @purchase_order_menu_id, 8, '', NULL, 1, 0, 'F', '0', '0', 'pet:purchaseOrder:reject', '#', 'admin', NOW(), '');
