package com.hp.springboot_demo.dao;

import com.hp.springboot_demo.bean.TB_comment;
import com.hp.springboot_demo.bean.TB_commentExample;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TB_commentMapper {
    long countByExample(TB_commentExample example);

    int deleteByExample(TB_commentExample example);

    int deleteByPrimaryKey(Integer commentId);

    int insert(TB_comment record);

    int insertSelective(TB_comment record);

    List<TB_comment> selectByExample(TB_commentExample example);

    TB_comment selectByPrimaryKey(Integer commentId);

    int updateByExampleSelective(@Param("record") TB_comment record, @Param("example") TB_commentExample example);

    int updateByExample(@Param("record") TB_comment record, @Param("example") TB_commentExample example);

    int updateByPrimaryKeySelective(TB_comment record);

    int updateByPrimaryKey(TB_comment record);
}