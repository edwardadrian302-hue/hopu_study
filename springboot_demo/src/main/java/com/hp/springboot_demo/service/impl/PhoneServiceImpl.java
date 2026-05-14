package com.hp.springboot_demo.service.impl;

import com.hp.springboot_demo.bean.Page;
import com.hp.springboot_demo.bean.TB_phone;
import com.hp.springboot_demo.bean.TB_phoneExample;
import com.hp.springboot_demo.dao.TB_phoneMapper;
import com.hp.springboot_demo.service.IPhoneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PhoneServiceImpl implements IPhoneService {

    @Autowired
    private TB_phoneMapper phoneMapper;



    @Override
    public long countByExample(TB_phoneExample example) {
        return phoneMapper.countByExample(example);
    }

    @Override
    public int deleteByExample(TB_phoneExample example) {
        return phoneMapper.deleteByExample(example);
    }

    @Override
    public int deleteByPrimaryKey(Integer phoneId) {
        return phoneMapper.deleteByPrimaryKey(phoneId);
    }

    @Override
    public int insert(TB_phone record) {
        return phoneMapper.insert(record);
    }

    @Override
    public int insertSelective(TB_phone record) {
        return phoneMapper.insertSelective(record);
    }

    @Override
    public List<TB_phone> selectByExample(TB_phoneExample example) {
        return phoneMapper.selectByExample(example);
    }

    @Override
    public TB_phone selectByPrimaryKey(Integer phoneId) {
        return phoneMapper.selectByPrimaryKey(phoneId);
    }

    @Override
    public int updateByExampleSelective(TB_phone record, TB_phoneExample example) {
        return phoneMapper.updateByExampleSelective(record,example);
    }

    @Override
    public int updateByExample(TB_phone record, TB_phoneExample example) {
        return phoneMapper.updateByExample(record,example);
    }

    @Override
    public int updateByPrimaryKeySelective(TB_phone record) {
        return phoneMapper.updateByPrimaryKeySelective(record);
    }

    @Override
    public int updateByPrimaryKey(TB_phone record) {
        return phoneMapper.updateByPrimaryKey(record);
    }

    @Override
    public Page selectPhoneByPage(int pageNo) {
        //取得总的记录条数
        long l = phoneMapper.countByExample(null);
        //计算页面数
        int pageCount=(int)Math.ceil((l/(double) Page.PAGE_SIZE));
        //显示某个页面的数据
        List<TB_phone> tb_phones = phoneMapper.selectLimit((pageNo - 1) * Page.PAGE_SIZE, Page.PAGE_SIZE);
        Page page=new Page();
        page.setPageCount(pageCount);
        page.setPageData(tb_phones);
        page.setPageNo(pageNo);
        return page;
    }

    @Override
    public Page selectPhoneClass(int bid,int pageNo) {
        TB_phoneExample phoneExample=new TB_phoneExample();
        TB_phoneExample.Criteria criteria = phoneExample.createCriteria();
        criteria.andBrandIdEqualTo(bid);
        phoneExample.or(criteria);
//        List<TB_phone> tb_phones = phoneMapper.selectByExample(phoneExample);

        //取得总的记录条数
        long l = phoneMapper.countByExample(phoneExample);
//        System.out.println(l);
        //计算页面数
        int pageCount=(int)Math.ceil((l/(double) Page.PAGE_SIZE));

        //显示某个页面的数据
        List<TB_phone> tb_phones = phoneMapper.selectLimitBrand((pageNo - 1) * Page.PAGE_SIZE, Page.PAGE_SIZE,bid);
//        System.out.println(tb_phones);
        Page page=new Page();
        page.setPageCount(pageCount);
        page.setPageData(tb_phones);
        page.setPageNo(pageNo);
        System.out.println(page);
        return page;
    }


    @Override
    public Page selectPhoneBrandName(String bname, int pageNo) {
        TB_phoneExample phoneExample=new TB_phoneExample();
        TB_phoneExample.Criteria criteria = phoneExample.createCriteria();
        String Bname= "%"+bname+"%";
        criteria.andPhoneNameLike(Bname);
        phoneExample.or(criteria);



        //取得总的记录条数
        long l = phoneMapper.countByExample(phoneExample);
        System.out.println("总条数"+l);
        //计算页面数
        int pageCount=(int)Math.ceil((l/(double) Page.PAGE_SIZE));
        System.out.println("pageCount:"+pageCount);
        //显示某个页面的数据
        List<TB_phone> tb_phones = phoneMapper.selectLimitBrandName((pageNo - 1) * Page.PAGE_SIZE, Page.PAGE_SIZE,bname);
//        System.out.println(tb_phones);
        Page page=new Page();
        page.setPageCount(pageCount);
        page.setPageData(tb_phones);
        page.setPageNo(pageNo);
        System.out.println(page);
        return page;
    }


    @Override
    public long countPhoneByBrandName(String name) {
        TB_phoneExample phoneExample=new TB_phoneExample();
        TB_phoneExample.Criteria criteria = phoneExample.createCriteria();
        String bname="%"+name+"%";
        criteria.andPhoneNameLike(bname);
        return phoneMapper.countByExample(phoneExample);
    }

    @Override
    public long countPhoneAll() {
        return phoneMapper.countByExample(null);
    }

    @Override
    public long countPhoneByBrandId(int bid) {
        TB_phoneExample phoneExample=new TB_phoneExample();
        TB_phoneExample.Criteria criteria = phoneExample.createCriteria();
        criteria.andBrandIdEqualTo(bid);
        return phoneMapper.countByExample(phoneExample);
    }
}
