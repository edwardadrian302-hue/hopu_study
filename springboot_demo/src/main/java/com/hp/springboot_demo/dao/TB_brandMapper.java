package com.hp.springboot_demo.dao;

import com.hp.springboot_demo.bean.TB_brand;
import com.hp.springboot_demo.bean.TB_brandExample;
import java.util.List;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface TB_brandMapper {
    long countByExample(TB_brandExample example);

    int deleteByExample(TB_brandExample example);

    int deleteByPrimaryKey(Integer brandId);

    int insert(TB_brand record);

    int insertSelective(TB_brand record);

    List<TB_brand> selectByExample(TB_brandExample example);

    TB_brand selectByPrimaryKey(Integer brandId);

    int updateByExampleSelective(@Param("record") TB_brand record, @Param("example") TB_brandExample example);

    int updateByExample(@Param("record") TB_brand record, @Param("example") TB_brandExample example);

    int updateByPrimaryKeySelective(TB_brand record);

    int updateByPrimaryKey(TB_brand record);
}