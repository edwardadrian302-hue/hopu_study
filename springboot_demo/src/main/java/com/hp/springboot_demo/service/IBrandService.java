package com.hp.springboot_demo.service;

import com.hp.springboot_demo.bean.TB_brand;
import com.hp.springboot_demo.bean.TB_brandExample;

import java.util.List;

public interface IBrandService {
    long countByExample(TB_brandExample example);

    int deleteByPrimaryKey(Integer brandId);

    int insert(TB_brand record);

    List<TB_brand> selectByExample(TB_brandExample example);

    TB_brand selectByPrimaryKey(Integer brandId);

    int updateByPrimaryKeySelective(TB_brand record);


}
