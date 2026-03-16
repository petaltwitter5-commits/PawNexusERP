DELETE FROM sys_menu WHERE perms LIKE 'pet:saleReturn:%';
DELETE FROM sys_menu WHERE component = 'pet/sale/return/index';
DELETE FROM sys_menu WHERE menu_name = '销售退货' AND path = 'return';

INSERT INTO sys_menu (
  menu_name, parent_id, order_num, path, component, is_frame, is_cache,
  menu_type, visible, status, perms, icon, create_by, create_time, remark
)
SELECT
  '销售管理', pet.menu_id, 2, 'sale', NULL, 1, 0,
  'M', '0', '0', '', 'form', 'admin', NOW(), 'ERP销售管理'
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
  '销售退货', @sale_root_id, 3, 'return', 'pet/sale/return/index', 1, 0,
  'C', '0', '0', 'pet:saleReturn:list', 'undo', 'admin', NOW(), '销售退货'
);

SET @sale_return_menu_id := (
  SELECT menu_id
  FROM sys_menu
  WHERE parent_id = @sale_root_id AND menu_name = '销售退货'
  ORDER BY menu_id DESC
  LIMIT 1
);

INSERT INTO sys_menu (
  menu_name, parent_id, order_num, path, component, is_frame, is_cache,
  menu_type, visible, status, perms, icon, create_by, create_time, remark
) VALUES
('销售退货查询', @sale_return_menu_id, 1, '', NULL, 1, 0, 'F', '0', '0', 'pet:saleReturn:query', '#', 'admin', NOW(), ''),
('销售退货新增', @sale_return_menu_id, 2, '', NULL, 1, 0, 'F', '0', '0', 'pet:saleReturn:add', '#', 'admin', NOW(), ''),
('销售退货修改', @sale_return_menu_id, 3, '', NULL, 1, 0, 'F', '0', '0', 'pet:saleReturn:edit', '#', 'admin', NOW(), ''),
('销售退货删除', @sale_return_menu_id, 4, '', NULL, 1, 0, 'F', '0', '0', 'pet:saleReturn:remove', '#', 'admin', NOW(), ''),
('销售退货导出', @sale_return_menu_id, 5, '', NULL, 1, 0, 'F', '0', '0', 'pet:saleReturn:export', '#', 'admin', NOW(), ''),
('销售退货审批', @sale_return_menu_id, 6, '', NULL, 1, 0, 'F', '0', '0', 'pet:saleReturn:approve', '#', 'admin', NOW(), ''),
('销售退货入库', @sale_return_menu_id, 7, '', NULL, 1, 0, 'F', '0', '0', 'pet:saleReturn:inbound', '#', 'admin', NOW(), '');
