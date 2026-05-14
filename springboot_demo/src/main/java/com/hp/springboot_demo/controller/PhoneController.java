package com.hp.springboot_demo.controller;

import com.hp.springboot_demo.bean.*;
import com.hp.springboot_demo.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Controller
@CrossOrigin
@RequestMapping("phone")
public class PhoneController {
    //品牌对象
    @Autowired
    private IBrandService brandService;
    //手机对象
    @Autowired
    private IPhoneService phoneService;
    //属性类型
    @Autowired
    private IDetailType detailType;
    //属性值
    @Autowired
    private IPhoneDetail phoneDetail;
    //连接手机和属性值
    @Autowired
    private IPhonePriceDetail phonePriceDetail;


    //查询所有
    @GetMapping("page/{pageNo}")
    @ResponseBody
    public JsonResult selectPhoneByPage(@PathVariable("pageNo")int pageNo){
        if(pageNo==0){
            pageNo=1;
        }
        Page page = phoneService.selectPhoneByPage(pageNo);
        return new JsonResult(200,"success",page);
    }

    //品牌ID查询
    @GetMapping("type/bid/{bid}/pageNo/{pageNo}")
    @ResponseBody
    public JsonResult selectPhoneClass(@PathVariable("bid")int bid,@PathVariable("pageNo")int pageNo){
        if(pageNo==0){
            pageNo=1;
        }
        Page page = phoneService.selectPhoneClass(bid, pageNo);
        return new JsonResult(200,"success",page);
    }


    //品牌name查询
    @GetMapping("typename/bname/{bname}/pageNo/{pageNo}")
    @ResponseBody
    public JsonResult selectPhoneBrandName(@PathVariable("bname")String bname,@PathVariable("pageNo")int pageNo){
        if(pageNo==0){
            pageNo=1;
        }
        Page page = phoneService.selectPhoneBrandName(bname, pageNo);
        return new JsonResult(200,"success",page);
    }


    @GetMapping("countAll")
    @ResponseBody
    public JsonResult countPhoneAll(){
        long num = phoneService.countPhoneAll();
        return new JsonResult(200,"success",num);
    }

    @GetMapping("countId/{bid}")
    @ResponseBody
    public JsonResult countPhoneBrandById(@PathVariable("bid")int bid){
        long num = phoneService.countPhoneByBrandId(bid);
        return new JsonResult(200,"success",num);
    }

    @GetMapping("countName/{bname}")
    @ResponseBody
    public JsonResult countPhoneBrandByName(@PathVariable("bname")String bname){
        long num = phoneService.countPhoneByBrandName(bname);
        return new JsonResult(200,"success",num);
    }

    @GetMapping("one/{pid}")
    @ResponseBody
    public JsonResult selectPhoneOne(@PathVariable("pid")int pid){
        TB_phone tb_phone = phoneService.selectByPrimaryKey(pid);
        return new JsonResult(200,"success",tb_phone);
    }


    @GetMapping("oneBrand/{pid}")
    @ResponseBody
    public JsonResult selectBrandOne(@PathVariable("pid")int pid){
        TB_phone tb_phone = phoneService.selectByPrimaryKey(pid);
        TB_brand tb_brand = brandService.selectByPrimaryKey(tb_phone.getBrandId());
        return new JsonResult(200,"success",tb_brand);
    }

//
//    //属性
//    List<TB_detail_type> detailTypeList=new ArrayList<>();
//    //属性值
//    List<TB_phone_detail> listDetail=new ArrayList<>();
//    //连接桥梁
//    List<TB_phone_price_detail> tb_phone_price_details=new ArrayList<>();


