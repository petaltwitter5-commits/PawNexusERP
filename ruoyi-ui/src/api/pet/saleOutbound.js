import request from '@/utils/request'

export function listSaleOutbound(query) {
  return request({
    url: '/pet/saleOutbound/list',
    method: 'get',
    params: query
  })
}

export function getSaleOutbound(outboundId) {
  return request({
    url: '/pet/saleOutbound/' + outboundId,
    method: 'get'
  })
}

export function addSaleOutbound(data) {
  return request({
    url: '/pet/saleOutbound',
    method: 'post',
    data: data
  })
}

export function updateSaleOutbound(data) {
  return request({
    url: '/pet/saleOutbound',
    method: 'put',
    data: data
  })
}

export function delSaleOutbound(outboundId) {
  return request({
    url: '/pet/saleOutbound/' + outboundId,
    method: 'delete'
  })
}

export function executeSaleOutbound(outboundId) {
  return request({
    url: '/pet/saleOutbound/outbound/' + outboundId,
    method: 'post'
  })
}
