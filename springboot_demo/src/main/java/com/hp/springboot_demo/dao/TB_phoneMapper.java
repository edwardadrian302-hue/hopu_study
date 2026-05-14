package com.hp.springboot_demo.dao;

import com.hp.springboot_demo.bean.TB_phone;
import com.hp.springboot_demo.bean.TB_phoneExample;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TB_phoneMapper {
    long countByExample(TB_phoneExample example);

    int deleteByExample(TB_phoneExample example);

    int deleteByPrimaryKey(Integer phoneId);

    int insert(TB_phone record);

    int insertSelective(TB_phone record);

    List<TB_phone> selectByExample(TB_phoneExample example);

    TB_phone selectByPrimaryKey(Integer phoneId);

    int updateByExampleSelective(@Param("record") TB_phone record, @Param("example") TB_phoneExample example);

    int updateByExample(@Param("record") TB_phone record, @Param("example") TB_phoneExample example);

    int updateByPrimaryKeySelective(TB_phone record);

    int updateByPrimaryKey(TB_phone record);

    List<TB_phone> selectLimit(@Param("start")int start,@Param("length")int length);

    List<TB_phone> selectLimitBrand(@Param("start")int start,@Param("length")int length,@Param("bid")int bid);

    List<TB_phone> selectLimitBrandName(@Param("start")int start,@Param("length")int length,@Param("bname")String bname);

}