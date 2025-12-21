package com.example.flightticketsystem.service;

import com.example.flightticketsystem.entity.Order;
import com.example.flightticketsystem.mapper.OrderMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Resource
    private OrderMapper orderMapper;


    public List<Order> getOrdersByUserId(String userId) {
        return orderMapper.selectByUserId(userId);
    }
}
