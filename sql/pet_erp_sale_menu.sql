DELETE FROM sys_menu WHERE perms LIKE 'pet:saleOrder:%';
DELETE FROM sys_menu WHERE component = 'pet/sale/order/index';
DELETE FROM sys_menu WHERE menu_name = '销售订单' AND path = 'order';

INSERT INTO sys_menu (
  menu_name, parent_id, order_num, path, component, is_frame, is_cache,
  menu_type, visible, status, perms, icon, create_by, create_time, remark
)
SELECT
  '销售管理', pet.menu_id, 2, 'sale', NULL, 1, 0,
  'M', '0', '0', '', 'shopping', 'admin', NOW(), 'ERP销售管理'
FROM (
  SELECT menu_id
  FROM sys_menu
  WHERE menu_name = '宠物ERP' AND path = 'pet'
  ORDER BY menu_id DESC
  LIMIT 1
) pet
WHERE NOT EXISTS (
  SELECT 1 FROM sys_menu WHERE menu_name = '销售管理' AND path = 'sale'
);

SET @sale_root_id := (
  SELECT menu_id
  FROM sys_menu
  WHERE menu_name = '销售管理' AND path = 'sale'
  ORDER BY menu_id DESC
  LIMIT 1
);

INSERT INTO sys_menu (
  menu_name, parent_id, order_num, path, component, is_frame, is_cache,
  menu_type, visible, status, perms, icon, create_by, create_time, remark
) VALUES (
  '销售订单', @sale_root_id, 1, 'order', 'pet/sale/order/index', 1, 0,
  'C', '0', '0', 'pet:saleOrder:list', 'order', 'admin', NOW(), '销售订单'
);

SET @sale_order_menu_id := (
  SELECT menu_id
  FROM sys_menu
  WHERE parent_id = @sale_root_id AND menu_name = '销售订单'
  ORDER BY menu_id DESC
  LIMIT 1
);

INSERT INTO sys_menu (
  menu_name, parent_id, order_num, path, component, is_frame, is_cache,
  menu_type, visible, status, perms, icon, create_by, create_time, remark
) VALUES
('销售订单查询', @sale_order_menu_id, 1, '', NULL, 1, 0, 'F', '0', '0', 'pet:saleOrder:query', '#', 'admin', NOW(), ''),
('销售订单新增', @sale_order_menu_id, 2, '', NULL, 1, 0, 'F', '0', '0', 'pet:saleOrder:add', '#', 'admin', NOW(), ''),
('销售订单修改', @sale_order_menu_id, 3, '', NULL, 1, 0, 'F', '0', '0', 'pet:saleOrder:edit', '#', 'admin', NOW(), ''),
('销售订单删除', @sale_order_menu_id, 4, '', NULL, 1, 0, 'F', '0', '0', 'pet:saleOrder:remove', '#', 'admin', NOW(), ''),
('销售订单导出', @sale_order_menu_id, 5, '', NULL, 1, 0, 'F', '0', '0', 'pet:saleOrder:export', '#', 'admin', NOW(), ''),
('销售订单提交', @sale_order_menu_id, 6, '', NULL, 1, 0, 'F', '0', '0', 'pet:saleOrder:submit', '#', 'admin', NOW(), ''),
('销售订单审批', @sale_order_menu_id, 7, '', NULL, 1, 0, 'F', '0', '0', 'pet:saleOrder:approve', '#', 'admin', NOW(), ''),
('销售订单驳回', @sale_order_menu_id, 8, '', NULL, 1, 0, 'F', '0', '0', 'pet:saleOrder:reject', '#', 'admin', NOW(), '');