    @GetMapping("detail1/{pid}")
    @ResponseBody
    public JsonResult selectAttributeValue(@PathVariable("pid")int pid){
//        System.out.println("进入");
        //存储TB_detail_type
        List<TB_phone_detail>  nice=new ArrayList<>();
        List<TB_phone_detail> listDetail=oko(pid);
        TB_detail_typeExample example=new TB_detail_typeExample();
        TB_detail_typeExample.Criteria criteria = example.createCriteria();
        criteria.andDetailTypePageNumEqualTo(1);
        example.or(criteria);
        List<TB_detail_type> tb_detail_types = detailType.selectByExample(example);
        //存储detail_type的id  条件是detail_type_page_num=1
        List<Integer>  intList=new ArrayList<>();
        for(TB_detail_type type:tb_detail_types){
            intList.add(type.getDetailTypeId());
        }

        for(TB_phone_detail ok:listDetail){
            for(Integer i:intList){
                if( ok.getDetailTypeId()==i){
                 nice.add(ok);
                }
            }

        }
        //System.out.println(nice);
        Page page=new Page();
        page.setPageData(nice);
        return new JsonResult(200,"success",nice);

    }


    public List<TB_phone_detail> oko(int pid){
        //属性值
        List<TB_phone_detail> listDetail=new ArrayList<>();
        TB_phone_price_detailExample example=new TB_phone_price_detailExample();
        TB_phone_price_detailExample.Criteria criteria = example.createCriteria();
        criteria.andPhoneIdEqualTo(pid);
        example.or(criteria);
        List<TB_phone_price_detail> tb_phone_price_details = phonePriceDetail.selectByExample(example);
        for(TB_phone_price_detail ok:tb_phone_price_details){
            TB_phone_detail tb_phone_detail = phoneDetail.selectByPrimaryKey(ok.getPhoneDetailId());
            listDetail.add(tb_phone_detail);
        }
        return listDetail;
    }

//    @GetMapping("attribute")
//    @ResponseBody
//    public JsonResult selectAttribute() {
//        //属性值
//        List<TB_phone_detail> listDetail=new ArrayList<>();
//
//        Set<Integer> set=new LinkedHashSet<>();
//        for(TB_phone_detail ok:listDetail){
//            set.add(ok.getDetailTypeId());
//        }
//        for(Integer ok:set){
//            detailTypeList.add(detailType.selectByPrimaryKey(ok)) ;
//        }
//        //detailTypeList.
//        Page page=new Page();
//        page.setPageData(detailTypeList);
//        return new JsonResult(200,"success",page);
//    }

    //page
    @GetMapping("attribute/pid/{pid}/pageNo/{pageNo}")
    @ResponseBody
    public JsonResult selectPhoneMake(@PathVariable("pid")int pid,@PathVariable("pageNo")int pageNo) {
        //通过手机ID获得手机细节集合
        List<TB_phone_detail> listDetail = oko(pid);
        //System.out.println(listDetail);
        //存储属性类别
        List<TB_detail_type> detailTypeList=new ArrayList<>();
        //通过去重，获得相应的手机属性
        Set<Integer> set=new LinkedHashSet<>();
        for(TB_phone_detail ok:listDetail){
            set.add(ok.getDetailTypeId());
        }
        for(Integer ok:set){
            detailTypeList.add(detailType.selectByPrimaryKey(ok)) ;
        }

//        System.out.println(listDetail);
//        System.out.println("==========================");
//        System.out.println(detailTypeList);
        List<PhoneMake> phoneMakes=new ArrayList<>();
        //获得属性，及其属性值
        for(TB_detail_type type:detailTypeList){
            if(type.getDetailTypePageNum()==pageNo) {
                PhoneMake phoneMake = new PhoneMake();
                phoneMake.setType(type.getDetailTypeName());
                for (TB_phone_detail detail : listDetail) {
                    if (type.getDetailTypeId() == detail.getDetailTypeId()) {
                        //System.out.println(detail.getDetailTypeId());
                        TB_phone_price_detailExample phone_price_detailExample=new TB_phone_price_detailExample();
                        TB_phone_price_detailExample.Criteria criteria = phone_price_detailExample.createCriteria();
                        criteria.andPhoneDetailIdEqualTo(detail.getPhoneDetailId()).andPhoneIdEqualTo(pid);
                        List<TB_phone_price_detail> tb_phone_price_details = phonePriceDetail.selectByExample(phone_price_detailExample);
                        //System.out.println(tb_phone_price_details);
                        TB_phone_price_detail tb_phone_price_detail = tb_phone_price_details.get(0);
                        //System.out.println(tb_phone_price_detail.getPhoneDetailPrice());
                        phoneMake.getTypeValue().add(new AttributePrice(detail,tb_phone_price_detail.getPhoneDetailPrice()));

                        //System.out.println(tb_phone_price_detail.getPhoneDetailPrice());
                        PhoneMake.x++;
                        phoneMake.setXlist(PhoneMake.x);
                    }
                }
                phoneMakes.add(phoneMake);
            }
        }
        //System.out.println(phoneMakes);
        Page page=new Page();
        page.setPageData(phoneMakes);
        return new JsonResult(200,"success",page);
    }



