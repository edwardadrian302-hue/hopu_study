package com.hp.springboot_demo.service;

import com.hp.springboot_demo.bean.TB_detail_type;
import com.hp.springboot_demo.bean.TB_detail_typeExample;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface IDetailType {
    long countByExample(TB_detail_typeExample example);

    int deleteByExample(TB_detail_typeExample example);

    int deleteByPrimaryKey(Integer detailTypeId);

    int insert(TB_detail_type record);

    int insertSelective(TB_detail_type record);

    List<TB_detail_type> selectByExample(TB_detail_typeExample example);

    TB_detail_type selectByPrimaryKey(Integer detailTypeId);

    int updateByExampleSelective(@Param("record") TB_detail_type record, @Param("example") TB_detail_typeExample example);

    int updateByExample(@Param("record") TB_detail_type record, @Param("example") TB_detail_typeExample example);

    int updateByPrimaryKeySelective(TB_detail_type record);

    int updateByPrimaryKey(TB_detail_type record);
}
