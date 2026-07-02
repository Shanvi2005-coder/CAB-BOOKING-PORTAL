package com.cabbooking.service;

import com.cabbooking.entity.Driver;
import com.cabbooking.repository.DriverRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DriverService {

    private final DriverRepository repository;

    public DriverService(DriverRepository repository) {
        this.repository = repository;
    }

    public Driver addDriver(Driver driver){
        return repository.save(driver);
    }

    public List<Driver> getDrivers(){
        return repository.findAll();
    }

    public Driver getDriver(Long id){
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Driver not found"));
    }

    public void deleteDriver(Long id){
        repository.deleteById(id);
    }

}