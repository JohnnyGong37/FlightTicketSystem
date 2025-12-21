package com.example.flightticketsystem.service;

import com.example.flightticketsystem.entity.Admin;
import com.example.flightticketsystem.mapper.AdminMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

@Service
public class AdminService {


    @Resource
    private AdminMapper adminMapper;

    public Admin authenticateAdmin(String id, String password) {
        Admin admin=adminMapper.selectById(id);
        if (admin != null && admin.getPassword().equals(password))
        {
            return admin;
        }
        return null;
    }
}
