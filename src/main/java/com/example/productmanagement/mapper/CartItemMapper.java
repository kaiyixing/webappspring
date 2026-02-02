package com.example.productmanagement.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.productmanagement.entity.CartItem;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface CartItemMapper extends BaseMapper<CartItem> {
    // 根据用户ID查询购物车项目
    List<CartItem> selectByUserId(@Param("userId") Long userId);
    
    // 根用户ID查询购物车项目及商品信息
    List<CartItem> selectWithProductByUserId(@Param("userId") Long userId);
    
    // 根据用户ID和商品ID查询购物车项目
    CartItem selectByUserAndProduct(@Param("userId") Long userId, @Param("productId") Long productId);
    
    // 根据用户ID删除购物车项目
    int deleteByUserId(@Param("userId") Long userId);
}