package com.campus.commons.constant;

/**
 * 协同者权限常量接口
 * 定义协同创作中的权限级别
 */
public interface CollaboratorPermissionConstant {

    /**
     * 发起者（最高权限）
     */
    Integer PERMISSION_OWNER = 1;

    /**
     * 编辑者（可编辑）
     */
    Integer PERMISSION_EDITOR = 2;

    /**
     * 只读（仅可查看）
     */
    Integer PERMISSION_READER = 3;

}
