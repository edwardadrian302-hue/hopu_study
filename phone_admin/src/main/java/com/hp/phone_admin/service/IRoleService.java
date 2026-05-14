package com.hp.phone_admin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.hp.phone_admin.bean.Role;

import java.util.List;

public interface IRoleService  extends IService<Role> {
    /**
     * 根据账号查询用户所有的角色
     * @param account
     * @return
     */
    List<Role> selectRolesByAccount(String account);

    Role selectRoleByRoleName(String roleName);
}
