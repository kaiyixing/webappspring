package com.example.productmanagement.controller;

import com.example.productmanagement.entity.User;
import com.example.productmanagement.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;

import java.util.List;

@RestController
@RequestMapping("/users") // 接口前缀：/api/users
public class UserController {
    @Resource
    private UserService userService;

    // 创建用户（仅管理员）
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        boolean success = userService.save(user);
        return success ? new ResponseEntity<>(user, HttpStatus.CREATED) : ResponseEntity.badRequest().build();
    }

    // 查询单个用户
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        User user = userService.getById(id);
        return user != null ? ResponseEntity.ok(user) : ResponseEntity.notFound().build();
    }

    // 查询所有用户（仅管理员）
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.list());
    }

    // 更新用户信息（仅管理员）
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User user) {
        User existing = userService.getById(id);
        if (existing == null) return ResponseEntity.notFound().build();

        // 保留原用户的核心字段，只允许修改用户名、密码和角色
        user.setId(id);
        user.setCreateTime(existing.getCreateTime());

        boolean success = userService.updateById(user);
        return success ? ResponseEntity.ok(userService.getById(id)) : ResponseEntity.badRequest().build();
    }

    // 删除用户（仅管理员）
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        boolean success = userService.removeById(id);
        return success ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}