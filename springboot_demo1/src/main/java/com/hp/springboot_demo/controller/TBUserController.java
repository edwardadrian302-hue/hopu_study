package com.hp.springboot_demo.controller;

import com.hp.springboot_demo.bean.JsonResult;
import com.hp.springboot_demo.bean.TB_user;
import com.hp.springboot_demo.bean.TB_userExample;
import com.hp.springboot_demo.service.ITBUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;

@Controller
@CrossOrigin
@RequestMapping("user1")
public class TBUserController {
    @Autowired
    private ITBUserService userService;

    @GetMapping("login/account/{account}/password/{password}")
    @ResponseBody
    public TB_user login(@PathVariable("account") String account, @PathVariable("password") String password) {
        TB_userExample userExample = new TB_userExample();
        TB_userExample.Criteria criteria = userExample.createCriteria();
        criteria.andUserNameEqualTo(account).andUserPasswordEqualTo(password);
        userExample.or(criteria);
        List<TB_user> tb_users = userService.selectByExample(userExample);
       // System.out.println(tb_users);
        if (tb_users.isEmpty()) {
           // System.out.println("为空");
            return new TB_user();
        } else {
            //System.out.println("不为空");
            return tb_users.get(0);
        }

    }

    @ResponseBody
    @RequestMapping("add")
    //User参数用于包装除文件域外的参数，@RequestParam配置文件域，required = false代表非必填
    //MultipartFile   MultipartFile  CommonsMultipartFile
    public JsonResult add(TB_user user, @RequestParam(value = "pic", required = false) MultipartFile file) {
        //System.out.println(file);
        // System.out.println("进入");
        if (!file.isEmpty()) {
            //获得原来的文件名
            String filename = file.getOriginalFilename();

            if (filename.lastIndexOf(".") == -1) {

            } else {
                //截取后缀名
                String suffix = filename.substring(filename.lastIndexOf("."));

                //使用当前时间创建新文件名
                filename = System.currentTimeMillis() + suffix;
                File uploadFile = new File("D:\\upload\\" + filename);
                //保存文件名到对象属性中
                user.setUserImg(filename);
                //上传文件
                try {
                    file.transferTo(uploadFile);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        //保存数据库
        userService.insert(user);
        //System.out.println("保存到数据库：" + user);
        return new JsonResult(200, "ok", "");
    }

//    @ResponseBody
//    @RequestMapping("register")
//    public JsonResult register(@RequestBody TB_user user){
//        int insert = userService.insert(user);
//        System.out.println(user);
//        if(insert>0){
//            return new JsonResult();
//        }
//        return "失败";
//
//    }


}
