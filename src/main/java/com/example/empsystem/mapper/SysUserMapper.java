package com.example.empsystem.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.empsystem.entity.SysUser;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SysUserMapper extends BaseMapper<SysUser> {
}