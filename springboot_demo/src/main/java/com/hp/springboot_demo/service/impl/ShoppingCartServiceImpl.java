package com.hp.springboot_demo.service.impl;

import com.hp.springboot_demo.bean.TB_shoppingcar;
import com.hp.springboot_demo.bean.TB_shoppingcarExample;
import com.hp.springboot_demo.dao.TB_shoppingcarMapper;
import com.hp.springboot_demo.service.IShoppingCartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ShoppingCartServiceImpl implements IShoppingCartService {
    @Autowired
    private TB_shoppingcarMapper shoppingcarMapper;
    @Override
    public long countByExample(TB_shoppingcarExample example) {
        return shoppingcarMapper.countByExample(example);
    }

    @Override
    public int deleteByExample(TB_shoppingcarExample example) {
        return shoppingcarMapper.deleteByExample(example);
    }

    @Override
    public int deleteByPrimaryKey(Integer shoppingcarId) {
        return shoppingcarMapper.deleteByPrimaryKey(shoppingcarId);
    }

    @Override
    public int insert(TB_shoppingcar record) {
        return shoppingcarMapper.insert(record);
    }

    @Override
    public int insertSelective(TB_shoppingcar record) {
        return shoppingcarMapper.insertSelective(record);
    }

    @Override
    public List<TB_shoppingcar> selectByExample(TB_shoppingcarExample example) {
        return shoppingcarMapper.selectByExample(example);
    }

    @Override
    public TB_shoppingcar selectByPrimaryKey(Integer shoppingcarId) {
        return shoppingcarMapper.selectByPrimaryKey(shoppingcarId);
    }

    @Override
    public int updateByExampleSelective(TB_shoppingcar record, TB_shoppingcarExample example) {
        return shoppingcarMapper.updateByExampleSelective(record, example);
    }

    @Override
    public int updateByExample(TB_shoppingcar record, TB_shoppingcarExample example) {
        return shoppingcarMapper.updateByExample(record, example);
    }

    @Override
    public int updateByPrimaryKeySelective(TB_shoppingcar record) {
        return shoppingcarMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(TB_shoppingcar record) {
        return shoppingcarMapper.updateByPrimaryKey(record);
    }

    @Override
    public int sumPrice() {
        return shoppingcarMapper.sumPrice();
    }
}
