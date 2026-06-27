package com.example.empsystem.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.empsystem.entity.SysEmployee;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SysEmployeeMapper extends BaseMapper<SysEmployee> {
}