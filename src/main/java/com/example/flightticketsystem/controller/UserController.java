package com.example.flightticketsystem.controller;


import com.example.flightticketsystem.common.Result;
import com.example.flightticketsystem.entity.User;
import com.example.flightticketsystem.service.UserService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Resource
    private UserService userService;

    //注册用户
    @PostMapping("/addUser")
    public Result addUser(@RequestBody User user){
        User signUpUser=userService.selectById(user.getId());
        if(signUpUser==null){
            userService.addUser(user);
            return Result.success();
        }
        else {
            return Result.error("该用户已注册!");
        }

    }

    //登录验证
    @PostMapping("/login")
    public Result login(@RequestBody User user) {
        User loggedInUser = userService.authenticateUser(user.getId(), user.getPassword());
        if (loggedInUser != null)
        {
            return Result.success(loggedInUser);
        }
        else
        {
            return Result.error("账号或密码不正确!");
        }
    }

    //修改密码
    @PutMapping("/updateById")
    public Result updateById(@RequestBody User user){
        userService.updateById(user);
        return Result.success();
    }

    //删除用户
    @DeleteMapping("deleteById/{id}")
    public Result deleteById(@PathVariable("id") String id){
        userService.deleteById(id);
        return Result.success();
    }

    //查询所有信息
    @GetMapping("/selectAll")
    public Result selectAll() {
        List<User> list = userService.selectAll();
        return Result.success(list);
    }

    //按id查找
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable("id") String id) {
        User user = userService.selectById(id);
        return Result.success(user);
    }

}
