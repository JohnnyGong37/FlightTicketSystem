package com.example.flightticketsystem.mapper;

import com.example.flightticketsystem.entity.User;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface UserMapper {


    List<User> selectAll();

    @Select("select * from user where id = #{id}")
    User selectById(String id);

    void insert(User user);

    void updateById(User user);

    @Delete("DELETE FROM `user` WHERE (`id` = #{id})")
    void deleteById(String id);
}
