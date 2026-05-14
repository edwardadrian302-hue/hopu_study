package com.hp.springboot_demo.service.impl;

import com.hp.springboot_demo.bean.TB_address;
import com.hp.springboot_demo.bean.TB_addressExample;
import com.hp.springboot_demo.dao.TB_addressMapper;
import com.hp.springboot_demo.service.IAddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class AddressServiceImpl implements IAddressService {
    @Autowired
    private TB_addressMapper addressMapper;
    @Override
    public long countByExample(TB_addressExample example) {
        return addressMapper.countByExample(example);
    }

    @Override
    public int deleteByExample(TB_addressExample example) {
        return addressMapper.deleteByExample(example);
    }

    @Override
    public int deleteByPrimaryKey(Integer addressId) {
        return addressMapper.deleteByPrimaryKey(addressId);
    }

    @Override
    public int insert(TB_address record) {
        return addressMapper.insert(record);
    }

    @Override
    public int insertSelective(TB_address record) {
        return addressMapper.insertSelective(record);
    }

    @Override
    public List<TB_address> selectByExample(TB_addressExample example) {
        return addressMapper.selectByExample(example);
    }

    @Override
    public TB_address selectByPrimaryKey(Integer addressId) {
        return addressMapper.selectByPrimaryKey(addressId);
    }

    @Override
    public int updateByExampleSelective(TB_address record, TB_addressExample example) {
        return addressMapper.updateByExampleSelective(record, example);
    }

    @Override
    public int updateByExample(TB_address record, TB_addressExample example) {
        return addressMapper.updateByExample(record, example);
    }

    @Override
    public int updateByPrimaryKeySelective(TB_address record) {
        return addressMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(TB_address record) {
        return addressMapper.updateByPrimaryKey(record);
    }
}