    //page1
       @GetMapping("attribute1/{pid}")
    @ResponseBody
    public JsonResult selectAttribute1(@PathVariable("pid")int pid) {
        List<TB_phone_detail> listDetail = oko(pid);
           List<TB_detail_type> detailTypeList=new ArrayList<>();
        Set<Integer> set=new LinkedHashSet<>();
        for(TB_phone_detail ok:listDetail){
            set.add(ok.getDetailTypeId());
        }
        for(Integer ok:set){
            detailTypeList.add(detailType.selectByPrimaryKey(ok)) ;
        }
        List<TB_detail_type> list1=new ArrayList<>();
        for(TB_detail_type ok:detailTypeList){
            if(ok.getDetailTypePageNum()==1){
                list1.add(ok);
            }
        }
        System.out.println("1"+list1);
        Page page=new Page();
        page.setPageData(list1);
        return new JsonResult(200,"success",page);
    }

    //page2
    @GetMapping("attribute2/{pid}")
    @ResponseBody
    public JsonResult selectAttribute2(@PathVariable("pid")int pid) {
        List<TB_detail_type> detailTypeList=new ArrayList<>();
        List<TB_phone_detail> listDetail = oko(pid);
        Set<Integer> set=new LinkedHashSet<>();
        for(TB_phone_detail ok:listDetail){
            set.add(ok.getDetailTypeId());
        }
        for(Integer ok:set){
            detailTypeList.add(detailType.selectByPrimaryKey(ok)) ;
        }
        List<TB_detail_type> list2=new ArrayList<>();
        for(TB_detail_type ok:detailTypeList){
            if(ok.getDetailTypePageNum()==2){
                list2.add(ok);
            }
        }
        System.out.println("2"+list2);
        Page page=new Page();
        page.setPageData(list2);
        return new JsonResult(200,"success",page);
    }

    //page3
    @GetMapping("attribute3/{pid}")
    @ResponseBody
    public JsonResult selectAttribute3(@PathVariable("pid")int pid) {
        List<TB_detail_type> detailTypeList=new ArrayList<>();
        List<TB_phone_detail> listDetail = oko(pid);
        Set<Integer> set=new LinkedHashSet<>();
        for(TB_phone_detail ok:listDetail){
            set.add(ok.getDetailTypeId());
        }
        for(Integer ok:set){
            detailTypeList.add(detailType.selectByPrimaryKey(ok)) ;
        }
        List<TB_detail_type> list3=new ArrayList<>();
        for(TB_detail_type ok:detailTypeList){
            if(ok.getDetailTypePageNum()==3){
                list3.add(ok);
            }
        }
        System.out.println("3"+list3);
        Page page=new Page();
        page.setPageData(list3);
        return new JsonResult(200,"success",page);
    }


//    @GetMapping("okol")
//    @ResponseBody
//    public JsonResult selectAttributeN() {
//        List<PhoneMake> phoneMakes=new ArrayList<>();
//        List list= new ArrayList<>();
//        list.add(1);
//        list.add(2);
//        phoneMakes.add(new PhoneMake("张三",list,1));
//        phoneMakes.add(new PhoneMake("李四",list,2));
//        phoneMakes.add(new PhoneMake("王五",list,3));
//        Page page=new Page();
//        page.setPageData(phoneMakes);
//        System.out.println(phoneMakes);
//        return new JsonResult(200,"success",page);
//    }

}
