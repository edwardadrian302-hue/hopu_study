package com.hp.springboot_demo.service;


import com.hp.springboot_demo.bean.User;

import java.util.List;

/**
 * 用户业务逻辑接口
 */
public interface IUserService {

    void insert(User user);
    void delete(long userId);
    void update(User user);
    User selectById(long userId);
    List<User> selectAll();

    void insertTest();

    void insert2();
}
