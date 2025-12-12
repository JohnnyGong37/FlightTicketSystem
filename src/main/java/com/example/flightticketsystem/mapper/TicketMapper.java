package com.example.flightticketsystem.mapper;

import com.example.flightticketsystem.entity.Ticket;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface TicketMapper {

    @Select("SELECT * FROM ticket WHERE flight_number = #{flightNumber}")
    Ticket selectById(String id);

    List<Ticket> selectByConditions(String departureLocation, String arrivalLocation, String departureDate);
}
