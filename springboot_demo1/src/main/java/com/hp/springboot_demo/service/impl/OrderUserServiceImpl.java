package com.hp.springboot_demo.service.impl;

import com.hp.springboot_demo.bean.TB_order_user;
import com.hp.springboot_demo.bean.TB_order_userExample;
import com.hp.springboot_demo.dao.TB_order_userMapper;
import com.hp.springboot_demo.service.IOrderUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class OrderUserServiceImpl implements IOrderUserService {
    @Autowired
    private TB_order_userMapper order_userMapper;
    @Override
    public long countByExample(TB_order_userExample example) {
        return order_userMapper.countByExample(example);
    }

    @Override
    public int deleteByExample(TB_order_userExample example) {
        return order_userMapper.deleteByExample(example);
    }

    @Override
    public int deleteByPrimaryKey(Integer orderId) {
        return order_userMapper.deleteByPrimaryKey(orderId);
    }

    @Override
    public int insert(TB_order_user record) {
        return order_userMapper.insert(record);
    }

    @Override
    public int insertSelective(TB_order_user record) {
        return order_userMapper.insertSelective(record);
    }

    @Override
    public List<TB_order_user> selectByExample(TB_order_userExample example) {
        return order_userMapper.selectByExample(example);
    }

    @Override
    public TB_order_user selectByPrimaryKey(Integer orderId) {
        return order_userMapper.selectByPrimaryKey(orderId);
    }

    @Override
    public int updateByExampleSelective(TB_order_user record, TB_order_userExample example) {
        return order_userMapper.updateByExampleSelective(record, example);
    }

    @Override
    public int updateByExample(TB_order_user record, TB_order_userExample example) {
        return order_userMapper.updateByExample(record, example);
    }

    @Override
    public int updateByPrimaryKeySelective(TB_order_user record) {
        return order_userMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(TB_order_user record) {
        return order_userMapper.updateByPrimaryKey(record);
    }
}
