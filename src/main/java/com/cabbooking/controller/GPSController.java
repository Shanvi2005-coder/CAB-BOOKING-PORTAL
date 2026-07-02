package com.cabbooking.controller;

import com.cabbooking.entity.Driver;
import com.cabbooking.repository.DriverRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/gps")
public class GPSController {

    private final DriverRepository driverRepository;

    public GPSController(
            DriverRepository driverRepository) {

        this.driverRepository = driverRepository;
    }

    @PutMapping("/update/{id}")
    public Driver updateLocation(

            @PathVariable Long id,

            @RequestParam Double lat,

            @RequestParam Double lng

    ){

        Driver driver =
                driverRepository.findById(id)
                        .orElseThrow();

        driver.setCurrentLatitude(lat);

        driver.setCurrentLongitude(lng);

        return driverRepository.save(driver);

    }

}