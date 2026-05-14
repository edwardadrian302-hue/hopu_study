package com.hp.phone_admin.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hp.phone_admin.bean.Module;
import com.hp.phone_admin.bean.ModuleTreeNode;
import com.hp.phone_admin.dao.ModuleMapper;
import com.hp.phone_admin.service.IModuleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ModuleServiceImpl extends ServiceImpl<ModuleMapper, Module> implements IModuleService {
    @Autowired
    private ModuleMapper moduleMapper;
    @Override
    public List<ModuleTreeNode> selectModuleTreeNodeByAccount(String account) {
        return moduleMapper.selectModuleTreeNodeByAccount(account);
    }

    @Override
    public List<ModuleTreeNode> selectModuleTreeBodeByRoleName(String roleName) {
        List<ModuleTreeNode> nodes = moduleMapper.selectModuleTreeBodeByRoleName(roleName);
        for(ModuleTreeNode node:nodes){
            boolean isChecked=false;
            //判断当前节点的子节点是否选中
            for(ModuleTreeNode childNode:node.getNodes()){
                if(childNode.isChecked()){
                    childNode.getState().setChecked(true);
                    isChecked=true;
                }
            }
            if(isChecked){
                node.getState().setChecked(true);
            }
        }
        return nodes;
    }

}
