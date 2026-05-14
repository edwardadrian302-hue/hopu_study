package com.hp.shiro;

import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.authc.UsernamePasswordToken;
import org.apache.shiro.config.IniSecurityManagerFactory;
import org.apache.shiro.mgt.SecurityManager;
import org.apache.shiro.subject.Subject;
import org.apache.shiro.util.Factory;
import org.junit.Test;

public class ShiroTest {

    @Test
    public void testShiroBase(){
       // Scanner scanner = new Scanner(System.in);
        //创建安全管理器的工厂,参数是ini文件的路径
        Factory factory = new IniSecurityManagerFactory("classpath:shiro-1.ini");
        //获得安全管理器
        SecurityManager mgr = (SecurityManager) factory.getInstance();
        //设置安全管理器
        SecurityUtils.setSecurityManager(mgr);
        //创建Subject对象，用于调用用户的权限信息
        Subject subject = SecurityUtils.getSubject();
        //判断用户如果没有进行验证，就执行登录验证
        if(!subject.isAuthenticated()){
//            System.out.println("账号:");
//            String username=scanner.next();
//            System.out.println("密码:");
//            String password=scanner.next();
            //创建保存账号和密码的符号Token
            UsernamePasswordToken token = new UsernamePasswordToken("lisi", "123");
            try {
                //对账号密码进行登录验证，验证失败会抛出异常
                subject.login(token);
                System.out.println("登录成功");
                //判断用户的权限
                if(subject.isPermitted("select-user")){
                    System.out.println("用户有查询系统用户的权限");
                }else{
                    System.out.println("没有查询权限");
                }
                if(subject.isPermitted("insert-user")){
                    System.out.println("用户有添加系统用户的权限");
                }else{
                    System.out.println("没有添加权限");
                }
                if(subject.isPermitted("select-order")){
                    System.out.println("用户有查询订单的权限");
                }else{
                    System.out.println("没有查询订单的权限");
                }
            } catch (AuthenticationException e) {
                   e.printStackTrace();
                    System.out.println("登录失败");

            }
            //注销用户
            subject.logout();
        }

    }

    @Test
    public void testShiroBaseJDBC(){

        //创建安全管理器的工厂,参数是ini文件的路径
        Factory factory = new IniSecurityManagerFactory("classpath:shiro-2.ini");
        //获得安全管理器
        SecurityManager mgr = (SecurityManager) factory.getInstance();
        //设置安全管理器
        SecurityUtils.setSecurityManager(mgr);
        //创建Subject对象，用于调用用户的权限信息
        Subject subject = SecurityUtils.getSubject();
        //判断用户如果没有进行验证，就执行登录验证
        if(!subject.isAuthenticated()){
//            System.out.println("账号:");
//            String username=scanner.next();
//            System.out.println("密码:");
//            String password=scanner.next();
            //创建保存账号和密码的符号Token
            UsernamePasswordToken token = new UsernamePasswordToken("lisi", "12");
            try {
                //对账号密码进行登录验证，验证失败会抛出异常
                subject.login(token);
                System.out.println("登录成功");
                //判断用户的权限
                if(subject.isPermitted("select-user")){
                    System.out.println("用户有查询系统用户的权限");
                }else{
                    System.out.println("没有查询权限");
                }
                if(subject.isPermitted("insert-user")){
                    System.out.println("用户有添加系统用户的权限");
                }else{
                    System.out.println("没有添加权限");
                }
                if(subject.isPermitted("select-order")){
                    System.out.println("用户有查询订单的权限");
                }else{
                    System.out.println("没有查询订单的权限");
                }
                if(subject.isPermitted("delete-user")){
                    System.out.println("用户有删除的权限");
                }else{
                    System.out.println("没有删除的权限");
                }
            } catch (AuthenticationException e) {
                e.printStackTrace();
                System.out.println("登录失败");

            }
            //注销用户
            subject.logout();
        }

    }


    @Test
    public void testShiroBaseMyRealm(){
        //创建安全管理器的工厂,参数是ini文件的路径
        Factory factory = new IniSecurityManagerFactory("classpath:shiro-3.ini");
        //获得安全管理器
        SecurityManager mgr = (SecurityManager) factory.getInstance();
        //设置安全管理器
        SecurityUtils.setSecurityManager(mgr);
        //创建Subject对象，用于调用用户的权限信息
        Subject subject = SecurityUtils.getSubject();
        //判断用户如果没有进行验证，就执行登录验证
        if(!subject.isAuthenticated()){
            //创建保存账号和密码的符号Token
            UsernamePasswordToken token = new UsernamePasswordToken("zhangsan", "123");
            try {
                //对账号密码进行登录验证，验证失败会抛出异常

                subject.login(token);
                System.out.println("登录成功");
                System.out.println("判断有没有admin"+subject.hasRole("admin"));
                System.out.println("判断有没有user"+subject.hasRole("user"));
                //判断用户的权限
                System.out.println("查询判断"+subject.isPermitted("select-user"));
                System.out.println("更新权限判断"+subject.isPermitted("update-user"));
                System.out.println("删除权限判断"+subject.isPermitted("delete-user"));
                System.out.println("插入权限判断"+subject.isPermitted("insert-user"));

            } catch (AuthenticationException e) {
                e.printStackTrace();
                System.out.println("登录失败");

            }
            //注销用户
            subject.logout();
        }

    }
}
