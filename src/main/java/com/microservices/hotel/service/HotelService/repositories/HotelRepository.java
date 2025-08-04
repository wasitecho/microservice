package com.microservices.hotel.service.HotelService.repositories;

import com.microservices.hotel.service.HotelService.entities.Hotels;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HotelRepository extends JpaRepository<Hotels , String > {
}
