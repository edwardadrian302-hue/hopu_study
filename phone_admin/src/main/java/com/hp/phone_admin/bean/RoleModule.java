package com.hp.phone_admin.bean;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("tb_role_module")
public class RoleModule {
  //设置主键的生成策略
  @TableId(type= IdType.INPUT)
  private long id;
  private String moduleId;
  private String roleId;


  public long getId() {
    return id;
  }

  public void setId(long id) {
    this.id = id;
  }


  public String getModuleId() {
    return moduleId;
  }

  public void setModuleId(String moduleId) {
    this.moduleId = moduleId;
  }


  public String getRoleId() {
    return roleId;
  }

  public void setRoleId(String roleId) {
    this.roleId = roleId;
  }

  @Override
  public String toString() {
    return "RoleModule{" +
            "id=" + id +
            ", moduleId='" + moduleId + '\'' +
            ", roleId='" + roleId + '\'' +
            '}';
  }
}
