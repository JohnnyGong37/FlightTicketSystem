package com.example.flightticketsystem.service;


import com.example.flightticketsystem.entity.User;
import com.example.flightticketsystem.mapper.UserMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Resource
    private UserMapper userMapper;

    public void updateById(User user) {
        userMapper.updateById(user);
    }

    public void addUser(User user) {
        userMapper.insert(user);
    }

    public void deleteById(String id) {
        userMapper.deleteById(id);
    }

    public List<User> selectAll() {
        return userMapper.selectAll();
    }

    public User selectById(String id) {
        return userMapper.selectById(id);
    }

    public User authenticateUser(String id, String password) {
        User user = userMapper.selectById(id);
        if (user != null && user.getPassword().equals(password))
        {
            return user;
        }
        return null;
    }

}
