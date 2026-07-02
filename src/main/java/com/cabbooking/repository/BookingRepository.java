package com.cabbooking.repository;

import com.cabbooking.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository
        extends JpaRepository<Booking,Long> {

}
