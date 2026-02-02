package com.example.productmanagement.controller;

import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.example.productmanagement.entity.Comment;
import com.example.productmanagement.service.CommentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;

import java.util.List;

@RestController
@RequestMapping("/comments") // 接口前缀：/api/comments
public class CommentController {
    @Resource
    private CommentService commentService;

    // 创建评论
    @PostMapping
    public ResponseEntity<Comment> createComment(@RequestBody Comment comment) {
        boolean success = commentService.save(comment);
        return success ? new ResponseEntity<>(comment, HttpStatus.CREATED) : ResponseEntity.badRequest().build();
    }

    // 查询所有评论
    @GetMapping
    public ResponseEntity<List<Comment>> getAllComments() {
        return ResponseEntity.ok(commentService.list());
    }

    // 查询商品的评论
    @GetMapping("/product/{productId}")
    public ResponseEntity<List<Comment>> getCommentsByProductId(@PathVariable Long productId) {
        return ResponseEntity.ok(commentService.listByProductId(productId));
    }

    // 修改评论（仅创建者或管理员）
    @PutMapping("/{id}")
    public ResponseEntity<Comment> updateComment(@PathVariable Long id, @RequestBody Comment comment) {
        Comment existing = commentService.getById(id);
        if (existing == null) return ResponseEntity.notFound().build();

        // 使用UpdateWrapper来更新所有字段，包括主键字段
        UpdateWrapper<Comment> updateWrapper = new UpdateWrapper<>();
        updateWrapper.eq("id", id);
        updateWrapper.set("content", comment.getContent());
        updateWrapper.set("user_id", comment.getUserId());
        updateWrapper.set("product_id", comment.getProductId());
        
        boolean success = commentService.update(updateWrapper);
        return success ? ResponseEntity.ok(commentService.getById(id)) : ResponseEntity.badRequest().build();
    }

    // 删除评论（仅创建者或管理员）
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteComment(@PathVariable Long id) {
        boolean success = commentService.removeById(id);
        return success ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}