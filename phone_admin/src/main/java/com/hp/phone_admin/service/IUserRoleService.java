package com.hp.phone_admin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.hp.phone_admin.bean.UserRole;

public interface IUserRoleService extends IService<UserRole> {
    boolean addUserRole(String userId,String moduleName);
    boolean deleteUserRole(String userId,String moduleName);
}
