package com.example.empsystem.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.empsystem.entity.Result;
import com.example.empsystem.entity.SysEmployee;
import com.example.empsystem.mapper.SysEmployeeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {

    @Autowired
    private SysEmployeeMapper employeeMapper;

    // 分页查询 + 条件搜索
    @GetMapping("/list")
    public Result<?> list(@RequestParam(defaultValue = "1") Integer pageNum,
                          @RequestParam(defaultValue = "10") Integer pageSize,
                          @RequestParam(required = false) String name,
                          @RequestParam(required = false) Long deptId) {
        LambdaQueryWrapper<SysEmployee> wrapper = new LambdaQueryWrapper<>();
        if (name != null && !name.isEmpty()) {
            wrapper.like(SysEmployee::getName, name);
        }
        if (deptId != null) {
            wrapper.eq(SysEmployee::getDeptId, deptId);
        }
        wrapper.orderByDesc(SysEmployee::getCreateTime);
        Page<SysEmployee> page = new Page<>(pageNum, pageSize);
        employeeMapper.selectPage(page, wrapper);
        return Result.success(page);
    }

    // 新增
    @PostMapping("/add")
    public Result<?> add(@RequestBody SysEmployee employee) {
        int rows = employeeMapper.insert(employee);
        return rows > 0 ? Result.success("添加成功") : Result.error("添加失败");
    }

    // 修改
    @PutMapping("/update")
    public Result<?> update(@RequestBody SysEmployee employee) {
        int rows = employeeMapper.updateById(employee);
        return rows > 0 ? Result.success("修改成功") : Result.error("修改失败");
    }

    // 删除
    @DeleteMapping("/delete/{id}")
    public Result<?> delete(@PathVariable Long id) {
        int rows = employeeMapper.deleteById(id);
        return rows > 0 ? Result.success("删除成功") : Result.error("删除失败");
    }

    // 根据ID查询
    @GetMapping("/{id}")
    public Result<?> getById(@PathVariable Long id) {
        SysEmployee employee = employeeMapper.selectById(id);
        return Result.success(employee);
    }

}