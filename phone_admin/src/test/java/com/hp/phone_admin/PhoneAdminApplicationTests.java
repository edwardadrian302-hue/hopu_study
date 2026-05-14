package com.hp.phone_admin;

import com.hp.phone_admin.bean.Module;
import com.hp.phone_admin.bean.Role;
import com.hp.phone_admin.dao.ModuleMapper;
import com.hp.phone_admin.dao.RoleMapper;
import com.hp.phone_admin.dao.UserMapper;
import com.hp.phone_admin.service.IUserService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.ArrayList;
import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest
public class PhoneAdminApplicationTests {

    @Autowired
    private UserMapper userMapper;
    @Autowired
    private IUserService userService;
    @Autowired
    private RoleMapper roleMapper;
    @Autowired
    private ModuleMapper moduleMapper;

    public PhoneAdminApplicationTests() {
    }

    @Test
    public void testSelect(){
        //System.out.println("此处可以运行");
//        List<TbUser> tbUsers = userMapper.selectList(null);
//
//        for(TbUser t:tbUsers){
//            System.out.println(t);
//        }

        //根据映射删除
//        Map<String, Object> columnMap = new HashMap<String, Object>();
//        columnMap.put("user_id", 10);
        List<Integer> idList = new ArrayList<Integer>();
        idList.add(12);
        idList.add(13);
        int temp = userMapper.deleteBatchIds(idList);
        System.out.println(temp);

    }
    @Test
    public void test02(){
//        List<TbUser> list = userService.list();
//        for(TbUser user:list){
//            System.out.println(user);
//        }
        boolean b = userService.removeById(14);
        System.out.println(b);

    }

    @Test
    public void test03(){
        List<Role> admin = roleMapper.selectRolesByAccount("admin");
        System.out.println(admin);

    }

    @Test
    public void test04(){
        List<Module> modules = moduleMapper.selectModuleByAccount("czbz");
        //集合的遍历
        modules.forEach((module -> System.out.println(module)));
//        for(Module m:modules){
//            System.out.println(m);
//        }


    }

}
