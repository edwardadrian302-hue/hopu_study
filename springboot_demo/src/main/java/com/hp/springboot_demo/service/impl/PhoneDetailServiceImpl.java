package com.hp.springboot_demo.service.impl;

import com.hp.springboot_demo.bean.TB_phone_detail;
import com.hp.springboot_demo.bean.TB_phone_detailExample;
import com.hp.springboot_demo.dao.TB_phone_detailMapper;
import com.hp.springboot_demo.service.IPhoneDetail;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PhoneDetailServiceImpl implements IPhoneDetail {
    @Autowired
    private TB_phone_detailMapper phoneDetailMapper;

    @Override
    public long countByExample(TB_phone_detailExample example) {
        return phoneDetailMapper.countByExample(example);
    }

    @Override
    public int deleteByExample(TB_phone_detailExample example) {
        return phoneDetailMapper.deleteByExample(example);
    }

    @Override
    public int deleteByPrimaryKey(Integer phoneDetailId) {
        return phoneDetailMapper.deleteByPrimaryKey(phoneDetailId);
    }

    @Override
    public int insert(TB_phone_detail record) {
        return phoneDetailMapper.insert(record);
    }

    @Override
    public int insertSelective(TB_phone_detail record) {
        return phoneDetailMapper.insertSelective(record);
    }

    @Override
    public List<TB_phone_detail> selectByExample(TB_phone_detailExample example) {
        return phoneDetailMapper.selectByExample(example);
    }

    @Override
    public TB_phone_detail selectByPrimaryKey(Integer phoneDetailId) {
        return phoneDetailMapper.selectByPrimaryKey(phoneDetailId);
    }

    @Override
    public int updateByExampleSelective(TB_phone_detail record, TB_phone_detailExample example) {
        return phoneDetailMapper.updateByExampleSelective(record, example);
    }

    @Override
    public int updateByExample(TB_phone_detail record, TB_phone_detailExample example) {
        return updateByExample(record, example);
    }

    @Override
    public int updateByPrimaryKeySelective(TB_phone_detail record) {
        return phoneDetailMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(TB_phone_detail record) {
        return phoneDetailMapper.updateByPrimaryKey(record);
    }
}
