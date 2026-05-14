package com.hp.springboot_demo.service.impl;

import com.hp.springboot_demo.bean.TB_brand;
import com.hp.springboot_demo.bean.TB_brandExample;
import com.hp.springboot_demo.dao.TB_brandMapper;
import com.hp.springboot_demo.service.IBrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BrandServiceImpl implements IBrandService {

    @Autowired
    private TB_brandMapper brandMapper;

    @Override
    public long countByExample(TB_brandExample example) {
        return brandMapper.countByExample(example);
    }

    @Override
    public int deleteByPrimaryKey(Integer brandId) {
        return brandMapper.deleteByPrimaryKey(brandId);
    }

    @Override
    public int insert(TB_brand record) {
        return brandMapper.insert(record);
    }

    @Override
    public List<TB_brand> selectByExample(TB_brandExample example) {
        return brandMapper.selectByExample(example);
    }

    @Override
    public TB_brand selectByPrimaryKey(Integer brandId) {
        return brandMapper.selectByPrimaryKey(brandId);
    }

    @Override
    public int updateByPrimaryKeySelective(TB_brand record) {
        return brandMapper.updateByPrimaryKeySelective(record);
    }


    public void test(){
        System.out.println(brandMapper);
    }
    public static void main(String[] args) {
        new BrandServiceImpl().test();
    }
}
