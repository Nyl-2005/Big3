package com.campus.userservice.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 用户信息VO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "用户信息")
public class UserVO {

    @Schema(description = "用户ID")
    private Long id;

    @Schema(description = "用户名")
    private String username;

    @Schema(description = "昵称")
    private String nickname;

    @Schema(description = "头像URL")
    private String avatar;

    @Schema(description = "角色：1-学生，2-教师，3-管理员")
    private Integer role;

    @Schema(description = "学号（学生角色）")
    private String studentId;

    @Schema(description = "工号（教师角色）")
    private String teacherId;

    @Schema(description = "学院")
    private String college;

    @Schema(description = "专业")
    private String major;

    @Schema(description = "个人简介")
    private String bio;

    @Schema(description = "是否已关注（当前用户与该用户的关系）")
    private Boolean isFollowed;

    @Schema(description = "粉丝数")
    private Long followerCount;

    @Schema(description = "关注数")
    private Long followingCount;

}
