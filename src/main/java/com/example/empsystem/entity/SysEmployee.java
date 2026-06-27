package com.example.empsystem.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("sys_employee")
public class SysEmployee {
    private Long id;
    private String empNo;
    private String name;
    private Integer gender;
    private Integer age;
    private String phone;
    private String email;
    private Long deptId;
    private String position;
    private BigDecimal salary;
    private LocalDate hireDate;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}