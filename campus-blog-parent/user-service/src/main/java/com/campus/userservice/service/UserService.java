package com.campus.userservice.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.campus.userservice.dto.LoginDTO;
import com.campus.userservice.dto.RegisterDTO;
import com.campus.userservice.dto.UpdatePasswordDTO;
import com.campus.userservice.dto.UpdateUserDTO;
import com.campus.userservice.entity.User;
import com.campus.userservice.vo.LoginVO;
import com.campus.userservice.vo.UserInfoVO;
import com.campus.userservice.vo.UserVO;

import java.util.List;

/**
 * 用户服务接口
 */
public interface UserService extends IService<User> {

    /**
     * 用户注册
     *
     * @param registerDTO 注册信息
     */
    void register(RegisterDTO registerDTO);

    /**
     * 用户登录
     *
     * @param loginDTO 登录信息
     * @return 登录返回VO（包含Token）
     */
    LoginVO login(LoginDTO loginDTO);

    /**
     * 获取当前用户信息
     *
     * @param token JWT Token
     * @return 用户信息VO
     */
    UserInfoVO getUserInfo(String token);

    /**
     * 根据用户ID获取用户信息
     *
     * @param userId 用户ID
     * @return 用户信息VO
     */
    UserVO getUserById(Long userId);

    /**
     * 更新用户信息
     *
     * @param userId        用户ID
     * @param updateUserDTO 更新信息
     */
    void updateUser(Long userId, UpdateUserDTO updateUserDTO);

    /**
     * 关注/取消关注用户
     *
     * @param userId       当前用户ID
     * @param followUserId 要关注/取消关注的用户ID
     * @return 关注状态：true-已关注，false-已取消关注
     */
    Boolean toggleFollow(Long userId, Long followUserId);

    /**
     * 获取用户的粉丝列表
     *
     * @param userId 用户ID
     * @return 粉丝列表
     */
    List<UserVO> getFollowerList(Long userId);

    /**
     * 获取用户的关注列表
     *
     * @param userId 用户ID
     * @return 关注列表
     */
    List<UserVO> getFollowingList(Long userId);

    /**
     * 获取用户的粉丝数
     *
     * @param userId 用户ID
     * @return 粉丝数
     */
    Long getFollowerCount(Long userId);

    /**
     * 获取用户的关注数
     *
     * @param userId 用户ID
     * @return 关注数
     */
    Long getFollowingCount(Long userId);

    /**
     * 检查当前用户是否已关注某用户
     *
     * @param userId       当前用户ID
     * @param followUserId 要检查的用户ID
     * @return 是否已关注
     */
    Boolean isFollowed(Long userId, Long followUserId);

    /**
     * 修改密码
     *
     * @param userId           用户ID
     * @param updatePasswordDTO 修改密码请求
     */
    void updatePassword(Long userId, UpdatePasswordDTO updatePasswordDTO);

}
