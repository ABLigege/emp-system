package com.example.empsystem.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("sys_dept")
public class SysDept {
    private Long id;
    private String deptName;
    private Long parentId;
    private String description;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}