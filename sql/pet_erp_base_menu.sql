DELETE FROM sys_menu WHERE perms LIKE 'pet:%';
DELETE FROM sys_menu WHERE component LIKE 'pet/base/%';
DELETE FROM sys_menu WHERE menu_name = '基础资料' AND path = 'base';
DELETE FROM sys_menu WHERE menu_name = '宠物ERP' AND path = 'pet';

SET @pet_root_id := 0;
SET @base_id := 0;

INSERT INTO sys_menu (
  menu_name, parent_id, order_num, path, component, is_frame, is_cache,
  menu_type, visible, status, perms, icon, create_by, create_time, remark
) VALUES (
  '宠物ERP', 0, 6, 'pet', NULL, 1, 0,
  'M', '0', '0', '', 'shop', 'admin', NOW(), '宠物ERP根菜单'
);

SET @pet_root_id := LAST_INSERT_ID();

INSERT INTO sys_menu (
  menu_name, parent_id, order_num, path, component, is_frame, is_cache,
  menu_type, visible, status, perms, icon, create_by, create_time, remark
) VALUES (
  '基础资料', @pet_root_id, 1, 'base', NULL, 1, 0,
  'M', '0', '0', '', 'tree-table', 'admin', NOW(), 'ERP基础资料'
);

SET @base_id := LAST_INSERT_ID();

INSERT INTO sys_menu (
  menu_name, parent_id, order_num, path, component, is_frame, is_cache,
  menu_type, visible, status, perms, icon, create_by, create_time, remark
) VALUES
('客户档案', @base_id, 1, 'customer', 'pet/base/customer/index', 1, 0, 'C', '0', '0', 'pet:customer:list', 'user', 'admin', NOW(), '客户档案'),
('供应商管理', @base_id, 2, 'supplier', 'pet/base/supplier/index', 1, 0, 'C', '0', '0', 'pet:supplier:list', 'peoples', 'admin', NOW(), '供应商管理'),
('仓库管理', @base_id, 3, 'warehouse', 'pet/base/warehouse/index', 1, 0, 'C', '0', '0', 'pet:warehouse:list', 'home', 'admin', NOW(), '仓库管理'),
('商品分类', @base_id, 4, 'category', 'pet/base/category/index', 1, 0, 'C', '0', '0', 'pet:category:list', 'nested', 'admin', NOW(), '商品分类'),
('商品管理', @base_id, 5, 'product', 'pet/base/product/index', 1, 0, 'C', '0', '0', 'pet:product:list', 'goods', 'admin', NOW(), '商品管理');

SET @customer_menu_id := (SELECT menu_id FROM sys_menu WHERE parent_id = @base_id AND menu_name = '客户档案' ORDER BY menu_id DESC LIMIT 1);
SET @supplier_menu_id := (SELECT menu_id FROM sys_menu WHERE parent_id = @base_id AND menu_name = '供应商管理' ORDER BY menu_id DESC LIMIT 1);
SET @warehouse_menu_id := (SELECT menu_id FROM sys_menu WHERE parent_id = @base_id AND menu_name = '仓库管理' ORDER BY menu_id DESC LIMIT 1);
SET @category_menu_id := (SELECT menu_id FROM sys_menu WHERE parent_id = @base_id AND menu_name = '商品分类' ORDER BY menu_id DESC LIMIT 1);
SET @product_menu_id := (SELECT menu_id FROM sys_menu WHERE parent_id = @base_id AND menu_name = '商品管理' ORDER BY menu_id DESC LIMIT 1);

