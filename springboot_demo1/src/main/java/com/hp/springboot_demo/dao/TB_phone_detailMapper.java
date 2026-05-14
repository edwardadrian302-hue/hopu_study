package com.hp.springboot_demo.dao;

import com.hp.springboot_demo.bean.TB_phone_detail;
import com.hp.springboot_demo.bean.TB_phone_detailExample;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TB_phone_detailMapper {
    long countByExample(TB_phone_detailExample example);

    int deleteByExample(TB_phone_detailExample example);

    int deleteByPrimaryKey(Integer phoneDetailId);

    int insert(TB_phone_detail record);

    int insertSelective(TB_phone_detail record);

    List<TB_phone_detail> selectByExample(TB_phone_detailExample example);

    TB_phone_detail selectByPrimaryKey(Integer phoneDetailId);

    int updateByExampleSelective(@Param("record") TB_phone_detail record, @Param("example") TB_phone_detailExample example);

    int updateByExample(@Param("record") TB_phone_detail record, @Param("example") TB_phone_detailExample example);

    int updateByPrimaryKeySelective(TB_phone_detail record);

    int updateByPrimaryKey(TB_phone_detail record);

}