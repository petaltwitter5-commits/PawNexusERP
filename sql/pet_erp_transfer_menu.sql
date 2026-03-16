SET NAMES utf8mb4;

DELETE FROM sys_menu WHERE perms LIKE 'pet:transfer:%';
DELETE FROM sys_menu WHERE component = 'pet/inventory/transfer/index';
DELETE FROM sys_menu WHERE menu_name = '调拨管理' AND path = 'transfer';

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
) VALUES (
  '调拨管理', @inventory_root_id, 3, 'transfer', 'pet/inventory/transfer/index', 1, 0,
  'C', '0', '0', 'pet:transfer:list', 'switch', 'admin', NOW(), '库存调拨'
);

SET @transfer_menu_id := (
  SELECT menu_id
  FROM sys_menu
  WHERE parent_id = @inventory_root_id AND menu_name = '调拨管理'
  ORDER BY menu_id DESC
  LIMIT 1
);

INSERT INTO sys_menu (
  menu_name, parent_id, order_num, path, component, is_frame, is_cache,
  menu_type, visible, status, perms, icon, create_by, create_time, remark
) VALUES
('调拨查询', @transfer_menu_id, 1, '', NULL, 1, 0, 'F', '0', '0', 'pet:transfer:query', '#', 'admin', NOW(), ''),
('调拨新增', @transfer_menu_id, 2, '', NULL, 1, 0, 'F', '0', '0', 'pet:transfer:add', '#', 'admin', NOW(), ''),
('调拨修改', @transfer_menu_id, 3, '', NULL, 1, 0, 'F', '0', '0', 'pet:transfer:edit', '#', 'admin', NOW(), ''),
('调拨删除', @transfer_menu_id, 4, '', NULL, 1, 0, 'F', '0', '0', 'pet:transfer:remove', '#', 'admin', NOW(), ''),
('调拨导出', @transfer_menu_id, 5, '', NULL, 1, 0, 'F', '0', '0', 'pet:transfer:export', '#', 'admin', NOW(), ''),
('调拨审批', @transfer_menu_id, 6, '', NULL, 1, 0, 'F', '0', '0', 'pet:transfer:approve', '#', 'admin', NOW(), ''),
('调拨调出', @transfer_menu_id, 7, '', NULL, 1, 0, 'F', '0', '0', 'pet:transfer:outbound', '#', 'admin', NOW(), ''),
('调拨调入', @transfer_menu_id, 8, '', NULL, 1, 0, 'F', '0', '0', 'pet:transfer:inbound', '#', 'admin', NOW(), '');
