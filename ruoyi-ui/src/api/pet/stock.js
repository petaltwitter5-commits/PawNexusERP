import request from '@/utils/request'

export function listStock(query) {
  return request({
    url: '/pet/stock/list',
    method: 'get',
    params: query
  })
}

export function getStockSummary(query) {
  return request({
    url: '/pet/stock/summary',
    method: 'get',
    params: query
  })
}
