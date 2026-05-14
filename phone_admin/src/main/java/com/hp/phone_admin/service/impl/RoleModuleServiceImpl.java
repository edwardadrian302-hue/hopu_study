package com.hp.phone_admin.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hp.phone_admin.bean.Module;
import com.hp.phone_admin.bean.Role;
import com.hp.phone_admin.bean.RoleModule;
import com.hp.phone_admin.dao.ModuleMapper;
import com.hp.phone_admin.dao.RoleMapper;
import com.hp.phone_admin.dao.RoleModuleMapper;
import com.hp.phone_admin.service.IRoleModuleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleModuleServiceImpl extends ServiceImpl<RoleModuleMapper, RoleModule> implements IRoleModuleService {
   @Autowired
    private RoleModuleMapper roleModuleMapper;
   @Autowired
    private RoleMapper roleMapper;
    @Autowired
    private ModuleMapper moduleMapper;

    //角色授权
    @Override
    public boolean addModuleToRole(String roleName, String moduleName) {
        int count=0;
        Role role = roleMapper.selectOne(new QueryWrapper<Role>().eq("role_name",roleName));
        Module module = moduleMapper.selectOne(new QueryWrapper<Module>().eq("module_name", moduleName));
        if( module.getParentModule().equals("0101")){
            List<Module> modules = moduleMapper.selectList(new QueryWrapper<Module>().like("module_code", module.getModuleCode() + "%"));
            for(Module module1:modules){
                RoleModule roleModule=new RoleModule();
                roleModule.setRoleId(role.getRoleId());
                roleModule.setModuleId(module1.getModuleCode());
                 count = roleModuleMapper.insert(roleModule);
            }
        }else{
            RoleModule roleModule=new RoleModule();
            roleModule.setRoleId(role.getRoleId());
            roleModule.setModuleId(module.getModuleCode());
             count = roleModuleMapper.insert(roleModule);
        }
        if (count > 0) {
         return true;
        }
        return false;
    }

    @Override
    public boolean removeModuleToRole(String roleName, String moduleName) {
        int count=0;
        Role role = roleMapper.selectOne(new QueryWrapper<Role>().eq("role_name",roleName));
        Module module = moduleMapper.selectOne(new QueryWrapper<Module>().eq("module_name", moduleName));
        if( module.getParentModule().equals("0101")){
             count = roleModuleMapper.delete(new QueryWrapper<RoleModule>().like("module_id", module.getModuleCode() + "%")
             .eq("role_id",role.getRoleId()));
            System.out.println();
        }else{
            roleModuleMapper.delete(new QueryWrapper<RoleModule>().eq("module_id",module.getModuleCode())
                    .eq("role_id",role.getRoleId()));
        }
        if(count>0){
            return true;
        }
        return false;
    }
}
