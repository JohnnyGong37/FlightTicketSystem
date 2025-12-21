package com.example.flightticketsystem.mapper;

import com.example.flightticketsystem.entity.Admin;
import org.apache.ibatis.annotations.Select;

public interface AdminMapper {

    @Select("select * from admin where id = #{id}")
    Admin selectById(String id);
}
