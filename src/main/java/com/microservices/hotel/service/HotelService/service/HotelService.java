package com.microservices.hotel.service.HotelService.service;

import com.microservices.hotel.service.HotelService.entities.Hotels;

import java.util.List;

public interface HotelService {

    Hotels create(Hotels hotels);

    Hotels getHotelById(String hotelId);

    List<Hotels> getall();
}
