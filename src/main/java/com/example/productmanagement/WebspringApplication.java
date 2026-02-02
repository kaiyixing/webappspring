package com.example.productmanagement;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@MapperScan("com.example.productmanagement.mapper") // 扫描Mapper接口，无需逐个加@Mapper
@EnableTransactionManagement // 启用事务管理（确保增删改原子性）
public class WebspringApplication {
    public static void main(String[] args) {
        SpringApplication.run(WebspringApplication.class, args);
        System.out.println("项目启动成功！访问地址：http://localhost:8080/api");
    }
}