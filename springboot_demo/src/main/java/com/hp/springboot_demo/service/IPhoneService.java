package com.hp.springboot_demo.service;

import com.hp.springboot_demo.bean.Page;
import com.hp.springboot_demo.bean.TB_phone;
import com.hp.springboot_demo.bean.TB_phoneExample;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface IPhoneService {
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

    Page selectPhoneByPage(int pageNo);

    //根据品牌ID查询
    Page selectPhoneClass(int bid,int pageNo);

    //根据品牌ID查询的记录条数
    long countPhoneByBrandId(int bid);

    //根据输入的名字进行模糊查询
    Page selectPhoneBrandName(String bname,int pageNo);

    //根据品牌name查询的记录条数
    long countPhoneByBrandName(String name);

    long countPhoneAll();
}
