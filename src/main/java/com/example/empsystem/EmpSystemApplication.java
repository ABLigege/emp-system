package com.example.empsystem;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.empsystem.mapper")
public class EmpSystemApplication {
    public static void main(String[] args) {
        SpringApplication.run(EmpSystemApplication.class, args);
    }
}