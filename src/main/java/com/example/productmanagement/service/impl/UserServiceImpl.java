package com.example.productmanagement.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.productmanagement.entity.User;
import com.example.productmanagement.mapper.UserMapper;
import com.example.productmanagement.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
    

    
    @Override
    public User getByUsername(String username) {
        return baseMapper.selectByUsername(username);
    }
    
    @Override
    public boolean save(User user) {
        // 设置创建时间
        if (user.getCreateTime() == null) {
            user.setCreateTime(LocalDateTime.now());
        }
        
        return super.save(user);
    }
    
    @Override
    public boolean updateById(User user) {
        return super.updateById(user);
    }
}