package com.example.flightticketsystem.controller;

import com.example.flightticketsystem.common.Result;
import com.example.flightticketsystem.entity.Order;
import com.example.flightticketsystem.service.OrderService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Resource
    private OrderService orderService;


    // 根据当前登录用户查询订单
    @GetMapping("/orders/{userId}")
    public Result getOrdersByUser(@PathVariable("userId") String userId) {
        List<Order> orders = orderService.getOrdersByUserId(userId);
        if (orders.isEmpty()) {
            return Result.error("未查询到相关订单!");
        }
        return Result.success(orders);
    }
}
