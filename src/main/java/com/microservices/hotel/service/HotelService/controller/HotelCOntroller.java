package com.microservices.hotel.service.HotelService.controller;

import com.microservices.hotel.service.HotelService.entities.Hotels;
import com.microservices.hotel.service.HotelService.service.HotelService;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.liquibase.LiquibaseProperties;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hotel")
public class HotelCOntroller {

    @Autowired
    private HotelService hotelService;

    @GetMapping
    public ResponseEntity<List<Hotels>> getAllHotels(){
        List<Hotels> hotels = hotelService.getall();
        return ResponseEntity.ok(hotels);
    }
    @GetMapping("/{hotelId}")
    public  ResponseEntity<Hotels> getHotelById(@PathVariable  String hotelId){
        Hotels hotels = hotelService.getHotelById(hotelId);
        return ResponseEntity.ok(hotels);
    }

    @PostMapping
    public ResponseEntity<Hotels> addHotel(@RequestBody  Hotels hotels){
        Hotels hotels1 = hotelService.create(hotels);
        return ResponseEntity.status(HttpStatus.CREATED).body(hotels1);
    }

}
