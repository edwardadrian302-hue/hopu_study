package com.hp.springboot_demo.service.impl;


import com.hp.springboot_demo.bean.User;
import com.hp.springboot_demo.dao.UserMapper;
import com.hp.springboot_demo.service.IUserService2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

/**
 * User业务逻辑实现
 */
@Service
public class UserServiceImpl2 implements IUserService2 {

    @Autowired
    private UserMapper userMapper;

    @Transactional(propagation = Propagation.REQUIRED)
    public void insert1(){
        User user = new User();
        user.setUserName("内部事务");
        userMapper.insert2(user);
        throw new RuntimeException("异常");
    }

}
