import request from '@/utils/request'

export function listPurchaseReturn(query) {
  return request({
    url: '/pet/purchaseReturn/list',
    method: 'get',
    params: query
  })
}

export function getPurchaseReturn(returnId) {
  return request({
    url: '/pet/purchaseReturn/' + returnId,
    method: 'get'
  })
}

export function addPurchaseReturn(data) {
  return request({
    url: '/pet/purchaseReturn',
    method: 'post',
    data: data
  })
}

export function updatePurchaseReturn(data) {
  return request({
    url: '/pet/purchaseReturn',
    method: 'put',
    data: data
  })
}

export function delPurchaseReturn(returnId) {
  return request({
    url: '/pet/purchaseReturn/' + returnId,
    method: 'delete'
  })
}

export function approvePurchaseReturn(returnId) {
  return request({
    url: '/pet/purchaseReturn/approve/' + returnId,
    method: 'post'
  })
}

export function outboundPurchaseReturn(returnId) {
  return request({
    url: '/pet/purchaseReturn/outbound/' + returnId,
    method: 'post'
  })
}
