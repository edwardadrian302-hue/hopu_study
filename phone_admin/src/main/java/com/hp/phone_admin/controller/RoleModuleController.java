package com.hp.phone_admin.controller;

import com.hp.phone_admin.bean.JsonResult;
import com.hp.phone_admin.service.IRoleModuleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("rolemodule")
public class RoleModuleController {


    @Autowired
    private IRoleModuleService roleModuleService;

    @RequestMapping("add")
    public JsonResult addRoleModule(String roleName,String moduleName){
//        Role role = roleService.selectRoleByRoleName(roleName);
//        Map<String , Object> map=new HashMap<>();
//        map.put("module_name",moduleName);
//        List<Module> modules = moduleService.listByMap(map);
//
//
//        RoleModule roleModule=new RoleModule();
//        roleModule.setRoleId(role.getRoleId());
//
//        roleModule.setModuleId(modules.get(0).getModuleCode());
//
//        Map<String ,Object> map2=new HashMap<>();
//        map2.put("module_id",modules.get(0).getParentModule());
//        map2.put("role_id",role.getRoleId());
//        List<RoleModule> roleModules = roleModuleService.listByMap(map2);
//        System.out.println("集合"+roleModules);
//        if(roleModules.isEmpty()){
//            System.out.println("进行了添加");
//            RoleModule roleModule1=new RoleModule();
//            roleModule1.setModuleId(modules.get(0).getParentModule());
//            roleModule1.setRoleId(role.getRoleId());
//            roleModuleService.save(roleModule1);
//        }
//
//
//
//        boolean save = roleModuleService.save(roleModule);
        try {
            roleModuleService.addModuleToRole(roleName,moduleName);
            return new JsonResult(200,"success",null);
        } catch (Exception e) {
            e.printStackTrace();
            return new JsonResult(500,"failed",null);
        }



    }

    @RequestMapping("delete")
    public JsonResult deleteRoleModule(String roleName,String moduleName){
        //如果添加的是子级权限，应该同时添加父级权限

//        Role role = roleService.selectRoleByRoleName(roleName);
//        Map<String , Object> map=new HashMap<>();
//        map.put("module_name",moduleName);
//        List<Module> modules = moduleService.listByMap(map);
//
//       Map<String,Object> map1=new HashMap<>();
//
//        map1.put("module_id",modules.get(0).getModuleCode());
//        map1.put("role_id",role.getRoleId());
//        boolean removeByMap = roleModuleService.removeByMap(map1);
//        //System.out.println(removeByMap);
//        //System.out.println(save);
        try {
            roleModuleService.removeModuleToRole(roleName,moduleName);
            return new JsonResult(200,"success",null);
        } catch (Exception e) {
            e.printStackTrace();
            return new JsonResult(500,"failed",null);
        }

    }


}
