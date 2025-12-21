package com.example.flightticketsystem.controller;

import com.example.flightticketsystem.common.Result;
import com.example.flightticketsystem.entity.Admin;
import com.example.flightticketsystem.entity.User;
import com.example.flightticketsystem.service.AdminService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Resource
    private AdminService adminService;

    @PostMapping("/login")
    public Result login(@RequestBody Admin admin)
    {
        Admin loggedInAdmin = adminService.authenticateAdmin(admin.getId(), admin.getPassword());
        if (loggedInAdmin != null)
        {
            return Result.success(loggedInAdmin);
        }
        else
        {
            return Result.error("账号或密码不正确!");
        }
    }
}
