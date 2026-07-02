package com.cabbooking.controller;

import com.cabbooking.entity.Driver;
import com.cabbooking.service.DriverService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/drivers")
public class DriverController {

    private final DriverService service;

    public DriverController(DriverService service) {
        this.service = service;
    }

    @PostMapping
    public Driver addDriver(
            @RequestBody Driver driver){

        return service.addDriver(driver);
    }

    @GetMapping
    public List<Driver> getDrivers(){
        return service.getDrivers();
    }

    @GetMapping("/{id}")
    public Driver getDriver(
            @PathVariable Long id){

        return service.getDriver(id);
    }

    @DeleteMapping("/{id}")
    public String deleteDriver(
            @PathVariable Long id){

        service.deleteDriver(id);

        return "Driver deleted";
    }

}