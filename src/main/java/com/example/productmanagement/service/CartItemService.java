package com.example.productmanagement.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.productmanagement.entity.CartItem;
import java.util.List;

public interface CartItemService extends IService<CartItem> {
    // 根据用户ID查询购物车项目
    List<CartItem> listByUserId(Long userId);
    
    // 根据用户ID查询购物车项目及商品信息
    List<CartItem> listWithProductByUserId(Long userId);
    
    // 添加商品到购物车
    boolean addToCart(Long userId, Long productId, Integer quantity);
    
    // 更新购物车中商品的数量
    boolean updateQuantity(Long userId, Long productId, Integer quantity);
    
    // 从购物车中移除商品
    boolean removeFromCart(Long userId, Long productId);
    
    // 清空用户购物车
    boolean clearCart(Long userId);
}