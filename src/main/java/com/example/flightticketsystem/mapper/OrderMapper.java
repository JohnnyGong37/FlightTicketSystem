package com.example.flightticketsystem.mapper;

import com.example.flightticketsystem.entity.Order;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Insert;

import java.util.List;

public interface OrderMapper {

    @Select("SELECT * FROM orders WHERE id = #{id}")
    Order selectById(String id);

    @Insert("INSERT INTO orders (id, user_id, flight_number, departure_date, departure_time, departure_location, arrival_location, order_time, status) "
            + "VALUES (#{id}, #{userId}, #{flightNumber}, #{departureDate}, #{departureTime}, #{departureLocation}, #{arrivalLocation}, #{orderTime}, #{status})")
    void insert(Order order);

    @Delete("DELETE FROM orders WHERE id = #{orderId}")
    void delete(Order order);

    @Select("SELECT * FROM orders WHERE user_id = #{userId}")
    List<Order> selectByUserId(String userId);
}
