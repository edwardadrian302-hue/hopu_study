package com.hp.phone_admin.controller;

import com.hp.phone_admin.bean.JsonResult;
import com.hp.phone_admin.service.IRoleModuleService;
import com.hp.phone_admin.service.IUserRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("userrole")
public class UserRoleController {
    @Autowired
    private IRoleModuleService roleModuleService;
    @Autowired
   private IUserRoleService userRoleService;

    @RequestMapping("add")
    public JsonResult addUserRole(String userId,String moduleName){
        try {
            userRoleService.addUserRole(userId,moduleName);
            return new JsonResult(200,"success",null);
        } catch (Exception e) {
            e.printStackTrace();
            return new JsonResult(500,"failed",null);
        }


    }

    @RequestMapping("delete")
    public JsonResult deleteUserRole(String userId,String moduleName){
        try {
            userRoleService.deleteUserRole(userId,moduleName);
            return new JsonResult(200,"success",null);
        } catch (Exception e) {
            e.printStackTrace();
            return new JsonResult(500,"failed",null);
        }

    }
}
