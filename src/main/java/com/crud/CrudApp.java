package com.crud;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * ClassName:CrudApp
 * Description:
 *
 * @Author 王硕斌
 * @Create 2025/10/19 15:45
 * @Version 1.0
 */
@SpringBootApplication
@MapperScan(basePackages = {"com.crud.mapper"})
public class CrudApp {
    public static void main(String[] args) {
        SpringApplication.run(CrudApp.class, args);
    }
}
