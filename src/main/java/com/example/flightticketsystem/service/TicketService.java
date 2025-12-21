package com.example.flightticketsystem.service;

import com.example.flightticketsystem.entity.Order;
import com.example.flightticketsystem.entity.Ticket;
import com.example.flightticketsystem.mapper.OrderMapper;
import com.example.flightticketsystem.mapper.TicketMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TicketService {

    @Resource
    private TicketMapper ticketMapper;
    @Resource
    private OrderMapper orderMapper;

    // 查询
    public List<Ticket> searchTickets(String departureLocation, String arrivalLocation, String departureDate) {
        return ticketMapper.selectByConditions(departureLocation, arrivalLocation, departureDate);
    }

    // 买票
    public Order buyTicket(String flightNumber, String userId) {
        Ticket ticket = ticketMapper.selectById(flightNumber);
        if (ticket.getRemainingSeats() <= 0) {
            throw new RuntimeException("该航班余票已售罄，无法订票");
        }
        // 更新余票数量
        ticket.setRemainingSeats(ticket.getRemainingSeats() - 1);
        ticketMapper.update(ticket);
        Order order = new Order();
        order.setId("O" + System.currentTimeMillis()); // 生成订单ID
        order.setUserId(userId); // 设置当前登录用户的ID
        order.setFlightNumber(ticket.getFlightNumber());// 航班号
        order.setDepartureDate(ticket.getDepartureDate()); // 起飞日期
        order.setDepartureTime(ticket.getDepartureTime()); // 起飞时间
        order.setDepartureLocation(ticket.getDepartureLocation());// 起飞地点
        order.setArrivalLocation(ticket.getArrivalLocation()); // 降落地点
        order.setOrderTime(LocalDateTime.now()); // 预定时间
        order.setStatus("已预订");


        orderMapper.insert(order);
        return order;
    }

    // 退票
    public String cancelTicket(String orderId) {
        Order order = orderMapper.selectById(orderId);
        orderMapper.delete(order);
        return "退票成功!";
    }
}
