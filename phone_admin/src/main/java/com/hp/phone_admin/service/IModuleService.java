package com.hp.phone_admin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.hp.phone_admin.bean.Module;
import com.hp.phone_admin.bean.ModuleTreeNode;

import java.util.List;

public interface IModuleService extends IService<Module> {
    /**
     * 通过用户名查询两级模块菜单
     * @param account
     * @return
     */
    List<ModuleTreeNode> selectModuleTreeNodeByAccount(String account);

    List<ModuleTreeNode> selectModuleTreeBodeByRoleName(String roleName);


}

