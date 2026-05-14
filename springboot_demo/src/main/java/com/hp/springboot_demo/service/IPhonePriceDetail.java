package com.hp.springboot_demo.service;

import com.hp.springboot_demo.bean.TB_phone_price_detail;
import com.hp.springboot_demo.bean.TB_phone_price_detailExample;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface IPhonePriceDetail {
    long countByExample(TB_phone_price_detailExample example);

    int deleteByExample(TB_phone_price_detailExample example);

    int deleteByPrimaryKey(Integer phonePriceDetailId);

    int insert(TB_phone_price_detail record);

    int insertSelective(TB_phone_price_detail record);

    List<TB_phone_price_detail> selectByExample(TB_phone_price_detailExample example);

    TB_phone_price_detail selectByPrimaryKey(Integer phonePriceDetailId);

    int updateByExampleSelective(@Param("record") TB_phone_price_detail record, @Param("example") TB_phone_price_detailExample example);

    int updateByExample(@Param("record") TB_phone_price_detail record, @Param("example") TB_phone_price_detailExample example);

    int updateByPrimaryKeySelective(TB_phone_price_detail record);

    int updateByPrimaryKey(TB_phone_price_detail record);

    public List<Integer> selectDetailByPhone(int pid);
}
