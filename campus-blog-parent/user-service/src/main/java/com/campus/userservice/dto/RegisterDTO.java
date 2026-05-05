package com.campus.userservice.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

/**
 * 注册请求DTO
 */
@Data
public class RegisterDTO {

    /**
     * 用户名
     */
    @NotBlank(message = "用户名不能为空")
    private String username;

    /**
     * 密码
     */
    @NotBlank(message = "密码不能为空")
    private String password;

    /**
     * 角色：学生/教师/管理员
     */
    @NotBlank(message = "角色不能为空")
    @Pattern(regexp = "^(学生|教师|管理员)$", message = "角色只能是学生、教师或管理员")
    private String role;

}
