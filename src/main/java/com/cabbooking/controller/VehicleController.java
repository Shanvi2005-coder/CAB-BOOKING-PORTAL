package com.cabbooking.controller;

import com.cabbooking.entity.Vehicle;
import com.cabbooking.service.VehicleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vehicles")
public class VehicleController {

    private final VehicleService service;

    public VehicleController(VehicleService service) {
        this.service = service;
    }

    @PostMapping
    public Vehicle addVehicle(
            @RequestBody Vehicle vehicle){

        return service.addVehicle(vehicle);
    }

    @GetMapping
    public List<Vehicle> getVehicles(){

        return service.getVehicles();

    }

    @GetMapping("/{id}")
    public Vehicle getVehicle(
            @PathVariable Long id){

        return service.getVehicle(id);

    }

    @DeleteMapping("/{id}")
    public String deleteVehicle(
            @PathVariable Long id){

        service.deleteVehicle(id);

        return "Vehicle deleted";

    }

}
