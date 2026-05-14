package com.hp.phone_admin.controller;

import com.hp.phone_admin.bean.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

/**
 * 页面访问的控制器
 */
@Controller
public class PageController {

    @RequestMapping("index.html")
    public String index(Model model){
        model.addAttribute("msg","hello world");
        List<User> users=new ArrayList<>();
        User user1=new User();
        user1.setUserName("张三");
        User user2=new User();
        user2.setUserName("李四");
        users.add(user1);
        users.add(user2);
        model.addAttribute("users",users);
       return "index";
    }

    @RequestMapping("login.html")
    public String login(Model model){
        return "login";
    }

    @RequestMapping("failed.html")
    public String failed(Model model){
        return "failed";
    }
}
