import request from '@/utils/request'

export function listPurchaseReceipt(query) {
  return request({
    url: '/pet/purchaseReceipt/list',
    method: 'get',
    params: query
  })
}

export function getPurchaseReceipt(receiptId) {
  return request({
    url: '/pet/purchaseReceipt/' + receiptId,
    method: 'get'
  })
}

export function addPurchaseReceipt(data) {
  return request({
    url: '/pet/purchaseReceipt',
    method: 'post',
    data: data
  })
}

export function updatePurchaseReceipt(data) {
  return request({
    url: '/pet/purchaseReceipt',
    method: 'put',
    data: data
  })
}

export function delPurchaseReceipt(receiptId) {
  return request({
    url: '/pet/purchaseReceipt/' + receiptId,
    method: 'delete'
  })
}

export function inboundPurchaseReceipt(receiptId) {
  return request({
    url: '/pet/purchaseReceipt/inbound/' + receiptId,
    method: 'post'
  })
}
