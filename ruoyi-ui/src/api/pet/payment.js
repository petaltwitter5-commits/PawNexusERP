import request from '@/utils/request'

export function listPaymentOrder(query) {
  return request({
    url: '/pet/payment/list',
    method: 'get',
    params: query
  })
}

export function getPaymentOrder(paymentId) {
  return request({
    url: '/pet/payment/' + paymentId,
    method: 'get'
  })
}

export function addPaymentOrder(data) {
  return request({
    url: '/pet/payment',
    method: 'post',
    data: data
  })
}

export function updatePaymentOrder(data) {
  return request({
    url: '/pet/payment',
    method: 'put',
    data: data
  })
}

export function delPaymentOrder(paymentId) {
  return request({
    url: '/pet/payment/' + paymentId,
    method: 'delete'
  })
}

export function settlePaymentOrder(paymentId) {
  return request({
    url: '/pet/payment/settle/' + paymentId,
    method: 'post'
  })
}
