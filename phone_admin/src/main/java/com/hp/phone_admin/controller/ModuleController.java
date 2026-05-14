package com.hp.phone_admin.controller;

import com.hp.phone_admin.bean.JsonResult;
import com.hp.phone_admin.bean.ModuleTreeNode;
import com.hp.phone_admin.service.IModuleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("module")
public class ModuleController {
    @Autowired
    private IModuleService moduleService;

    @RequestMapping("tree")
    public JsonResult selectModule(String account){
        try{
        List<ModuleTreeNode> nodes = moduleService.selectModuleTreeNodeByAccount(account);
        return new JsonResult(200,"success",nodes);
        }
        catch (Exception e){
            e.printStackTrace();
            return new JsonResult(500,"failed",null);
        }
    }

    @RequestMapping("roletree")
    public JsonResult selectModuleRole(String roleName){
        try{
            List<ModuleTreeNode> nodes = moduleService.selectModuleTreeBodeByRoleName(roleName);
            return new JsonResult(200,"success",nodes);
        }
        catch (Exception e){
            e.printStackTrace();
            return new JsonResult(500,"failed",null);
        }
    }
}
