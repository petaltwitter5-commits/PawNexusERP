import request from '@/utils/request'

export function listTransfer(query) {
  return request({
    url: '/pet/transfer/list',
    method: 'get',
    params: query
  })
}

export function getTransfer(transferId) {
  return request({
    url: '/pet/transfer/' + transferId,
    method: 'get'
  })
}

export function addTransfer(data) {
  return request({
    url: '/pet/transfer',
    method: 'post',
    data: data
  })
}

export function updateTransfer(data) {
  return request({
    url: '/pet/transfer',
    method: 'put',
    data: data
  })
}

export function delTransfer(transferId) {
  return request({
    url: '/pet/transfer/' + transferId,
    method: 'delete'
  })
}

export function approveTransfer(transferId) {
  return request({
    url: '/pet/transfer/approve/' + transferId,
    method: 'post'
  })
}

export function outboundTransfer(transferId) {
  return request({
    url: '/pet/transfer/outbound/' + transferId,
    method: 'post'
  })
}

export function inboundTransfer(transferId) {
  return request({
    url: '/pet/transfer/inbound/' + transferId,
    method: 'post'
  })
}
