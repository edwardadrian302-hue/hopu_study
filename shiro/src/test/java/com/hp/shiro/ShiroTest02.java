package com.hp.shiro;

import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.authc.UsernamePasswordToken;
import org.apache.shiro.config.IniSecurityManagerFactory;
import org.apache.shiro.mgt.SecurityManager;
import org.apache.shiro.subject.Subject;
import org.apache.shiro.util.Factory;
import org.junit.Test;

public class ShiroTest02 {

    @Test
    public void ShiroTest() {
        //创建安全管理器工厂
        Factory factory = new IniSecurityManagerFactory("classpath:shiro-1.ini");
        //获得安全管理器工厂
        SecurityManager mgr = (SecurityManager) factory.getInstance();
        //设置安全管理器工厂
        SecurityUtils.setSecurityManager(mgr);
        //获取Subject对象，用于调用用户的权限信息
        Subject subject = SecurityUtils.getSubject();
        //判断用户如果没有验证，就进行登录验证
        if (!subject.isAuthenticated()) {
            UsernamePasswordToken token = new UsernamePasswordToken("zhangsan", "123456");
            try {
                subject.login(token);
                if (subject.isPermitted("select-user")) {
                    System.out.println("用户有查询的权限");
                } else {
                    System.out.println("用户没有查询的权限");
                }
                if (subject.isPermitted("insert-user")) {
                    System.out.println("用户有添加的权限");
                } else {
                    System.out.println("用户没有添加的权限");
                }
                if (subject.isPermitted("select-order")) {
                    System.out.println("用户有查询订单的权限");
                } else {
                    System.out.println("用户没有查询订单的权限");
                }
            } catch (AuthenticationException e) {
                System.out.println("登录失败");
                e.printStackTrace();
            }
            subject.logout();
        }

    }

    @Test
    public void test01() {
        int a = 3, b = 2, c = 1;
        int x = 10, y = 20;
        if (a < b)
            if (b != 0)
                if (!(x == 0))
                    y = 1;
                else
                    if (x == 0)
                    y = 0;

        y = -1;
        System.out.println(y);
    }

    @Test
    public void test02(){

    }
}
