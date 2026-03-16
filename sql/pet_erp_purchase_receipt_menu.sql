DELETE FROM sys_menu WHERE perms LIKE 'pet:purchaseReceipt:%';
DELETE FROM sys_menu WHERE component = 'pet/purchase/receipt/index';
DELETE FROM sys_menu WHERE menu_name = '采购入库' AND path = 'receipt';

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
  '采购入库', @purchase_root_id, 2, 'receipt', 'pet/purchase/receipt/index', 1, 0,
  'C', '0', '0', 'pet:purchaseReceipt:list', 'clipboard', 'admin', NOW(), '采购入库'
);

SET @purchase_receipt_menu_id := (
  SELECT menu_id
  FROM sys_menu
  WHERE parent_id = @purchase_root_id AND menu_name = '采购入库'
  ORDER BY menu_id DESC
  LIMIT 1
);

INSERT INTO sys_menu (
  menu_name, parent_id, order_num, path, component, is_frame, is_cache,
  menu_type, visible, status, perms, icon, create_by, create_time, remark
) VALUES
('采购入库查询', @purchase_receipt_menu_id, 1, '', NULL, 1, 0, 'F', '0', '0', 'pet:purchaseReceipt:query', '#', 'admin', NOW(), ''),
('采购入库新增', @purchase_receipt_menu_id, 2, '', NULL, 1, 0, 'F', '0', '0', 'pet:purchaseReceipt:add', '#', 'admin', NOW(), ''),
('采购入库修改', @purchase_receipt_menu_id, 3, '', NULL, 1, 0, 'F', '0', '0', 'pet:purchaseReceipt:edit', '#', 'admin', NOW(), ''),
('采购入库删除', @purchase_receipt_menu_id, 4, '', NULL, 1, 0, 'F', '0', '0', 'pet:purchaseReceipt:remove', '#', 'admin', NOW(), ''),
('采购入库导出', @purchase_receipt_menu_id, 5, '', NULL, 1, 0, 'F', '0', '0', 'pet:purchaseReceipt:export', '#', 'admin', NOW(), ''),
('采购入库执行', @purchase_receipt_menu_id, 6, '', NULL, 1, 0, 'F', '0', '0', 'pet:purchaseReceipt:inbound', '#', 'admin', NOW(), '');
