import request from '@/utils/request'

export function listCustomerFollow(query) {
  return request({
    url: '/pet/customer/follow/list',
    method: 'get',
    params: query
  })
}

export function getCustomerFollow(followId) {
  return request({
    url: '/pet/customer/follow/' + followId,
    method: 'get'
  })
}

export function addCustomerFollow(data) {
  return request({
    url: '/pet/customer/follow',
    method: 'post',
    data: data
  })
}

export function updateCustomerFollow(data) {
  return request({
    url: '/pet/customer/follow',
    method: 'put',
    data: data
  })
}

export function delCustomerFollow(followId) {
  return request({
    url: '/pet/customer/follow/' + followId,
    method: 'delete'
  })
}
