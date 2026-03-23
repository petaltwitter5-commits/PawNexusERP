import request from '@/utils/request'

export function listPurchaseOrder(query) {
  return request({
    url: '/pet/purchaseOrder/list',
    method: 'get',
    params: query
  })
}

export function getPurchaseOrder(orderId) {
  return request({
    url: '/pet/purchaseOrder/' + orderId,
    method: 'get'
  })
}

export function addPurchaseOrder(data) {
  return request({
    url: '/pet/purchaseOrder',
    method: 'post',
    data: data
  })
}

export function updatePurchaseOrder(data) {
  return request({
    url: '/pet/purchaseOrder',
    method: 'put',
    data: data
  })
}

export function delPurchaseOrder(orderId) {
  return request({
    url: '/pet/purchaseOrder/' + orderId,
    method: 'delete'
  })
}

export function submitPurchaseOrder(orderId) {
  return request({
    url: '/pet/purchaseOrder/submit/' + orderId,
    method: 'post'
  })
}

export function approvePurchaseOrder(orderId, data) {
  return request({
    url: '/pet/purchaseOrder/approve/' + orderId,
    method: 'post',
    data: data
  })
}

export function rejectPurchaseOrder(orderId, data) {
  return request({
    url: '/pet/purchaseOrder/reject/' + orderId,
    method: 'post',
    data: data
  })
}
