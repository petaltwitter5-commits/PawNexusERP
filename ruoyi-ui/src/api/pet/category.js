import request from '@/utils/request'

export function listCategory(query) {
  return request({
    url: '/pet/category/list',
    method: 'get',
    params: query
  })
}

export function listCategoryExcludeChild(categoryId) {
  return request({
    url: '/pet/category/list/exclude/' + categoryId,
    method: 'get'
  })
}

export function treeSelectCategory(query) {
  return request({
    url: '/pet/category/treeselect',
    method: 'get',
    params: query
  })
}

export function getCategory(categoryId) {
  return request({
    url: '/pet/category/' + categoryId,
    method: 'get'
  })
}

export function addCategory(data) {
  return request({
    url: '/pet/category',
    method: 'post',
    data: data
  })
}

export function updateCategory(data) {
  return request({
    url: '/pet/category',
    method: 'put',
    data: data
  })
}

export function delCategory(categoryId) {
  return request({
    url: '/pet/category/' + categoryId,
    method: 'delete'
  })
}
