package com.hp.phone_admin.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hp.phone_admin.bean.UserRole;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRoleMapper extends BaseMapper<UserRole> {
    boolean addUserRole(String userId,String moduleName);
    boolean deleteUserRole(String userId,String moduleName);
}
