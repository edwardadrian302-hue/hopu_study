package com.hp.phone_admin.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hp.phone_admin.bean.Role;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoleMapper extends BaseMapper<Role> {
    /**
     * 根据账号查询用户所有的角色
     * @param account
     * @return
     */
    List<Role> selectRolesByAccount(String account);
    Role selectRoleByRoleName(String roleName);

}
