package com.hp.phone_admin.bean;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("tb_user_role")
public class UserRole {
  //设置主键的生成策略
  @TableId(type= IdType.INPUT)
  private long id;
  private String userId;
  private String roleId;


  public long getId() {
    return id;
  }

  public void setId(long id) {
    this.id = id;
  }


  public String getUserId() {
    return userId;
  }

  public void setUserId(String userId) {
    this.userId = userId;
  }


  public String getRoleId() {
    return roleId;
  }

  public void setRoleId(String roleId) {
    this.roleId = roleId;
  }

  @Override
  public String toString() {
    return "UserRole{" +
            "id=" + id +
            ", userId='" + userId + '\'' +
            ", roleId='" + roleId + '\'' +
            '}';
  }
}
