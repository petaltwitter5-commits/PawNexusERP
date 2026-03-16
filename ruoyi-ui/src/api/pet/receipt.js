import request from '@/utils/request'

export function listReceiptOrder(query) {
  return request({
    url: '/pet/receipt/list',
    method: 'get',
    params: query
  })
}

export function getReceiptOrder(receiptId) {
  return request({
    url: '/pet/receipt/' + receiptId,
    method: 'get'
  })
}

export function addReceiptOrder(data) {
  return request({
    url: '/pet/receipt',
    method: 'post',
    data: data
  })
}

export function updateReceiptOrder(data) {
  return request({
    url: '/pet/receipt',
    method: 'put',
    data: data
  })
}

export function delReceiptOrder(receiptId) {
  return request({
    url: '/pet/receipt/' + receiptId,
    method: 'delete'
  })
}

export function settleReceiptOrder(receiptId) {
  return request({
    url: '/pet/receipt/settle/' + receiptId,
    method: 'post'
  })
}
