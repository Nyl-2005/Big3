package com.campus.userservice.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.campus.commons.constant.RedisConstant;
import com.campus.commons.exception.BusinessException;
import com.campus.commons.result.ResultCode;
import com.campus.commons.util.JwtUtil;
import com.campus.userservice.dto.LoginDTO;
import com.campus.userservice.dto.RegisterDTO;
import com.campus.userservice.dto.UpdatePasswordDTO;
import com.campus.userservice.dto.UpdateUserDTO;
import com.campus.userservice.entity.User;
import com.campus.userservice.entity.UserFollow;
import com.campus.userservice.mapper.UserFollowMapper;
import com.campus.userservice.mapper.UserMapper;
import com.campus.userservice.service.UserService;
import com.campus.userservice.vo.LoginVO;
import com.campus.userservice.vo.UserInfoVO;
import com.campus.userservice.vo.UserVO;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * 用户服务实现类
 */
@Service
@RequiredArgsConstructor
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    private final UserFollowMapper userFollowMapper;
    private final StringRedisTemplate stringRedisTemplate;

    @Override
    public void register(RegisterDTO registerDTO) {
        // 1. 检查用户名是否已存在
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, registerDTO.getUsername());
        User existUser = getOne(wrapper);
        if (existUser != null) {
            throw new BusinessException(ResultCode.USER_ALREADY_EXIST);
        }

        // 2. 构建用户对象并保存
        User user = new User();
        BeanUtil.copyProperties(registerDTO, user);
        user.setStatus(1); // 默认启用
        save(user);
    }

    @Override
    public LoginVO login(LoginDTO loginDTO) {
        // 1. 查询用户是否存在
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, loginDTO.getUsername());
        User user = getOne(wrapper);
        if (user == null) {
            throw new BusinessException(ResultCode.USER_NOT_EXIST);
        }

        // 2. 校验用户状态
        if (user.getStatus() == 0) {
            throw new BusinessException(ResultCode.USER_ACCOUNT_DISABLED);
        }

        // 3. 校验密码（课程设计简化，不加密）
        if (!user.getPassword().equals(loginDTO.getPassword())) {
            throw new BusinessException(ResultCode.PASSWORD_ERROR);
        }

        // 4. 生成JWT Token
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", user.getId());
        claims.put("username", user.getUsername());
        String token = JwtUtil.generateToken(claims);

        // 5. 保存 Token 到 Redis
        String tokenKey = RedisConstant.USER_TOKEN_KEY + user.getId();
        stringRedisTemplate.opsForValue().set(tokenKey, token, RedisConstant.USER_TOKEN_EXPIRE, TimeUnit.SECONDS);

        // 6. 返回登录结果
        return LoginVO.builder()
                .token(token)
                .userId(user.getId())
                .username(user.getUsername())
                .build();
    }

    @Override
    public UserInfoVO getUserInfo(String token) {
        // 1. 校验Token有效性
        if (!JwtUtil.validateToken(token)) {
            throw new BusinessException(ResultCode.TOKEN_INVALID);
        }

        // 2. 从Token中获取用户ID
        Long userId = JwtUtil.getUserId(token);

        // 3. 查询用户信息
        User user = getById(userId);
        if (user == null) {
            throw new BusinessException(ResultCode.USER_NOT_EXIST);
        }

        // 4. 构建返回VO
        UserInfoVO userInfoVO = new UserInfoVO();
        BeanUtil.copyProperties(user, userInfoVO);
        return userInfoVO;
    }

    @Override
    public UserVO getUserById(Long userId) {
        // 1. 查询用户信息
        User user = getById(userId);
        if (user == null) {
            throw new BusinessException(ResultCode.USER_NOT_EXIST);
        }

        // 2. 构建返回VO
        UserVO userVO = new UserVO();
        BeanUtil.copyProperties(user, userVO);

        // 3. 获取粉丝数和关注数
        userVO.setFollowerCount(getFollowerCount(userId));
        userVO.setFollowingCount(getFollowingCount(userId));

        return userVO;
    }

    @Override
    public void updateUser(Long userId, UpdateUserDTO updateUserDTO) {
        // 1. 查询用户是否存在
        User user = getById(userId);
        if (user == null) {
            throw new BusinessException(ResultCode.USER_NOT_EXIST);
        }

        // 2. 更新用户信息
        BeanUtil.copyProperties(updateUserDTO, user);
        updateById(user);

        // 3. 删除缓存
        String userKey = RedisConstant.USER_INFO_KEY + userId;
        stringRedisTemplate.delete(userKey);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean toggleFollow(Long userId, Long followUserId) {
        // 1. 检查是否关注了自己
        if (userId.equals(followUserId)) {
            throw new BusinessException(ResultCode.PARAM_ERROR);
        }

        // 2. 检查要关注的用户是否存在
        User targetUser = getById(followUserId);
        if (targetUser == null) {
            throw new BusinessException(ResultCode.USER_NOT_EXIST);
        }

        // 3. 查询是否已经关注
        LambdaQueryWrapper<UserFollow> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserFollow::getUserId, userId)
                .eq(UserFollow::getFollowUserId, followUserId);
        UserFollow existFollow = userFollowMapper.selectOne(wrapper);

        if (existFollow == null) {
            // 4. 未关注，新增关注
            UserFollow userFollow = new UserFollow();
            userFollow.setUserId(userId);
            userFollow.setFollowUserId(followUserId);
            userFollowMapper.insert(userFollow);
            return true;
        } else {
            // 5. 已关注，取消关注
            userFollowMapper.deleteById(existFollow.getId());
            return false;
        }
    }

    @Override
    public List<UserVO> getFollowerList(Long userId) {
        // 1. 查询粉丝列表
        LambdaQueryWrapper<UserFollow> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserFollow::getFollowUserId, userId);
        List<UserFollow> followList = userFollowMapper.selectList(wrapper);

        if (followList.isEmpty()) {
            return new ArrayList<>();
        }

        // 2. 获取粉丝用户ID列表
        List<Long> userIds = followList.stream()
                .map(UserFollow::getUserId)
                .collect(Collectors.toList());

        // 3. 查询用户信息
        List<User> users = listByIds(userIds);

        // 4. 构建返回VO
        return users.stream().map(user -> {
            UserVO userVO = new UserVO();
            BeanUtil.copyProperties(user, userVO);
            userVO.setIsFollowed(true); // 粉丝已经关注了当前用户
            return userVO;
        }).collect(Collectors.toList());
    }

    @Override
    public List<UserVO> getFollowingList(Long userId) {
        // 1. 查询关注列表
        LambdaQueryWrapper<UserFollow> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserFollow::getUserId, userId);
        List<UserFollow> followList = userFollowMapper.selectList(wrapper);

        if (followList.isEmpty()) {
            return new ArrayList<>();
        }

        // 2. 获取关注用户ID列表
        List<Long> userIds = followList.stream()
                .map(UserFollow::getFollowUserId)
                .collect(Collectors.toList());

        // 3. 查询用户信息
        List<User> users = listByIds(userIds);

        // 4. 构建返回VO
        return users.stream().map(user -> {
            UserVO userVO = new UserVO();
            BeanUtil.copyProperties(user, userVO);
            userVO.setIsFollowed(true); // 当前用户已经关注了该用户
            return userVO;
        }).collect(Collectors.toList());
    }

    @Override
    public Long getFollowerCount(Long userId) {
        LambdaQueryWrapper<UserFollow> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserFollow::getFollowUserId, userId);
        return (long) userFollowMapper.selectCount(wrapper);
    }

    @Override
    public Long getFollowingCount(Long userId) {
        LambdaQueryWrapper<UserFollow> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserFollow::getUserId, userId);
        return (long) userFollowMapper.selectCount(wrapper);
    }

    @Override
    public Boolean isFollowed(Long userId, Long followUserId) {
        if (userId == null || followUserId == null) {
            return false;
        }
        LambdaQueryWrapper<UserFollow> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(UserFollow::getUserId, userId)
                .eq(UserFollow::getFollowUserId, followUserId);
        return userFollowMapper.selectOne(wrapper) != null;
    }

    @Override
    public void updatePassword(Long userId, UpdatePasswordDTO updatePasswordDTO) {
        // 查询用户是否存在
        User user = getById(userId);
        if (user == null) {
            throw new BusinessException(ResultCode.USER_NOT_EXIST);
        }

        // 校验原密码是否正确
        if (!user.getPassword().equals(updatePasswordDTO.getOldPassword())) {
            throw new BusinessException(ResultCode.PASSWORD_ERROR);
        }

        // 更新密码
        user.setPassword(updatePasswordDTO.getNewPassword());
        updateById(user);

        // 删除Redis中的缓存
        String userKey = RedisConstant.USER_INFO_KEY + userId;
        stringRedisTemplate.delete(userKey);
    }
}
