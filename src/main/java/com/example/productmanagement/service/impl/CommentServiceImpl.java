package com.example.productmanagement.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.productmanagement.entity.Comment;
import com.example.productmanagement.mapper.CommentMapper;
import com.example.productmanagement.service.CommentService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CommentServiceImpl extends ServiceImpl<CommentMapper, Comment> implements CommentService {

    @Override
    public List<Comment> listByProductId(Long productId) {
        return baseMapper.selectByProductId(productId);
    }
    
    @Override
    public boolean save(Comment comment) {
        // 设置创建时间
        if (comment.getCreateTime() == null) {
            comment.setCreateTime(LocalDateTime.now());
        }
        return super.save(comment);
    }
    
    @Override
    public boolean updateById(Comment comment) {
        // 使用UpdateWrapper确保所有字段都能被更新，包括null值字段
        return super.updateById(comment);
    }
}