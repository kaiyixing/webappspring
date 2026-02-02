package com.example.productmanagement.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.productmanagement.entity.CartItem;
import com.example.productmanagement.mapper.CartItemMapper;
import com.example.productmanagement.service.CartItemService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class  CartItemServiceImpl extends ServiceImpl<CartItemMapper, CartItem> implements CartItemService {

    @Override
    public List<CartItem> listByUserId(Long userId) {
        return baseMapper.selectByUserId(userId);
    }

    @Override
    public List<CartItem> listWithProductByUserId(Long userId) {
        return baseMapper.selectWithProductByUserId(userId);
    }

    @Override
    public boolean addToCart(Long userId, Long productId, Integer quantity) {
        // 检查购物车中是否已存在该商品
        CartItem existingItem = baseMapper.selectByUserAndProduct(userId, productId);

        if (existingItem != null) {
            // 如果已存在，更新数量
            existingItem.setQuantity(existingItem.getQuantity() + quantity);
            existingItem.setUpdatedAt(LocalDateTime.now());
            return this.updateById(existingItem);
        } else {
            // 如果不存在，创建新记录
            CartItem newItem = new CartItem();
            newItem.setUserId(userId);
            newItem.setProductId(productId);
            newItem.setQuantity(quantity);
            newItem.setCreatedAt(LocalDateTime.now());
            newItem.setUpdatedAt(LocalDateTime.now());
            return this.save(newItem);
        }
    }

    @Override
    public boolean updateQuantity(Long userId, Long productId, Integer quantity) {
        CartItem existingItem = baseMapper.selectByUserAndProduct(userId, productId);

        if (existingItem != null) {
            existingItem.setQuantity(quantity);
            existingItem.setUpdatedAt(LocalDateTime.now());
            return this.updateById(existingItem);
        }

        return false;
    }

    @Override
    public boolean removeFromCart(Long userId, Long productId) {
        CartItem existingItem = baseMapper.selectByUserAndProduct(userId, productId);

        if (existingItem != null) {
            return this.removeById(existingItem.getId());
        }

        return false;
    }

    @Override
    public boolean clearCart(Long userId) {
        return baseMapper.deleteByUserId(userId) >= 0;
    }
}
