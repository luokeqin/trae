
import request from '@/utils/request'

export function getPersonnelList(params) {
  return request({
    url: '/personnel/list',
    method: 'get',
    params
  })
}

export function getPersonnel(id) {
  return request({
    url: `/personnel/${id}`,
    method: 'get'
  })
}

export function addPersonnel(data) {
  return request({
    url: '/personnel',
    method: 'post',
    data
  })
}

export function updatePersonnel(data) {
  return request({
    url: '/personnel',
    method: 'put',
    data
  })
}

export function deletePersonnel(id) {
  return request({
    url: `/personnel/${id}`,
    method: 'delete'
  })
}

export function batchDeletePersonnel(ids) {
  return request({
    url: '/personnel/batch',
    method: 'delete',
    data: ids
  })
}
