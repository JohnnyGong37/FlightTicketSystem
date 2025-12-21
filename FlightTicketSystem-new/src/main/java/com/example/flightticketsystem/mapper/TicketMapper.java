package com.example.flightticketsystem.mapper;

import com.example.flightticketsystem.entity.Ticket;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

public interface TicketMapper {

    @Select("SELECT * FROM ticket WHERE flight_number = #{flightNumber}")
    Ticket selectById(String id);

    @Update("UPDATE ticket SET remaining_seats = #{remainingSeats} WHERE flight_number = #{flightNumber}")
    void update(Ticket ticket);


    List<Ticket> selectByConditions(String departureLocation, String arrivalLocation, String departureDate);
}
