import request from '@/utils/request'

export function listIncome(query) {
  return request({
    url: '/pet/income/list',
    method: 'get',
    params: query
  })
}

export function getIncome(incomeId) {
  return request({
    url: '/pet/income/' + incomeId,
    method: 'get'
  })
}

export function addIncome(data) {
  return request({
    url: '/pet/income',
    method: 'post',
    data: data
  })
}

export function updateIncome(data) {
  return request({
    url: '/pet/income',
    method: 'put',
    data: data
  })
}

export function delIncome(incomeId) {
  return request({
    url: '/pet/income/' + incomeId,
    method: 'delete'
  })
}
