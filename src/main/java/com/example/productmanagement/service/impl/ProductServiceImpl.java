package com.example.productmanagement.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.productmanagement.entity.Product;
import com.example.productmanagement.entity.User;
import com.example.productmanagement.entity.ProductWithUser;
import com.example.productmanagement.mapper.ProductMapper;
import com.example.productmanagement.mapper.UserMapper;
import com.example.productmanagement.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ProductServiceImpl extends ServiceImpl<ProductMapper, Product> implements ProductService {
    // 注入UserMapper用于查询用户信息
    @Autowired
    private UserMapper userMapper;

    // 重写save方法：自动填充当前登录用户ID和创建时间
    @Override
    public boolean save(Product product) {
        // 设置创建时间
        if (product.getCreateTime() == null) {
            product.setCreateTime(LocalDateTime.now());
        }
        // 设置更新时间
        product.setUpdateTime(LocalDateTime.now());
        
        // 由于移除了安全认证，这里不再自动设置用户ID
        // 在实际使用中，应该由前端传递用户ID
        return super.save(product);
    }

    @Override
    public boolean updateById(Product product) {
        // 设置更新时间
        product.setUpdateTime(LocalDateTime.now());
        // 使用UpdateWrapper确保所有字段都能被更新，包括null值字段
        return super.updateById(product);
    }

    @Override
    public List<Product> listByUserId(Long userId) {
        return baseMapper.selectByUserId(userId);
    }
    
    public List<ProductWithUser> listWithUserInfo() {
        List<Product> products = this.list();
        return products.stream().map(this::convertToProductWithUser).collect(Collectors.toList());
    }
    
    public ProductWithUser getByIdWithUser(Long id) {
        Product product = this.getById(id);
        if (product == null) {
            return null;
        }
        return convertToProductWithUser(product);
    }
    
    private ProductWithUser convertToProductWithUser(Product product) {
        User user = userMapper.selectById(product.getUserId());
        String userName = user != null ? user.getUsername() : "未知用户";
        return new ProductWithUser(product, userName);
    }
}