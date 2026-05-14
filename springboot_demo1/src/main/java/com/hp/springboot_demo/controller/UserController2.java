package com.hp.springboot_demo.controller;

import com.hp.springboot_demo.bean.TB_user;
import com.hp.springboot_demo.dao.TB_userMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
@CrossOrigin
public class UserController2 {
    @Autowired
    private TB_userMapper tb_userMapper;
    @ResponseBody
    @RequestMapping("test01")
    public String test01(){
        List<TB_user> tb_users = tb_userMapper.selectByExample(null);
        return "可行";
    }
}
