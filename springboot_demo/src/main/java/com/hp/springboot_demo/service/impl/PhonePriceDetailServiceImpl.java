package com.hp.springboot_demo.service.impl;

import com.hp.springboot_demo.bean.TB_phone_price_detail;
import com.hp.springboot_demo.bean.TB_phone_price_detailExample;
import com.hp.springboot_demo.dao.TB_phone_price_detailMapper;
import com.hp.springboot_demo.service.IPhonePriceDetail;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PhonePriceDetailServiceImpl implements IPhonePriceDetail {
    @Autowired
    private TB_phone_price_detailMapper phonePriceDetail;
    @Override
    public long countByExample(TB_phone_price_detailExample example) {
        return phonePriceDetail.countByExample(example);
    }

    @Override
    public int deleteByExample(TB_phone_price_detailExample example) {
        return phonePriceDetail.deleteByExample(example);
    }

    @Override
    public int deleteByPrimaryKey(Integer phonePriceDetailId) {
        return phonePriceDetail.deleteByPrimaryKey(phonePriceDetailId);
    }

    @Override
    public int insert(TB_phone_price_detail record) {
        return phonePriceDetail.insert(record);
    }

    @Override
    public int insertSelective(TB_phone_price_detail record) {
        return phonePriceDetail.insertSelective(record);
    }

    @Override
    public List<TB_phone_price_detail> selectByExample(TB_phone_price_detailExample example) {
        return phonePriceDetail.selectByExample(example);
    }

    @Override
    public List<Integer> selectDetailByPhone(int pid){
        return phonePriceDetail.selectDetailByPhone(pid);
    }

    @Override
    public TB_phone_price_detail selectByPrimaryKey(Integer phonePriceDetailId) {
        return phonePriceDetail.selectByPrimaryKey(phonePriceDetailId);
    }

    @Override
    public int updateByExampleSelective(TB_phone_price_detail record, TB_phone_price_detailExample example) {
        return phonePriceDetail.updateByExampleSelective(record,example);
    }

    @Override
    public int updateByExample(TB_phone_price_detail record, TB_phone_price_detailExample example) {
        return phonePriceDetail.updateByExample(record, example);
    }

    @Override
    public int updateByPrimaryKeySelective(TB_phone_price_detail record) {
        return phonePriceDetail.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(TB_phone_price_detail record) {
        return phonePriceDetail.updateByPrimaryKey(record);
    }
}
