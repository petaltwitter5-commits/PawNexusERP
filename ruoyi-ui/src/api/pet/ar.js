import request from '@/utils/request'

export function listArBill(query) {
  return request({
    url: '/pet/ar/list',
    method: 'get',
    params: query
  })
}

export function getArBill(billId) {
  return request({
    url: '/pet/ar/' + billId,
    method: 'get'
  })
}
