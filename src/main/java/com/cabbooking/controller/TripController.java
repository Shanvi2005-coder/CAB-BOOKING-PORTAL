package com.cabbooking.controller;

import com.cabbooking.entity.Trip;
import com.cabbooking.service.TripService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/trips")
public class TripController {

    private final TripService tripService;

    public TripController(TripService tripService) {
        this.tripService = tripService;
    }

    // Create Trip

    @PostMapping
    public Trip createTrip(@RequestBody Trip trip) {
        return tripService.createTrip(trip);
    }

    // Get All Trips

    @GetMapping
    public List<Trip> getAllTrips() {
        return tripService.getAllTrips();
    }

    // Get Trip By id

    @GetMapping("/{id}")
    public Trip getTrip(@PathVariable Long id) {
        return tripService.getTripById(id);
    }

    // Start Trip

    @PutMapping("/start/{id}")
    public Trip startTrip(@PathVariable Long id) {
        return tripService.startTrip(id);
    }

    // End Trip

    @PutMapping("/end/{id}")
    public Trip endTrip(@PathVariable Long id) {
        return tripService.endTrip(id);
    }

    // Delete Trip

    @DeleteMapping("/{id}")
    public String deleteTrip(@PathVariable Long id) {

        tripService.deleteTrip(id);

        return "Trip deleted successfully";

    }

}