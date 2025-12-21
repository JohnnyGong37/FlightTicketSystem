package com.example.flightticketsystem;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.flightticketsystem.mapper")
public class FlightTicketSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(FlightTicketSystemApplication.class, args);
    }

}
