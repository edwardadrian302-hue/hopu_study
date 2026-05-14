package com.hp.phone_admin.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hp.phone_admin.bean.User;
import org.springframework.stereotype.Repository;

@Repository
public interface UserMapper extends BaseMapper<User> {
}
