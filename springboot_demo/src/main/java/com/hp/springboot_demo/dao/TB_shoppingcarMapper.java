package com.hp.springboot_demo.dao;

import com.hp.springboot_demo.bean.TB_shoppingcar;
import com.hp.springboot_demo.bean.TB_shoppingcarExample;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TB_shoppingcarMapper {
    long countByExample(TB_shoppingcarExample example);

    int deleteByExample(TB_shoppingcarExample example);

    int deleteByPrimaryKey(Integer shoppingcarId);

    int insert(TB_shoppingcar record);

    int insertSelective(TB_shoppingcar record);

    List<TB_shoppingcar> selectByExample(TB_shoppingcarExample example);

    TB_shoppingcar selectByPrimaryKey(Integer shoppingcarId);

    int updateByExampleSelective(@Param("record") TB_shoppingcar record, @Param("example") TB_shoppingcarExample example);

    int updateByExample(@Param("record") TB_shoppingcar record, @Param("example") TB_shoppingcarExample example);

    int updateByPrimaryKeySelective(TB_shoppingcar record);

    int updateByPrimaryKey(TB_shoppingcar record);

    int sumPrice();
}