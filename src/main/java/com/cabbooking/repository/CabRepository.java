package com.cabbooking.repository;

import com.cabbooking.entity.Cab;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CabRepository
        extends JpaRepository<Cab, Long> {

}