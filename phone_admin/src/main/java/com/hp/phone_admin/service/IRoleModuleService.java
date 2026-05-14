package com.hp.phone_admin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.hp.phone_admin.bean.RoleModule;

public interface IRoleModuleService extends IService<RoleModule> {
    boolean removeModuleToRole(String roleName,String moduleName);
     boolean addModuleToRole(String roleName, String moduleName);
}
