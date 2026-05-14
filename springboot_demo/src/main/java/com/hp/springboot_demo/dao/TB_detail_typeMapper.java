package com.hp.springboot_demo.dao;

import com.hp.springboot_demo.bean.TB_detail_type;
import com.hp.springboot_demo.bean.TB_detail_typeExample;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TB_detail_typeMapper {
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