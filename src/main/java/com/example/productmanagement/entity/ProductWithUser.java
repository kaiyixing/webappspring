package com.example.productmanagement.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ProductWithUser extends Product {
    private String userName;

    public ProductWithUser() {
        super();
    }

    public ProductWithUser(Product product, String userName) {
        super(product.getId(), product.getName(), product.getDescription(),
                product.getUserId(), product.getPrice(), product.getVersion(), 
                product.getCreateTime(), product.getUpdateTime());
        this.userName = userName;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    @Override
    public String toString() {
        return "ProductWithUser{" +
                "id=" + getId() +
                ", name='" + getName() + '\'' +
                ", description='" + getDescription() + '\'' +
                ", userId=" + getUserId() +
                ", price=" + getPrice() +
                ", userName='" + userName + '\'' +
                ", version=" + getVersion() +
                ", createTime=" + getCreateTime() +
                ", updateTime=" + getUpdateTime() +
                '}';
    }
}