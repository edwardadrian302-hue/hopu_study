package com.hp.springboot_demo.dao;

import com.hp.springboot_demo.bean.TB_order_user;
import com.hp.springboot_demo.bean.TB_order_userExample;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TB_order_userMapper {
    long countByExample(TB_order_userExample example);

    int deleteByExample(TB_order_userExample example);

    int deleteByPrimaryKey(Integer orderId);

    int insert(TB_order_user record);

    int insertSelective(TB_order_user record);

    List<TB_order_user> selectByExample(TB_order_userExample example);

    TB_order_user selectByPrimaryKey(Integer orderId);

    int updateByExampleSelective(@Param("record") TB_order_user record, @Param("example") TB_order_userExample example);

    int updateByExample(@Param("record") TB_order_user record, @Param("example") TB_order_userExample example);

    int updateByPrimaryKeySelective(TB_order_user record);

    int updateByPrimaryKey(TB_order_user record);
}