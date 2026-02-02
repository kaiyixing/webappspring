package com.example.productmanagement.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.productmanagement.entity.Comment;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface CommentMapper extends BaseMapper<Comment> {
    // 扩展方法：根据商品ID查询评论列表
    List<Comment> selectByProductId(@Param("productId") Long productId);
}