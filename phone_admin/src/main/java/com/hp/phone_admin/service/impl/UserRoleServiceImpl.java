package com.hp.phone_admin.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hp.phone_admin.bean.Role;
import com.hp.phone_admin.bean.UserRole;
import com.hp.phone_admin.dao.RoleMapper;
import com.hp.phone_admin.dao.UserRoleMapper;
import com.hp.phone_admin.service.IUserRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserRoleServiceImpl extends ServiceImpl<UserRoleMapper, UserRole> implements IUserRoleService {

    @Autowired
    private UserRoleMapper userRoleMapper;
    @Autowired
    private RoleModuleServiceImpl roleModuleService;
    @Autowired
    private RoleMapper roleMapper;
    @Override
    public boolean addUserRole(String userId, String moduleName) {
        UserRole userRole = userRoleMapper.selectOne(new QueryWrapper<UserRole>().eq("user_id", Integer.parseInt(userId)));

        Role role = roleMapper.selectById(userRole.getRoleId());

        roleModuleService.addModuleToRole(role.getRoleName(),moduleName);
        return true;
    }

    @Override
    public boolean deleteUserRole(String userId, String moduleName) {
        UserRole userRole = userRoleMapper.selectOne(new QueryWrapper<UserRole>().eq("user_id", Integer.parseInt(userId)));

        Role role = roleMapper.selectById(userRole.getRoleId());

        roleModuleService.removeModuleToRole(role.getRoleName(),moduleName);
        return true;
    }
}