INSERT INTO sys_menu (
  menu_name, parent_id, order_num, path, component, is_frame, is_cache,
  menu_type, visible, status, perms, icon, create_by, create_time, remark
) VALUES
('客户查询', @customer_menu_id, 1, '', NULL, 1, 0, 'F', '0', '0', 'pet:customer:query', '#', 'admin', NOW(), ''),
('客户新增', @customer_menu_id, 2, '', NULL, 1, 0, 'F', '0', '0', 'pet:customer:add', '#', 'admin', NOW(), ''),
('客户修改', @customer_menu_id, 3, '', NULL, 1, 0, 'F', '0', '0', 'pet:customer:edit', '#', 'admin', NOW(), ''),
('客户删除', @customer_menu_id, 4, '', NULL, 1, 0, 'F', '0', '0', 'pet:customer:remove', '#', 'admin', NOW(), ''),
('客户导出', @customer_menu_id, 5, '', NULL, 1, 0, 'F', '0', '0', 'pet:customer:export', '#', 'admin', NOW(), ''),
('客户详情', @customer_menu_id, 6, '', NULL, 1, 0, 'F', '0', '0', 'pet:customer:detail', '#', 'admin', NOW(), ''),
('供应商查询', @supplier_menu_id, 1, '', NULL, 1, 0, 'F', '0', '0', 'pet:supplier:query', '#', 'admin', NOW(), ''),
('供应商新增', @supplier_menu_id, 2, '', NULL, 1, 0, 'F', '0', '0', 'pet:supplier:add', '#', 'admin', NOW(), ''),
('供应商修改', @supplier_menu_id, 3, '', NULL, 1, 0, 'F', '0', '0', 'pet:supplier:edit', '#', 'admin', NOW(), ''),
('供应商删除', @supplier_menu_id, 4, '', NULL, 1, 0, 'F', '0', '0', 'pet:supplier:remove', '#', 'admin', NOW(), ''),
('供应商导出', @supplier_menu_id, 5, '', NULL, 1, 0, 'F', '0', '0', 'pet:supplier:export', '#', 'admin', NOW(), ''),
('仓库查询', @warehouse_menu_id, 1, '', NULL, 1, 0, 'F', '0', '0', 'pet:warehouse:query', '#', 'admin', NOW(), ''),
('仓库新增', @warehouse_menu_id, 2, '', NULL, 1, 0, 'F', '0', '0', 'pet:warehouse:add', '#', 'admin', NOW(), ''),
('仓库修改', @warehouse_menu_id, 3, '', NULL, 1, 0, 'F', '0', '0', 'pet:warehouse:edit', '#', 'admin', NOW(), ''),
('仓库删除', @warehouse_menu_id, 4, '', NULL, 1, 0, 'F', '0', '0', 'pet:warehouse:remove', '#', 'admin', NOW(), ''),
('仓库导出', @warehouse_menu_id, 5, '', NULL, 1, 0, 'F', '0', '0', 'pet:warehouse:export', '#', 'admin', NOW(), ''),
('分类查询', @category_menu_id, 1, '', NULL, 1, 0, 'F', '0', '0', 'pet:category:query', '#', 'admin', NOW(), ''),
('分类新增', @category_menu_id, 2, '', NULL, 1, 0, 'F', '0', '0', 'pet:category:add', '#', 'admin', NOW(), ''),
('分类修改', @category_menu_id, 3, '', NULL, 1, 0, 'F', '0', '0', 'pet:category:edit', '#', 'admin', NOW(), ''),
('分类删除', @category_menu_id, 4, '', NULL, 1, 0, 'F', '0', '0', 'pet:category:remove', '#', 'admin', NOW(), ''),
('分类导出', @category_menu_id, 5, '', NULL, 1, 0, 'F', '0', '0', 'pet:category:export', '#', 'admin', NOW(), ''),
('商品查询', @product_menu_id, 1, '', NULL, 1, 0, 'F', '0', '0', 'pet:product:query', '#', 'admin', NOW(), ''),
('商品新增', @product_menu_id, 2, '', NULL, 1, 0, 'F', '0', '0', 'pet:product:add', '#', 'admin', NOW(), ''),
('商品修改', @product_menu_id, 3, '', NULL, 1, 0, 'F', '0', '0', 'pet:product:edit', '#', 'admin', NOW(), ''),
('商品删除', @product_menu_id, 4, '', NULL, 1, 0, 'F', '0', '0', 'pet:product:remove', '#', 'admin', NOW(), ''),
('商品导出', @product_menu_id, 5, '', NULL, 1, 0, 'F', '0', '0', 'pet:product:export', '#', 'admin', NOW(), '');
