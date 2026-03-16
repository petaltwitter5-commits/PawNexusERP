SET NAMES utf8mb4;

DELETE FROM sys_menu WHERE perms LIKE 'pet:stock:%';
DELETE FROM sys_menu WHERE perms LIKE 'pet:stockTxn:%';
DELETE FROM sys_menu WHERE component = 'pet/inventory/stock/index';
DELETE FROM sys_menu WHERE component = 'pet/inventory/flow/index';
DELETE FROM sys_menu WHERE menu_name = '库存台账' AND path = 'stock';
DELETE FROM sys_menu WHERE menu_name = '库存流水' AND path = 'flow';

INSERT INTO sys_menu (
  menu_name, parent_id, order_num, path, component, is_frame, is_cache,
  menu_type, visible, status, perms, icon, create_by, create_time, remark
)
SELECT
  '库存管理', pet.menu_id, 4, 'inventory', NULL, 1, 0,
  'M', '0', '0', '', 'build', 'admin', NOW(), 'ERP库存管理'
FROM (
  SELECT menu_id
  FROM sys_menu
  WHERE menu_name = '宠物ERP' AND path = 'pet'
  ORDER BY menu_id DESC
  LIMIT 1
) pet
WHERE NOT EXISTS (
  SELECT 1 FROM sys_menu WHERE menu_name = '库存管理' AND path = 'inventory'
);

SET @inventory_root_id := (
  SELECT menu_id
  FROM sys_menu
  WHERE menu_name = '库存管理' AND path = 'inventory'
  ORDER BY menu_id DESC
  LIMIT 1
);

INSERT INTO sys_menu (
  menu_name, parent_id, order_num, path, component, is_frame, is_cache,
  menu_type, visible, status, perms, icon, create_by, create_time, remark
) VALUES
('库存台账', @inventory_root_id, 1, 'stock', 'pet/inventory/stock/index', 1, 0, 'C', '0', '0', 'pet:stock:list', 'clipboard', 'admin', NOW(), '库存台账'),
('库存流水', @inventory_root_id, 2, 'flow', 'pet/inventory/flow/index', 1, 0, 'C', '0', '0', 'pet:stockTxn:list', 'documentation', 'admin', NOW(), '库存流水');

SET @stock_menu_id := (
  SELECT menu_id
  FROM sys_menu
  WHERE parent_id = @inventory_root_id AND menu_name = '库存台账'
  ORDER BY menu_id DESC
  LIMIT 1
);

SET @stock_txn_menu_id := (
  SELECT menu_id
  FROM sys_menu
  WHERE parent_id = @inventory_root_id AND menu_name = '库存流水'
  ORDER BY menu_id DESC
  LIMIT 1
);

INSERT INTO sys_menu (
  menu_name, parent_id, order_num, path, component, is_frame, is_cache,
  menu_type, visible, status, perms, icon, create_by, create_time, remark
) VALUES
('库存台账查询', @stock_menu_id, 1, '', NULL, 1, 0, 'F', '0', '0', 'pet:stock:query', '#', 'admin', NOW(), ''),
('库存台账导出', @stock_menu_id, 2, '', NULL, 1, 0, 'F', '0', '0', 'pet:stock:export', '#', 'admin', NOW(), ''),
('库存流水查询', @stock_txn_menu_id, 1, '', NULL, 1, 0, 'F', '0', '0', 'pet:stockTxn:query', '#', 'admin', NOW(), ''),
('库存流水导出', @stock_txn_menu_id, 2, '', NULL, 1, 0, 'F', '0', '0', 'pet:stockTxn:export', '#', 'admin', NOW(), '');
