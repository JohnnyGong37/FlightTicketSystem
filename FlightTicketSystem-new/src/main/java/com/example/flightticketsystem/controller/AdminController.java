package com.example.flightticketsystem.controller;

import com.example.flightticketsystem.common.Result;
import com.example.flightticketsystem.entity.Admin;
import com.example.flightticketsystem.entity.Ticket;
import com.example.flightticketsystem.service.AdminService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Resource
    private AdminService adminService;

    // 管理员登录（原有功能）
    @PostMapping("/login")
    public Result login(@RequestBody Admin admin) {
        Admin loggedInAdmin = adminService.authenticateAdmin(admin.getId(), admin.getPassword());
        if (loggedInAdmin != null) {
            return Result.success(loggedInAdmin);
        } else {
            return Result.error("账号或密码不正确!");
        }
    }

    // 添加航班
    @PostMapping("/flight/add")
    public Result addFlight(@RequestBody Ticket ticket) {
        try {
            if (ticket.getFlightNumber() == null || ticket.getFlightNumber().trim().isEmpty()) {
                return Result.error("航班号不能为空");
            }
            if (ticket.getDepartureLocation() == null || ticket.getDepartureLocation().trim().isEmpty()) {
                return Result.error("起飞地点不能为空");
            }
            if (ticket.getArrivalLocation() == null || ticket.getArrivalLocation().trim().isEmpty()) {
                return Result.error("到达地点不能为空");
            }
            if (ticket.getDepartureDate() == null) {
                return Result.error("起飞日期不能为空");
            }
            if (ticket.getPrice() <= 0) {
                return Result.error("票价必须大于0");
            }

            int result = adminService.addFlight(ticket);
            if (result > 0) {
                return Result.success("航班添加成功");
            } else {
                return Result.error("航班添加失败");
            }
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    // 删除订单
    @DeleteMapping("/order/delete/{orderId}")
    public Result deleteOrder(@PathVariable String orderId) {
        try {
            if (orderId == null || orderId.trim().isEmpty()) {
                return Result.error("订单ID不能为空");
            }

            int result = adminService.deleteOrder(orderId);
            if (result > 0) {
                return Result.success("订单删除成功");
            } else {
                return Result.error("订单删除失败");
            }
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
