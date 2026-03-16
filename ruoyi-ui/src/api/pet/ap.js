import request from '@/utils/request'

export function listApBill(query) {
  return request({
    url: '/pet/ap/list',
    method: 'get',
    params: query
  })
}

export function getApBill(billId) {
  return request({
    url: '/pet/ap/' + billId,
    method: 'get'
  })
}
