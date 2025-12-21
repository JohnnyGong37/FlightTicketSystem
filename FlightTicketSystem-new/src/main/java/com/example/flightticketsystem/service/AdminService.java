// AdminService.java - 添加查询所有订单的方法
package com.example.flightticketsystem.service;

import com.example.flightticketsystem.entity.Admin;
import com.example.flightticketsystem.entity.Order;
import com.example.flightticketsystem.entity.Ticket;
import com.example.flightticketsystem.mapper.AdminMapper;
import com.example.flightticketsystem.mapper.OrderMapper;
import com.example.flightticketsystem.mapper.TicketMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AdminService {

    @Resource
    private AdminMapper adminMapper;

    @Resource
    private OrderMapper orderMapper;

    @Resource
    private TicketMapper ticketMapper;

    public Admin authenticateAdmin(String id, String password) {
        Admin admin = adminMapper.selectById(id);
        if (admin != null && admin.getPassword().equals(password)) {
            return admin;
        }
        return null;
    }

    @Transactional
    public int addFlight(Ticket ticket) {
        // 检查航班号是否已存在
        Ticket existingTicket = ticketMapper.selectById(ticket.getFlightNumber());
        if (existingTicket != null) {
            throw new RuntimeException("航班号 " + ticket.getFlightNumber() + " 已存在");
        }

        // 设置默认余票数量
        if (ticket.getRemainingSeats() <= 0) {
            ticket.setRemainingSeats(100);
        }

        return adminMapper.insertTicket(ticket);
    }

    @Transactional
    public int deleteOrder(String orderId) {
        // 检查订单是否存在
        int orderExists = adminMapper.checkOrderExists(orderId);
        if (orderExists == 0) {
            throw new RuntimeException("订单 " + orderId + " 不存在");
        }

        // 获取订单信息
        Order order = orderMapper.selectById(orderId);
        if (order == null) {
            throw new RuntimeException("订单不存在");
        }

        // 如果订单状态是"已预订"，需要释放座位
        if ("已预订".equals(order.getStatus())) {
            Ticket ticket = ticketMapper.selectById(order.getFlightNumber());
            if (ticket != null) {
                // 增加余票数量
                ticket.setRemainingSeats(ticket.getRemainingSeats() + 1);
                ticketMapper.update(ticket);
            }
        }

        // 删除订单
        return adminMapper.deleteOrderById(orderId);
    }

    // 查询所有订单
    public List<Order> getAllOrders() {
        return adminMapper.selectAllOrders();
    }
}