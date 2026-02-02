package com.example.productmanagement.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.productmanagement.entity.User;

public interface UserService extends IService<User> {
    User getByUsername(String username); // 根据用户名查询
    
    // 添加更新用户的方法
    boolean updateById(User user);
}