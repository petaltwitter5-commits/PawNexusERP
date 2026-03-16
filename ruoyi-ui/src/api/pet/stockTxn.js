import request from '@/utils/request'

export function listStockTxn(query) {
  return request({
    url: '/pet/stockTxn/list',
    method: 'get',
    params: query
  })
}
