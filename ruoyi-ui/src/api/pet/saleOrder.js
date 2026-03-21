import request from '@/utils/request'

export function listSaleOrder(query) {
  return request({
    url: '/pet/saleOrder/list',
    method: 'get',
    params: query
  })
}

export function getSaleOrder(orderId) {
  return request({
    url: '/pet/saleOrder/' + orderId,
    method: 'get'
  })
}

export function addSaleOrder(data) {
  return request({
    url: '/pet/saleOrder',
    method: 'post',
    data: data
  })
}

export function updateSaleOrder(data) {
  return request({
    url: '/pet/saleOrder',
    method: 'put',
    data: data
  })
}

export function delSaleOrder(orderId) {
  return request({
    url: '/pet/saleOrder/' + orderId,
    method: 'delete'
  })
}

export function submitSaleOrder(orderId) {
  return request({
    url: '/pet/saleOrder/submit/' + orderId,
    method: 'post'
  })
}

export function approveSaleOrder(orderId, data) {
  return request({
    url: '/pet/saleOrder/approve/' + orderId,
    method: 'post',
    data: data
  })
}

export function rejectSaleOrder(orderId, data) {
  return request({
    url: '/pet/saleOrder/reject/' + orderId,
    method: 'post',
    data: data
  })
}
