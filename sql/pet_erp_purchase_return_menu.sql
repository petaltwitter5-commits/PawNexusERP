DELETE FROM sys_menu WHERE perms LIKE 'pet:purchaseReturn:%';
DELETE FROM sys_menu WHERE component = 'pet/purchase/return/index';
DELETE FROM sys_menu WHERE menu_name = '采购退货' AND path = 'return';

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
  '采购退货', @purchase_root_id, 3, 'return', 'pet/purchase/return/index', 1, 0,
  'C', '0', '0', 'pet:purchaseReturn:list', 'exit-fullscreen', 'admin', NOW(), '采购退货'
);

SET @purchase_return_menu_id := (
  SELECT menu_id
  FROM sys_menu
  WHERE parent_id = @purchase_root_id AND menu_name = '采购退货'
  ORDER BY menu_id DESC
  LIMIT 1
);

INSERT INTO sys_menu (
  menu_name, parent_id, order_num, path, component, is_frame, is_cache,
  menu_type, visible, status, perms, icon, create_by, create_time, remark
) VALUES
('采购退货查询', @purchase_return_menu_id, 1, '', NULL, 1, 0, 'F', '0', '0', 'pet:purchaseReturn:query', '#', 'admin', NOW(), ''),
('采购退货新增', @purchase_return_menu_id, 2, '', NULL, 1, 0, 'F', '0', '0', 'pet:purchaseReturn:add', '#', 'admin', NOW(), ''),
('采购退货修改', @purchase_return_menu_id, 3, '', NULL, 1, 0, 'F', '0', '0', 'pet:purchaseReturn:edit', '#', 'admin', NOW(), ''),
('采购退货删除', @purchase_return_menu_id, 4, '', NULL, 1, 0, 'F', '0', '0', 'pet:purchaseReturn:remove', '#', 'admin', NOW(), ''),
('采购退货导出', @purchase_return_menu_id, 5, '', NULL, 1, 0, 'F', '0', '0', 'pet:purchaseReturn:export', '#', 'admin', NOW(), ''),
('采购退货审核', @purchase_return_menu_id, 6, '', NULL, 1, 0, 'F', '0', '0', 'pet:purchaseReturn:approve', '#', 'admin', NOW(), ''),
('采购退货出库', @purchase_return_menu_id, 7, '', NULL, 1, 0, 'F', '0', '0', 'pet:purchaseReturn:outbound', '#', 'admin', NOW(), '');
