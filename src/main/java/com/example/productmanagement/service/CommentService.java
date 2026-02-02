package com.example.productmanagement.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.productmanagement.entity.Comment;
import java.util.List;

public interface CommentService extends IService<Comment> {
    List<Comment> listByProductId(Long productId); // 根据商品ID查询
}