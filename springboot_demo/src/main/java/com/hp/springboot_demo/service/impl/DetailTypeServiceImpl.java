package com.hp.springboot_demo.service.impl;

import com.hp.springboot_demo.bean.TB_detail_type;
import com.hp.springboot_demo.bean.TB_detail_typeExample;
import com.hp.springboot_demo.dao.TB_detail_typeMapper;
import com.hp.springboot_demo.service.IDetailType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DetailTypeServiceImpl implements IDetailType {
    @Autowired
    private TB_detail_typeMapper detailType;
    @Override
    public long countByExample(TB_detail_typeExample example) {
        return detailType.countByExample(example);
    }

    @Override
    public int deleteByExample(TB_detail_typeExample example) {
        return detailType.deleteByExample(example);
    }

    @Override
    public int deleteByPrimaryKey(Integer detailTypeId) {
        return detailType.deleteByPrimaryKey(detailTypeId);
    }

    @Override
    public int insert(TB_detail_type record) {
        return detailType.insert(record);
    }

    @Override
    public int insertSelective(TB_detail_type record) {
        return detailType.insertSelective(record);
    }

    @Override
    public List<TB_detail_type> selectByExample(TB_detail_typeExample example) {
        return detailType.selectByExample(example);
    }

    @Override
    public TB_detail_type selectByPrimaryKey(Integer detailTypeId) {
        return detailType.selectByPrimaryKey(detailTypeId);
    }

    @Override
    public int updateByExampleSelective(TB_detail_type record, TB_detail_typeExample example) {
        return detailType.updateByExampleSelective(record, example);
    }

    @Override
    public int updateByExample(TB_detail_type record, TB_detail_typeExample example) {
        return detailType.updateByExample(record, example);
    }

    @Override
    public int updateByPrimaryKeySelective(TB_detail_type record) {
        return detailType.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(TB_detail_type record) {
        return detailType.updateByPrimaryKey(record);
    }
}
