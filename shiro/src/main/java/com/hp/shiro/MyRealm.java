package com.hp.shiro;

import org.apache.shiro.authc.*;
import org.apache.shiro.authz.AuthorizationInfo;
import org.apache.shiro.authz.SimpleAuthorizationInfo;
import org.apache.shiro.crypto.hash.SimpleHash;
import org.apache.shiro.realm.AuthorizingRealm;
import org.apache.shiro.subject.PrincipalCollection;
import org.apache.shiro.util.ByteSource;

import java.util.HashSet;
import java.util.Set;

public class MyRealm extends AuthorizingRealm {
    /**
     * 返回授权信息，用户登陆后具有哦哪些角色和权限
     * @param principalCollection
     * @return
     */
    @Override
    protected AuthorizationInfo doGetAuthorizationInfo(PrincipalCollection principalCollection) {
        String username = principalCollection.getPrimaryPrincipal().toString();
        System.out.println("当前用户名是："+username);
        SimpleAuthorizationInfo info = new SimpleAuthorizationInfo();
        Set<String> roles=new HashSet<>();
        roles.add("user");
        roles.add("admin");
        info.setRoles(roles);

        Set<String> permissions=new HashSet<>();
        permissions.add("select-user");
//        permissions.add("update-user");
//        permissions.add("delete-user");
//        permissions.add("insert-user");
        info.setStringPermissions(permissions);
        return info;
    }

    /**
     * 返回验证信息，指定用户进行登录验证
     * @param authenticationToken
     * @return
     * @throws AuthenticationException
     */
    @Override
    protected AuthenticationInfo doGetAuthenticationInfo(AuthenticationToken authenticationToken) throws AuthenticationException {
       //获得用户输入的账号和密码
        String username=authenticationToken.getPrincipal().toString();
        String password=authenticationToken.getCredentials().toString();
        System.out.println("用户名："+username);
        System.out.println("密码："+password);
        if(!"zhangsan".equals(username)){
            throw new UnknownAccountException("用户名输入错误");
        }
        //返回验证信息，包括正确的账号和密码，由Shiro框架进行验证
        //四个参数：1）账户名 2）密码 3）盐 4）realm的名称
        //实现密码加密加盐，模拟数据库的加密密码
        String pwd = new SimpleHash("md5",password, ByteSource.Util.bytes("hello"), 5).toString();
        return new SimpleAuthenticationInfo("zhangsan","123",ByteSource.Util.bytes("hello"),getName());
       // return new SimpleAuthenticationInfo("zhangsan",password,null,getName());
    }
}
