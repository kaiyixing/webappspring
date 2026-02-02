package com.example.productmanagement.entity;

import com.baomidou.mybatisplus.annotation.*;
import java.time.LocalDateTime;
import java.util.Objects;

// 去掉 Lombok @Data，手动实现所有必要方法
@TableName("users") // 对应数据库表名，保留原配置
public class User {
    @TableId(type = IdType.AUTO) // 主键自增，保留原配置
    private Long id;

    @TableField(insertStrategy = FieldStrategy.NOT_EMPTY) // 插入时非空，保留原配置
    private String username;

    @TableField(insertStrategy = FieldStrategy.NOT_EMPTY) // 密码非空，保留原配置
    private String password;

    @TableField(insertStrategy = FieldStrategy.NOT_EMPTY) // 角色非空，保留原配置
    private String role;

    // 移除了 @TableField(fill = FieldFill.INSERT, select = false) 注解，因为删除了 MyMetaObjectHandler
    private LocalDateTime createTime;

    // 1. 无参构造器（MyBatis-Plus 反射创建对象必需，不可少）
    public User() {
    }

    // 2. 全参构造器（可选，方便创建用户对象时直接赋值，比如测试场景）
    public User(Long id, String username, String password, String role, LocalDateTime createTime) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.role = role;
        this.createTime = createTime;
    }

    // 3. 所有字段的 Getter 方法（JSON 序列化、获取字段值必需）
    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }

    // 注意：createTime 虽配置 select = false，但仍需 getter（自动填充时框架可能用到）
    public LocalDateTime getCreateTime() {
        return createTime;
    }

    // 4. 所有字段的 Setter 方法（赋值、MyBatis-Plus 映射必需）
    public void setId(Long id) {
        this.id = id;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    // 5. toString() 方法（可选，方便日志打印、调试查看用户信息，隐藏密码避免泄露）
    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", role='" + role + '\'' +
                ", createTime=" + createTime +
                '}';
    }

    // 6. equals() 和 hashCode() 方法（可选，基于主键 id 重写，判断是否为同一用户）
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(id, user.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    /**
     * 获取带 ROLE_ 前缀的角色名，用于 Spring Security 权限控制
     */
    public String getRoleWithPrefix() {
        if (role != null && !role.startsWith("ROLE_")) {
            return "ROLE_" + role;
        }
        return role;
    }
}