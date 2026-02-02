package com.example.productmanagement.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.productmanagement.entity.Product;
import java.util.List;

public interface ProductService extends IService<Product> {
    List<Product> listByUserId(Long userId); // 根据创建者ID查询
}