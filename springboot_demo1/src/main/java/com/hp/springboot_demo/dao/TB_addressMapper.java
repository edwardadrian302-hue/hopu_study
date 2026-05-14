package com.hp.springboot_demo.dao;

import com.hp.springboot_demo.bean.TB_address;
import com.hp.springboot_demo.bean.TB_addressExample;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TB_addressMapper {
    long countByExample(TB_addressExample example);

    int deleteByExample(TB_addressExample example);

    int deleteByPrimaryKey(Integer addressId);

    int insert(TB_address record);

    int insertSelective(TB_address record);

    List<TB_address> selectByExample(TB_addressExample example);

    TB_address selectByPrimaryKey(Integer addressId);

    int updateByExampleSelective(@Param("record") TB_address record, @Param("example") TB_addressExample example);

    int updateByExample(@Param("record") TB_address record, @Param("example") TB_addressExample example);

    int updateByPrimaryKeySelective(TB_address record);

    int updateByPrimaryKey(TB_address record);
}