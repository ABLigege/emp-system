package com.example.empsystem.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.empsystem.config.JwtUtil;
import com.example.empsystem.entity.Result;
import com.example.empsystem.entity.SysUser;
import com.example.empsystem.mapper.SysUserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class LoginController {

    @Autowired
    private SysUserMapper userMapper;

    @PostMapping("/login")
    public Result<?> login(@RequestBody SysUser loginUser) {
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysUser::getUsername, loginUser.getUsername())
                .eq(SysUser::getPassword, loginUser.getPassword());
        SysUser user = userMapper.selectOne(wrapper);
        if (user == null) {
            return Result.error("用户名或密码错误");
        }
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", user.getId());
        claims.put("username", user.getUsername());
        String token = JwtUtil.generateToken(claims);
        Map<String, Object> map = new HashMap<>();
        map.put("token", token);
        map.put("username", user.getUsername());
        map.put("realName", user.getRealName());
        return Result.success(map);
    }
}