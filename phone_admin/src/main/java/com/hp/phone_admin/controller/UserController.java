package com.hp.phone_admin.controller;

import com.hp.phone_admin.bean.*;
import com.hp.phone_admin.service.IModuleService;
import com.hp.phone_admin.service.IRoleService;
import com.hp.phone_admin.service.IUserRoleService;
import com.hp.phone_admin.service.IUserService;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.authc.UsernamePasswordToken;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.apache.shiro.subject.Subject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("user")
public class UserController {

    @Autowired
    private IUserService userService;
    @Autowired
    private IUserRoleService userRoleService;
    @Autowired
    private IRoleService roleService;
    @Autowired
    private IModuleService moduleService;

    @PostMapping("login")
    public String login(String username, String password, HttpSession session){
        UsernamePasswordToken token=new UsernamePasswordToken();
        token.setUsername(username);
        token.setPassword(password.toCharArray());
        Subject subject = SecurityUtils.getSubject();
        //if(!subject.isAuthenticated()){
            try{
            subject.login(token);
            session.setAttribute("username",username);
                System.out.println("登录成功");
            return "redirect:/index.html";
            }catch (AuthenticationException e){
                e.printStackTrace();
            }
       // }
        System.out.println("登录失败");
        return "redirect:/login.html";
    }


    @RequiresPermissions("财政部长")
    @ResponseBody
    @RequestMapping("test")
    public String test(){
        return "hello";
    }

    @RequestMapping("user-list.html")
    public  String  listUsers(Model model){
        List<User> users = userService.list();
        model.addAttribute("users",users);
        return "user-list";
    }

    @RequestMapping("tree")
    @ResponseBody
    public JsonResult userTreeNode(String uId){
        //System.out.println(uId);
        Map<String ,Object> map=new HashMap<>();
        map.put("user_id",uId);
        List<UserRole> userRoles = userRoleService.listByMap(map);
        Role role = roleService.getById(userRoles.get(0).getRoleId());
        try{
            List<ModuleTreeNode> nodes = moduleService.selectModuleTreeBodeByRoleName(role.getRoleName());
            return new JsonResult(200,"success",nodes);
        }
        catch (Exception e){
            e.printStackTrace();
            return new JsonResult(500,"failed",null);
        }
    }
}
