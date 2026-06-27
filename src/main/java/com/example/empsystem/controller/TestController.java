package com.example.empsystem.controller;

import com.example.empsystem.mapper.SysEmployeeMapper;
import com.example.empsystem.entity.SysEmployee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class TestController {

    @Autowired
    private SysEmployeeMapper employeeMapper;

    @GetMapping("/test/employees")
    public List<SysEmployee> test() {
        return employeeMapper.selectList(null);
    }
}