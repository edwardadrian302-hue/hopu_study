package com.hp.springboot_demo.controller;

import com.hp.springboot_demo.bean.*;
import com.hp.springboot_demo.service.IAddressService;
import com.hp.springboot_demo.service.IOrderUserService;
import com.hp.springboot_demo.service.IShoppingCartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Date;
import java.util.List;

@CrossOrigin
@RequestMapping("order")
@Controller
public class OrderController {
    @Autowired
    private IShoppingCartService shoppingCartService;
    @Autowired
    private IOrderUserService orderUserService;
    @Autowired
    private IAddressService addressService;

    @RequestMapping("add")
    @ResponseBody
    public JsonResult addOrder(OrderTwo orderTwo){
        TB_address address=new TB_address();
        address.setContactAddress(orderTwo.getPcd());
        address.setUserTel(orderTwo.getMobile());
        address.setUserName(orderTwo.getUsername());
        address.setDetailAddress(orderTwo.getAddress());
        address.setUserId(Integer.parseInt(orderTwo.getUid()));
        int temp = addressService.insert(address);
        if(temp>0){
            List<TB_address> tb_addresses = addressService.selectByExample(null);
            TB_address tb_address=tb_addresses.get(tb_addresses.size()-1);
            TB_order_user order_user=new TB_order_user();
            StringBuilder order_number=new StringBuilder();
            for(int i=0;i<10;i++){
                order_number.append((int)(Math.random()*10));
            }
            //订单编号
            order_user.setOrderNumber(order_number.toString());

            //订单状态
            int status1=0;
            order_user.setOrderStatus(status1);
            Date date=new Date();
            //SimpleDateFormat simpleDateFormat=new SimpleDateFormat("yyyy-MM-DD hh:mm:ss");
            //订单时间
            order_user.setOrderTime(date);
            //订单状态2
            int status2=1;
            order_user.setOrderLockStatus(status2);
            //支付宝名称
            order_user.setOrderZfbName(orderTwo.getAlipay_rname());
            order_user.setOrderZfbNumber(orderTwo.getAlipay_uname());


            order_user.setAddressId(tb_address.getAddressId());

            int te=0;
            if(orderTwo.getFlag().contains("all")){
                System.out.println("jinru");
               // long lo = shoppingCartService.countByExample(null);
                List<TB_shoppingcar> tb_shoppingcars = shoppingCartService.selectByExample(null);
                for(TB_shoppingcar shoppingcar:tb_shoppingcars) {
                    order_user.setPhoneId(shoppingcar.getPhoneId());
                    order_user.setUserId(shoppingcar.getUserId());
                    order_user.setOrderPrice(shoppingcar.getShoppingPrice());
                    te = orderUserService.insert(order_user);
                    //order_user.setPhoneId(Integer.parseInt(orderTwo.getPid()));
                }
                shoppingCartService.deleteByExample(null);
            }
            else {
                System.out.println("jinru2");
                order_user.setUserId(Integer.parseInt(orderTwo.getUid()));
                //订单价格
                order_user.setOrderPrice(Double.parseDouble(orderTwo.getPrice()));
                order_user.setPhoneId(Integer.parseInt(orderTwo.getPid()));
                te = orderUserService.insert(order_user);
            }
            if(te>0){
                return new JsonResult(200,"success","成功");
            }

        }

      return new JsonResult(500,"failed","失败");
    }
}
