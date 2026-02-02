package com.example.productmanagement.controller;

import com.example.productmanagement.entity.CartItem;
import com.example.productmanagement.service.CartItemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/cart") // 接口前缀：/api/cart
public class CartController {
    
    @Resource
    private CartItemService cartItemService;
    
    // 获取用户购物车项目
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<CartItem>> getCartItems(@PathVariable Long userId) {
        return ResponseEntity.ok(cartItemService.listByUserId(userId));
    }
    
    // 获取用户购物车项目及商品信息
    @GetMapping("/user/{userId}/with-product")
    public ResponseEntity<List<CartItem>> getCartItemsWithProduct(@PathVariable Long userId) {
        return ResponseEntity.ok(cartItemService.listWithProductByUserId(userId));
    }
    
    // 添加商品到购物车
    @PostMapping
    public ResponseEntity<CartItem> addToCart(@RequestBody CartItem cartItem) {
        boolean success = cartItemService.addToCart(
                cartItem.getUserId(), 
                cartItem.getProductId(), 
                cartItem.getQuantity());
        
        if (success) {
            // 返回更新后的购物车项目
            CartItem updatedItem = cartItemService.getOne(
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<CartItem>()
                    .eq("user_id", cartItem.getUserId())
                    .eq("product_id", cartItem.getProductId())
            );
            return new ResponseEntity<>(updatedItem, HttpStatus.CREATED);
        } else {
            return ResponseEntity.badRequest().build();
        }
    }
    
    // 更新购物车中商品的数量
    @PutMapping
    public ResponseEntity<CartItem> updateQuantity(@RequestBody CartItem cartItem) {
        boolean success = cartItemService.updateQuantity(
                cartItem.getUserId(), 
                cartItem.getProductId(), 
                cartItem.getQuantity());
        
        if (success) {
            // 返回更新后的购物车项目
            CartItem updatedItem = cartItemService.getOne(
                new com.baomidou.mybatisplus.core.conditions.query.QueryWrapper<CartItem>()
                    .eq("user_id", cartItem.getUserId())
                    .eq("product_id", cartItem.getProductId())
            );
            return ResponseEntity.ok(updatedItem);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    // 从购物车中移除商品
    @DeleteMapping
    public ResponseEntity<Void> removeFromCart(@RequestParam Long userId, @RequestParam Long productId) {
        boolean success = cartItemService.removeFromCart(userId, productId);
        return success ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
    
    // 清空购物车
    @DeleteMapping("/user/{userId}")
    public ResponseEntity<Void> clearCart(@PathVariable Long userId) {
        boolean success = cartItemService.clearCart(userId);
        return success ? ResponseEntity.noContent().build() : ResponseEntity.badRequest().build();
    }
}