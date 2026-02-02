package com.example.productmanagement.entity;

import com.baomidou.mybatisplus.annotation.*;
import java.time.LocalDateTime;
import java.util.Objects;

// 去掉 Lombok @Data 注解，手动实现所有必要方法
@TableName("comments")
public class Comment {
    @TableId(type = IdType.AUTO)
    private Long id;

    @TableField(insertStrategy = FieldStrategy.IGNORED)
    private Long productId; // 关联商品ID

    @TableField(insertStrategy = FieldStrategy.IGNORED)
    private Long userId; // 评论者ID

    @TableField(insertStrategy = FieldStrategy.NOT_EMPTY)
    private String content; // 评论内容

    // 移除了 @TableField(fill = FieldFill.INSERT) 注解，因为删除了 MyMetaObjectHandler
    private LocalDateTime createTime;

    // 1. 无参构造器（MyBatis-Plus 反射创建对象必需，不可少）
    public Comment() {
    }

    // 2. 全参构造器（可选，方便创建评论对象时直接赋值）
    public Comment(Long id, Long productId, Long userId, String content, LocalDateTime createTime) {
        this.id = id;
        this.productId = productId;
        this.userId = userId;
        this.content = content;
        this.createTime = createTime;
    }

    // 3. 所有字段的 Getter 方法（控制器返回、JSON 序列化、获取字段值必需）
    public Long getId() {
        return id;
    }

    public Long getProductId() {
        return productId;
    }

    public Long getUserId() {
        return userId;
    }

    public String getContent() {
        return content;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    // 4. 所有字段的 Setter 方法（控制器赋值、MyBatis-Plus 映射数据库结果必需）
    public void setId(Long id) {
        this.id = id;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    // 5. toString() 方法（可选，方便日志打印、调试时查看对象内容）
    @Override
    public String toString() {
        return "Comment{" +
                "id=" + id +
                ", productId=" + productId +
                ", userId=" + userId +
                ", content='" + content + '\'' +
                ", createTime=" + createTime +
                '}';
    }

    // 6. equals() 和 hashCode() 方法（可选，基于主键 id 重写，判断两个评论对象是否为同一记录）
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Comment comment = (Comment) o;
        return Objects.equals(id, comment.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}