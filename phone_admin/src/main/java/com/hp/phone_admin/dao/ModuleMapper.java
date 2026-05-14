package com.hp.phone_admin.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hp.phone_admin.bean.Module;
import com.hp.phone_admin.bean.ModuleTreeNode;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ModuleMapper extends BaseMapper<Module> {
    /**
     * 按用户名查询所有权限
     * @param account
     * @return
     */
    List<Module> selectModuleByAccount(String account);

    /**
     * 通过用户名查询两级模块菜单
     * @param account
     * @return
     */
    List<ModuleTreeNode> selectModuleTreeNodeByAccount(String account);

    /**
     * 郭勇角色名查询权限节点
     * @param roleName
     * @return
     */
    List<ModuleTreeNode> selectModuleTreeBodeByRoleName(String roleName);

}
