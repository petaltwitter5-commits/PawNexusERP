import request from '@/utils/request'

export function listSaleExchange(query) {
  return request({
    url: '/pet/saleExchange/list',
    method: 'get',
    params: query
  })
}

export function getSaleExchange(exchangeId) {
  return request({
    url: '/pet/saleExchange/' + exchangeId,
    method: 'get'
  })
}

export function addSaleExchange(data) {
  return request({
    url: '/pet/saleExchange',
    method: 'post',
    data: data
  })
}

export function updateSaleExchange(data) {
  return request({
    url: '/pet/saleExchange',
    method: 'put',
    data: data
  })
}

export function delSaleExchange(exchangeId) {
  return request({
    url: '/pet/saleExchange/' + exchangeId,
    method: 'delete'
  })
}

export function approveSaleExchange(exchangeId) {
  return request({
    url: '/pet/saleExchange/approve/' + exchangeId,
    method: 'post'
  })
}

export function rejectSaleExchange(exchangeId) {
  return request({
    url: '/pet/saleExchange/reject/' + exchangeId,
    method: 'post'
  })
}
