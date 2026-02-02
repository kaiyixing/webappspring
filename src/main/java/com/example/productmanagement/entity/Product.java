package com.example.productmanagement.entity;

import com.baomidou.mybatisplus.annotation.*;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.Objects;

// 去掉 Lombok @Data 注解，手动实现所有必要方法
@TableName("products")
public class Product {
    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField(insertStrategy = FieldStrategy.NOT_EMPTY)
    private String name;

    @TableField(insertStrategy = FieldStrategy.IGNORED) // 可空
    private String description;

    @TableField(insertStrategy = FieldStrategy.IGNORED)
    private Long userId; // 创建者ID

    // 商品价格字段
    @TableField(insertStrategy = FieldStrategy.IGNORED)
    private BigDecimal price;

    // 移除了 @Version 注解，因为会导致乐观锁问题
    private Integer version;

    // 移除了 @TableField(fill = FieldFill.INSERT) 注解，因为删除了 MyMetaObjectHandler
    private LocalDateTime createTime;

    // 移除了 @TableField(fill = FieldFill.INSERT_UPDATE) 注解，因为删除了 MyMetaObjectHandler
    private LocalDateTime updateTime;

    // 1. 无参构造器（MyBatis-Plus 操作实体类必需）
    public Product() {
    }

    // 2. 全参构造器（可选，方便创建对象时直接赋值）
    public Product(Long id, String name, String description, Long userId, BigDecimal price, Integer version, LocalDateTime createTime, LocalDateTime updateTime) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.userId = userId;
        this.price = price;
        this.version = version;
        this.createTime = createTime;
        this.updateTime = updateTime;
    }

    // 3. 所有字段的 Getter 方法（控制器调用 getUserId()、getCreateTime() 等依赖）
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public Long getUserId() {
        return userId;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Integer getVersion() {
        return version;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    // 4. 所有字段的 Setter 方法（控制器调用 setId() 等依赖）
    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public void setVersion(Integer version) {
        this.version = version;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }

    // 5. toString() 方法（可选，方便日志打印和调试）
    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", userId=" + userId +
                ", price=" + price +
                ", version=" + version +
                ", createTime=" + createTime +
                ", updateTime=" + updateTime +
                '}';
    }

    // 6. equals() 和 hashCode() 方法（可选，基于主键 id 重写，判断对象是否相等）
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Product product = (Product) o;
        return Objects.equals(id, product.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}