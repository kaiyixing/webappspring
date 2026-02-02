package com.example.productmanagement.controller;

import com.example.productmanagement.entity.Product;
import com.example.productmanagement.entity.ProductWithUser;
import com.example.productmanagement.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;

import java.util.List;

@RestController
@RequestMapping("/products") // 接口前缀：/api/products
public class ProductController {
    @Resource
    private ProductService productService;

    // 创建商品
    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        boolean success = productService.save(product);
        return success ? new ResponseEntity<>(product, HttpStatus.CREATED) : ResponseEntity.badRequest().build();
    }

    // 查询所有商品
    @GetMapping
    public ResponseEntity<List<ProductWithUser>> getAllProducts() {
        return ResponseEntity.ok(((com.example.productmanagement.service.impl.ProductServiceImpl) productService).listWithUserInfo());
    }

    // 查询单个商品
    @GetMapping("/{id}")
    public ResponseEntity<ProductWithUser> getProductById(@PathVariable Long id) {
        ProductWithUser product = ((com.example.productmanagement.service.impl.ProductServiceImpl) productService).getByIdWithUser(id);
        return product != null ? ResponseEntity.ok(product) : ResponseEntity.notFound().build();
    }

    // 查询用户的商品
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Product>> getProductsByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(productService.listByUserId(userId));
    }

    // 修改商品（仅创建者或管理员）
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product product) {
        Product existing = productService.getById(id);
        if (existing == null) return ResponseEntity.notFound().build();

        // 管理员可以修改所有字段，包括核心字段
        product.setId(id);
        // updateTime会在service中自动设置

        boolean success = productService.updateById(product);
        return success ? ResponseEntity.ok(productService.getById(id)) : ResponseEntity.badRequest().build();
    }

    // 删除商品（仅创建者或管理员）
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        boolean success = productService.removeById(id);
        return success ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}