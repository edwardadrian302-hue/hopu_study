package com.hp.phone_admin.config;

import com.hp.phone_admin.realm.UserRealm;
import org.apache.shiro.authc.credential.HashedCredentialsMatcher;
import org.apache.shiro.mgt.SecurityManager;
import org.apache.shiro.spring.LifecycleBeanPostProcessor;
import org.apache.shiro.spring.security.interceptor.AuthorizationAttributeSourceAdvisor;
import org.apache.shiro.spring.web.ShiroFilterFactoryBean;
import org.apache.shiro.web.mgt.DefaultWebSecurityManager;
import org.springframework.aop.framework.autoproxy.DefaultAdvisorAutoProxyCreator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Shiro配置类
 */
//@Configuration   用于定义配置类，该类的各个方法返回各种对象实现系统的配置
@Configuration
public class ShiroConfig {
    //返回密码匹配器
    @Bean
    public HashedCredentialsMatcher hashedCredentialsMatcher(){
        //创建匹配器
        HashedCredentialsMatcher matcher=new HashedCredentialsMatcher();
        //设置加密算法
        matcher.setHashAlgorithmName("md5");
        //设置加密的次数
        matcher.setHashIterations(2);
        //设置密文是16进制编码   false是base64编码
        matcher.setStoredCredentialsHexEncoded(true);
        return matcher;
    }

    //返回自定义Realm
    @Bean
    public UserRealm userRealm(){
        UserRealm  userRealm = new UserRealm();
        //设置密码匹配器
        userRealm.setCredentialsMatcher(hashedCredentialsMatcher());
        //取消缓存
        userRealm.setCachingEnabled(false);
        return userRealm;
    }

    //返回安全管理器
    @Bean
    public SecurityManager securityManager(){
        //创建Web项目的安全管理器
        DefaultWebSecurityManager securityManager=new DefaultWebSecurityManager();
        //设施Realm数据
        securityManager.setRealm(userRealm());
        return securityManager;
    }

    //通过过滤器对象
    @Bean
    public ShiroFilterFactoryBean shiroFilterFactoryBean(SecurityManager securityManager){
        ShiroFilterFactoryBean factoryBean = new ShiroFilterFactoryBean();
        //配置安全管理器
        factoryBean.setSecurityManager(securityManager);

        //配置登录URL，登录失败自动进行跳转
        factoryBean.setLoginUrl("login.html");

        //配置授权失败URL
        factoryBean.setUnauthorizedUrl("failed.html");

        //配置拦截规则，不拦截在前面，拦截在后面
        Map<String,String> map=new LinkedHashMap<>();

        //anon表示不拦截   authc表示拦截
        map.put("/login.html","anon");
        map.put("/register.html","anon");
        map.put("/failed.html","anon");
        map.put("/user/login","anon");
        map.put("/user/register","anon");
        map.put("/static/**","anon");
        //拦截其余的所有资源
        //map.put("/**","authc");
        //配置拦截规则
        factoryBean.setFilterChainDefinitionMap(map);
        return factoryBean;
    }

    //------下面的配置用于启动@RequiresRoles   和@RequiresPermissions  注解
    //------基于Spring AOP扫描实现
    //配置后置处理器
    @Bean
    public LifecycleBeanPostProcessor lifecycleBeanPostProcessor(){
        return new LifecycleBeanPostProcessor();
    }

    //
    @Bean
    @DependsOn({"lifecycleBeanPostProcessor"})
    public DefaultAdvisorAutoProxyCreator defaultAdvisorAutoProxyCreator(){
        DefaultAdvisorAutoProxyCreator creator = new DefaultAdvisorAutoProxyCreator();
        creator.setProxyTargetClass(true);
        return creator;
    }

    @Bean
    public AuthorizationAttributeSourceAdvisor authorizationAttributeSourceAdvisor(){
        AuthorizationAttributeSourceAdvisor advisor=
                new AuthorizationAttributeSourceAdvisor();
        advisor.setSecurityManager(securityManager());
        return advisor;
    }
}
