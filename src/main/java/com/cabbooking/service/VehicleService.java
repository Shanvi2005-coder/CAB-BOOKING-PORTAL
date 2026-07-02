package com.cabbooking.service;

import com.cabbooking.entity.Vehicle;
import com.cabbooking.repository.VehicleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleService {

    private final VehicleRepository repository;

    public VehicleService(VehicleRepository repository) {
        this.repository = repository;
    }

    public Vehicle addVehicle(Vehicle vehicle){
        return repository.save(vehicle);
    }

    public List<Vehicle> getVehicles(){
        return repository.findAll();
    }

    public Vehicle getVehicle(Long id){
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Vehicle not found"));
    }

    public void deleteVehicle(Long id){
        repository.deleteById(id);
    }

}

