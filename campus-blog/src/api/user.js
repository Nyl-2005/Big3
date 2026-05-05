import { userRequest } from '../utils/request'

// 登录接口
export const login = (data) => {
  return userRequest({
    url: '/user/login',
    method: 'post',
    data
  })
}

// 获取用户信息接口
export const getUserInfo = (userId) => {
  return userRequest({
    url: '/user/info',
    method: 'get',
    headers: {
      userId: userId
    }
  })
}

// 更新用户信息接口
export const updateUser = (data) => {
  return userRequest({
    url: '/user/update',
    method: 'put',
    data,
    headers: {
      userId: data.userId
    }
  })
}

// 修改密码接口
export const updatePassword = (data) => {
  return userRequest({
    url: '/user/updatePassword',
    method: 'post',
    data,
    headers: {
      userId: data.userId
    }
  })
}
