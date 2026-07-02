package com.cabbooking.service;

import com.cabbooking.entity.Trip;
import com.cabbooking.repository.TripRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TripService {

    private final TripRepository tripRepository;

    public TripService(TripRepository tripRepository) {
        this.tripRepository = tripRepository;
    }

    // Create Trip

    public Trip createTrip(Trip trip) {
        return tripRepository.save(trip);
    }

    // Get All Trips

    public List<Trip> getAllTrips() {
        return tripRepository.findAll();
    }

    // Get Trip By Id

    public Trip getTripById(Long id) {

        return tripRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Trip not found"));
    }

    // Start Trip

    public Trip startTrip(Long id) {

        Trip trip = getTripById(id);

        trip.setStatus("STARTED");
        trip.setStartTime(LocalDateTime.now());

        return tripRepository.save(trip);

    }

    // End Trip

    public Trip endTrip(Long id) {

        Trip trip = getTripById(id);

        trip.setStatus("COMPLETED");
        trip.setEndTime(LocalDateTime.now());

        return tripRepository.save(trip);

    }

    // Delete Trip

    public void deleteTrip(Long id) {
        tripRepository.deleteById(id);
    }

}