package com.hp.springboot_demo.dao;

import com.hp.springboot_demo.bean.TB_user;
import com.hp.springboot_demo.bean.TB_userExample;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TB_userMapper {
    long countByExample(TB_userExample example);

    int deleteByExample(TB_userExample example);

    int deleteByPrimaryKey(Integer userId);

    int insert(TB_user record);

    int insertSelective(TB_user record);

    List<TB_user> selectByExample(TB_userExample example);

    TB_user selectByPrimaryKey(Integer userId);

    int updateByExampleSelective(@Param("record") TB_user record, @Param("example") TB_userExample example);

    int updateByExample(@Param("record") TB_user record, @Param("example") TB_userExample example);

    int updateByPrimaryKeySelective(TB_user record);

    int updateByPrimaryKey(TB_user record);
}