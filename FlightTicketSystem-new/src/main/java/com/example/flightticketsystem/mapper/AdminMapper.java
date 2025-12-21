// AdminMapper.java - 添加查询所有订单的方法
package com.example.flightticketsystem.mapper;

import com.example.flightticketsystem.entity.Admin;
import com.example.flightticketsystem.entity.Order;
import com.example.flightticketsystem.entity.Ticket;
import org.apache.ibatis.annotations.*;

import java.util.List;

public interface AdminMapper {

    @Select("select * from admin where id = #{id}")
    Admin selectById(String id);

    @Insert("INSERT INTO ticket (flight_number, price, departure_date, arrival_date, " +
            "departure_time, arrival_time, departure_location, arrival_location, " +
            "remaining_seats) " +
            "VALUES (#{flightNumber}, #{price}, #{departureDate}, #{arrivalDate}, " +
            "#{departureTime}, #{arrivalTime}, #{departureLocation}, #{arrivalLocation}, " +
            "#{remainingSeats})")
    int insertTicket(Ticket ticket);

    @Delete("DELETE FROM orders WHERE id = #{orderId}")
    int deleteOrderById(String orderId);

    @Select("SELECT COUNT(*) FROM orders WHERE id = #{orderId}")
    int checkOrderExists(String orderId);

    @Select("SELECT COUNT(*) FROM ticket WHERE flight_number = #{flightNumber}")
    int checkFlightExists(String flightNumber);

    List<Order> selectAllOrders();
}