package com.microservices.hotel.service.HotelService.service;

import com.microservices.hotel.service.HotelService.entities.Hotels;
import com.microservices.hotel.service.HotelService.exceptions.ResourceNotFoundException;
import com.microservices.hotel.service.HotelService.repositories.HotelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ImplHotelService implements HotelService{
    @Autowired
    private HotelRepository hotelRepository;


    @Override
    public Hotels create(Hotels hotels) {
        String randomId = UUID.randomUUID().toString();
        hotels.setHotelId(randomId);
        return  hotelRepository.save(hotels);
    }

    @Override
    public Hotels getHotelById(String hotelId) {
        return hotelRepository.findById(hotelId).orElseThrow(() -> new ResourceNotFoundException("hotelid not found: "+hotelId));
    }

    @Override
    public List<Hotels> getall() {
        return hotelRepository.findAll();
    }
}
