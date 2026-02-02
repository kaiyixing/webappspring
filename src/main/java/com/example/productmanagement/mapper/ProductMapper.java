package com.example.productmanagement.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.productmanagement.entity.Product;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface ProductMapper extends BaseMapper<Product> {
    // 扩展方法：根据创建者ID查询商品列表
    List<Product> selectByUserId(@Param("userId") Long userId);
}