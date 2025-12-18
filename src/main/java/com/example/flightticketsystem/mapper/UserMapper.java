package com.example.flightticketsystem.mapper;

import com.example.flightticketsystem.entity.User;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

public interface UserMapper {


    List<User> selectAll();

    @Select("select * from user where id = #{id}")
    User selectById(String id);

    @Insert("INSERT INTO `user` (`id`, `password`) VALUES (#{id},#{password})")
    void insert(User user);

    @Update("UPDATE `user` SET `password` = #{password} WHERE (`id` = #{id})")
    void updateById(User user);

    @Delete("DELETE FROM `user` WHERE (`id` = #{id})")
    void deleteById(String id);
}
