package com.hopu.ssm_demo;

import com.hopu.ssm_demo.dao.UserMapper;
import com.hopu.ssm_demo.entity.User;
import com.hopu.ssm_demo.entity.UserExample;
import com.hopu.ssm_demo.service.IUserService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import java.util.List;

//配置JUnit版本
@RunWith(SpringJUnit4ClassRunner.class)
//指定配置文件
@ContextConfiguration(locations = "classpath:spring.xml")
public class UserMapperTest {

    //依赖注入
    @Autowired
    private UserMapper userMapper;

    @Test
    public void testUserSelect(){
        UserExample userExample = new UserExample();
        UserExample.Criteria criteria = userExample.createCriteria()
                .andUserNameEqualTo("wangwu")
                .andUserPasswordEqualTo("123456");
        userExample.or(criteria);
        List<User> users = userMapper.selectByExample(userExample);

        System.out.println(users);
    }

    @Autowired
    private IUserService userService;

    @Test
    public void testUserUpdate(){
        User user = userService.selectById(3);
        user.setUserAddress("山山水水");
        userService.update(user);
        System.out.println(user);
    }

    @Test
    public void test(){
        String str1 = "通话";
        String str2 = "重地";
        System. out. println(String. format("str1：%d | str2：%d", str1. hashCode(),str2. hashCode())); System. out. println(str1. equals(str2));

    }
}
