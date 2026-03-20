import request from '@/utils/request'

export function listCustomer(query) {
  return request({
    url: '/pet/customer/list',
    method: 'get',
    params: query
  })
}

export function getCustomer(customerId) {
  return request({
    url: '/pet/customer/' + customerId,
    method: 'get'
  })
}

export function getCustomerDetail(customerId) {
  return request({
    url: '/pet/customer/detail/' + customerId,
    method: 'get'
  })
}

export function addCustomer(data) {
  return request({
    url: '/pet/customer',
    method: 'post',
    data: data
  })
}

export function updateCustomer(data) {
  return request({
    url: '/pet/customer',
    method: 'put',
    data: data
  })
}

export function delCustomer(customerId) {
  return request({
    url: '/pet/customer/' + customerId,
    method: 'delete'
  })
}
