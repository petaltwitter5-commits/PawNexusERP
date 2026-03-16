import request from '@/utils/request'

export function listSaleReturn(query) {
  return request({
    url: '/pet/saleReturn/list',
    method: 'get',
    params: query
  })
}

export function getSaleReturn(returnId) {
  return request({
    url: '/pet/saleReturn/' + returnId,
    method: 'get'
  })
}

export function addSaleReturn(data) {
  return request({
    url: '/pet/saleReturn',
    method: 'post',
    data: data
  })
}

export function updateSaleReturn(data) {
  return request({
    url: '/pet/saleReturn',
    method: 'put',
    data: data
  })
}

export function delSaleReturn(returnId) {
  return request({
    url: '/pet/saleReturn/' + returnId,
    method: 'delete'
  })
}

export function approveSaleReturn(returnId) {
  return request({
    url: '/pet/saleReturn/approve/' + returnId,
    method: 'post'
  })
}

export function inboundSaleReturn(returnId) {
  return request({
    url: '/pet/saleReturn/inbound/' + returnId,
    method: 'post'
  })
}
