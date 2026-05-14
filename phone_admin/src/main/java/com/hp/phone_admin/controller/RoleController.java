package com.hp.phone_admin.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hp.phone_admin.bean.JsonResult;
import com.hp.phone_admin.bean.Role;
import com.hp.phone_admin.service.IRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
@RequestMapping("role")
public class RoleController {
    @Autowired
    private IRoleService roleService;

    @RequestMapping("role-list.html")
    public  String  listRoles(Model model){
        List<Role> roles = roleService.list();
        model.addAttribute("roles",roles);
        return "role-list";
    }

    @ResponseBody
    @RequestMapping("role-page")
    public IPage<Role> pageRoles(int pageNo){
      //创建分页对象
        IPage<Role> page=new Page<>();
        //设置每页的行数
        page.setSize(1);
        //设置当前页数
        page.setCurrent(pageNo);
        //分页查询
        IPage<Role> roleIPage = roleService.page(page, new QueryWrapper<Role>().orderByAsc("role_order"));
        return roleIPage;
    }


    @RequestMapping("addRole1")
    @ResponseBody
    public JsonResult addRole1(Role role){
        System.out.println(role);
        try {
            boolean save = roleService.save(role);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new JsonResult(200,"success",null);
    }

    @RequestMapping("deleteRole")
    @ResponseBody
    public JsonResult deleteRole(String roleId){
        try {
            boolean b = roleService.removeById(Integer.parseInt(roleId));
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
        System.out.println("删除"+roleId);
        return new JsonResult(200,"success",null);
    }

    @RequestMapping("isRole")
    @ResponseBody
    public Role isRole(String roleId,Model model){
        Role role = roleService.getById(Integer.parseInt(roleId));
        if(role!=null){
            model.addAttribute("role",role);
            return role;
        }
        System.out.println("更新"+roleId);
        return null;
    }


    @RequestMapping("updateRole")
    @ResponseBody
    public boolean updateRole(Role role){
        //System.out.println(role);
        boolean update = roleService.updateById(role);
        //System.out.println("更新");
        return update;
    }
}
