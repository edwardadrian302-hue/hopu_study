package com.hp.springboot_demo.controller;

import com.hp.springboot_demo.bean.*;
import com.hp.springboot_demo.service.IPhoneService;
import com.hp.springboot_demo.service.IShoppingCartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;

@Controller
@CrossOrigin
@RequestMapping("shopcart")
public class ShoppingCartController {
    private int ok=1;

    @Autowired
    private IShoppingCartService shoppingCart;
    @Autowired
    private IPhoneService phoneService;


    @RequestMapping("add")
    @ResponseBody
    public JsonResult add(HttpServletRequest req, HttpServletResponse resp){
        int temp=1;
        System.out.println(req.getParameter("shoppingPrice"));
        if(!req.getParameter("shoppingPrice").equals("0")&&req.getParameter("userid")!=null){
            double shoppingPrice = Double.parseDouble(req.getParameter("shoppingPrice"));
            int pid = Integer.parseInt(req.getParameter("pid"));
            int uid = Integer.parseInt(req.getParameter("userid"));
            //System.out.println(shoppingPrice+" "+pid+" "+uid);
            TB_shoppingcar shoppingcart = new TB_shoppingcar(0, shoppingPrice, pid, uid);
            temp = shoppingCart.insert(shoppingcart);
        }
        List<TB_shoppingcar> tb_shoppingcars = shoppingCart.selectByExample(null);

        Total total=new Total();
        //计算总的数量
        long l1 = shoppingCart.countByExample(null);
        total.setCart_total_items(l1);
        int l = shoppingCart.sumPrice();
        total.setCart_total(l);
        //System.out.println(l1);
        for(TB_shoppingcar kok:tb_shoppingcars) {
            CartTotal ctotal=new CartTotal();
            //System.out.println(l1+"   "+l);
            TB_phone tb_phone = phoneService.selectByPrimaryKey(kok.getPhoneId());
            ctotal.getCartOne().setImg(tb_phone.getPhonePic());
            ctotal.getCartOne().setName(tb_phone.getPhoneName());
            ctotal.getCartOne().setPrice(kok.getShoppingPrice());
            ctotal.getCartOne().setRowid(kok.getShoppingcarId());
            total.getCtotal().add(ctotal);
        }
        //System.out.println(total);
        if(temp>0){
            total.setFlag(1);
            return new JsonResult(200,"success",total);
        }else{
            total.setFlag(0);
            return new JsonResult(500,"failed","");
        }

    }

    @RequestMapping("delete/{id}")
    @ResponseBody
    public JsonResult delete(@PathVariable("id")int id){
        System.out.println("id"+id);
        int temp = shoppingCart.deleteByPrimaryKey(id);
        if(temp>0) {
             return new JsonResult(200,"success","");
        }else{
            return new JsonResult(500,"failed","");
        }
    }
}
