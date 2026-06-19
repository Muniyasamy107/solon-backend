package com.example.demo.repository;

import com.example.demo.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    // 
    List<Booking> findByEmail(String email);

    // 
    List<Booking> findByStatus(String status);

    // 
    List<Booking> findByDate(String date);

    // 
    List<Booking> findByStatusAndAmountNotNull(String status);

    // 
    List<Booking> findByContact(String contact);
}