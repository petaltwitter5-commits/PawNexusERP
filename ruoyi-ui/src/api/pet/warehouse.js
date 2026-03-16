import request from '@/utils/request'

export function listWarehouse(query) {
  return request({
    url: '/pet/warehouse/list',
    method: 'get',
    params: query
  })
}

export function getWarehouse(warehouseId) {
  return request({
    url: '/pet/warehouse/' + warehouseId,
    method: 'get'
  })
}

export function addWarehouse(data) {
  return request({
    url: '/pet/warehouse',
    method: 'post',
    data: data
  })
}

export function updateWarehouse(data) {
  return request({
    url: '/pet/warehouse',
    method: 'put',
    data: data
  })
}

export function delWarehouse(warehouseId) {
  return request({
    url: '/pet/warehouse/' + warehouseId,
    method: 'delete'
  })
}
