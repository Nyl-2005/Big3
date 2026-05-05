package com.campus.userservice.controller;

import cn.hutool.core.bean.BeanUtil;
import com.campus.commons.result.R;
import com.campus.userservice.dto.LoginDTO;
import com.campus.userservice.dto.RegisterDTO;
import com.campus.userservice.dto.UpdatePasswordDTO;
import com.campus.userservice.dto.UpdateUserDTO;
import com.campus.userservice.entity.User;
import com.campus.userservice.service.UserService;
import com.campus.userservice.vo.LoginVO;
import com.campus.userservice.vo.UserInfoVO;
import com.campus.userservice.vo.UserVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户控制器
 */
@Tag(name = "用户管理", description = "用户登录、注册、信息查询")
@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    /**
     * 用户注册
     *
     * @param registerDTO 注册信息
     * @return 注册结果
     */
    @Operation(summary = "用户注册")
    @PostMapping("/register")
    public R<Void> register(@Valid @RequestBody RegisterDTO registerDTO) {
        userService.register(registerDTO);
        return R.ok();
    }

    /**
     * 用户登录
     *
     * @param loginDTO 登录信息
     * @return 登录结果（包含Token）
     */
    @Operation(summary = "用户登录")
    @PostMapping("/login")
    public R<LoginVO> login(@Valid @RequestBody LoginDTO loginDTO) {
        LoginVO loginVO = userService.login(loginDTO);
        return R.ok(loginVO);
    }

    /**
     * 修改密码
     *
     * @param userId           用户ID
     * @param updatePasswordDTO 修改密码请求
     * @return 修改结果
     */
    @Operation(summary = "修改密码")
    @PostMapping("/updatePassword")
    public R<Void> updatePassword(@RequestHeader("userId") Long userId,
                                  @Valid @RequestBody UpdatePasswordDTO updatePasswordDTO) {
        userService.updatePassword(userId, updatePasswordDTO);
        return R.ok();
    }

    /**
     * 获取当前用户信息
     *
     * @param userId 当前用户ID（从请求头获取）
     * @return 用户信息
     */
    @Operation(summary = "获取当前用户信息")
    @GetMapping("/info")
    public R<UserInfoVO> getUserInfo(@RequestHeader("userId") Long userId) {
        User user = userService.getById(userId);
        if (user == null) {
            return R.fail("用户不存在");
        }
        UserInfoVO userInfoVO = new UserInfoVO();
        BeanUtil.copyProperties(user, userInfoVO);
        return R.ok(userInfoVO);
    }

    /**
     * 根据用户ID获取用户信息
     *
     * @param userId 用户ID
     * @return 用户信息
     */
    @Operation(summary = "根据ID获取用户信息")
    @GetMapping("/{userId}")
    public R<UserVO> getUserById(@PathVariable Long userId) {
        UserVO userVO = userService.getUserById(userId);
        return R.ok(userVO);
    }

    /**
     * 更新用户信息
     *
     * @param userId        当前用户ID
     * @param updateUserDTO 更新信息
     * @return 更新结果
     */
    @Operation(summary = "更新用户信息")
    @PutMapping("/update")
    public R<Void> updateUser(@RequestHeader("userId") Long userId,
                              @Valid @RequestBody UpdateUserDTO updateUserDTO) {
        userService.updateUser(userId, updateUserDTO);
        return R.ok();
    }

    /**
     * 关注/取消关注用户
     *
     * @param userId        当前用户ID
     * @param followUserId  要关注/取消关注的用户ID
     * @return 关注状态
     */
    @Operation(summary = "关注/取消关注用户")
    @PostMapping("/follow/{followUserId}")
    public R<Boolean> toggleFollow(@RequestHeader("userId") Long userId,
                                   @PathVariable Long followUserId) {
        Boolean isFollowed = userService.toggleFollow(userId, followUserId);
        return R.ok(isFollowed);
    }

    /**
     * 获取用户的粉丝列表
     *
     * @param userId 用户ID
     * @return 粉丝列表
     */
    @Operation(summary = "获取粉丝列表")
    @GetMapping("/{userId}/followers")
    public R<List<UserVO>> getFollowerList(@PathVariable Long userId) {
        List<UserVO> followerList = userService.getFollowerList(userId);
        return R.ok(followerList);
    }

    /**
     * 获取用户的关注列表
     *
     * @param userId 用户ID
     * @return 关注列表
     */
    @Operation(summary = "获取关注列表")
    @GetMapping("/{userId}/following")
    public R<List<UserVO>> getFollowingList(@PathVariable Long userId) {
        List<UserVO> followingList = userService.getFollowingList(userId);
        return R.ok(followingList);
    }
}
