package com.hp.springboot_demo.controller;

import com.hp.springboot_demo.bean.JsonResult;
import com.hp.springboot_demo.bean.TB_brand;
import com.hp.springboot_demo.service.IBrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@CrossOrigin
@RequestMapping("brand")
public class BrandController {

    @Autowired
    private IBrandService brandService;

    @GetMapping("all")
    @ResponseBody
    public JsonResult all(){
        List<TB_brand> tb_brands = brandService.selectByExample(null);
//        System.out.println(tb_brands);
         return new JsonResult(200,"success",tb_brands);
    }

    public  String ok(){
        System.out.println(brandService);
        List<TB_brand> tb_brands = brandService.selectByExample(null);
        System.out.println(tb_brands);
        return "hello";

    }


}
