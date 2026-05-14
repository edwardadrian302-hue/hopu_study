package com.hp.springboot_demo.service.impl;

import com.hp.springboot_demo.bean.TB_user;
import com.hp.springboot_demo.bean.TB_userExample;
import com.hp.springboot_demo.dao.TB_userMapper;
import com.hp.springboot_demo.service.ITBUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TBUserServiceImpl implements ITBUserService {
    @Autowired
    private TB_userMapper userMapper;
    @Override
    public long countByExample(TB_userExample example) {
        return userMapper.countByExample(example);
    }

    @Override
    public int deleteByExample(TB_userExample example) {
        return userMapper.deleteByExample(example);
    }

    @Override
    public int deleteByPrimaryKey(Integer userId) {
        return userMapper.deleteByPrimaryKey(userId);
    }

    @Override
    public int insert(TB_user record) {
        return userMapper.insert(record);
    }

    @Override
    public int insertSelective(TB_user record) {
        return userMapper.insertSelective(record);
    }

    @Override
    public List<TB_user> selectByExample(TB_userExample example) {
        return userMapper.selectByExample(example);
    }

    @Override
    public TB_user selectByPrimaryKey(Integer userId) {
        return userMapper.selectByPrimaryKey(userId);
    }

    @Override
    public int updateByExampleSelective(TB_user record, TB_userExample example) {
        return userMapper.updateByExampleSelective(record, example);
    }

    @Override
    public int updateByExample(TB_user record, TB_userExample example) {
        return userMapper.updateByExample(record, example);
    }

    @Override
    public int updateByPrimaryKeySelective(TB_user record) {
        return userMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(TB_user record) {
        return userMapper.updateByPrimaryKey(record);
    }
}
