package com.vehicle.trip.controller;

import com.vehicle.trip.entity.Trip;
import com.vehicle.trip.enums.TripStatus;
import com.vehicle.trip.repository.TripRepository;
import com.vehicle.trip.service.TripService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trips")
public class TripController {

    private final TripService tripService;
    private final TripRepository tripRepository;


    public TripController(TripService tripService, TripRepository tripRepository) {
        this.tripService = tripService;
        this.tripRepository = tripRepository;
    }

    @PostMapping
    public Trip addTrip(@Valid @RequestBody Trip trip) {
        return tripService.addTrip(trip);
    }


    @GetMapping
    public List<Trip> getAllTrips() {
        return tripService.getAllTrips();
    }

    @GetMapping("/{id}")
    public Trip getTripById(@PathVariable Long id) {
        return tripService.getTripById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteTrip(@PathVariable Long id) {
        tripService.deleteTrip(id);
    }

    @PutMapping("/{id}")
    public Trip updateTrip(
            @PathVariable Long id,
            @Valid @RequestBody Trip trip) {

        return tripService.updateTrip(id, trip);
    }


    @PatchMapping("/{id}/status")
    public Trip updateTripStatus(
            @PathVariable Long id,
            @RequestBody TripStatus status) {

        return tripService.updateTripStatus(id, status);
    }

    @GetMapping("/status/{status}")
    public List<Trip> getTripsByStatus(
            @PathVariable TripStatus status) {

        return tripService.getTripsByStatus(status);
    }

    @PatchMapping("/{id}/assign")
    public Trip assignDriverAndVehicle(
            @PathVariable Long id,
            @RequestParam Long driverId,
            @RequestParam Long vehicleId) {

        return tripService.assignDriverAndVehicle(
                id, driverId, vehicleId
        );
    }

    @PatchMapping("/{id}/complete")
    public Trip completeTrip(@PathVariable Long id) {
        return tripService.completeTrip(id);
    }

    @PatchMapping("/{id}/cancel")
    public Trip cancelTrip(@PathVariable Long id) {
        return tripService.cancelTrip(id);
    }

    @PatchMapping("/{id}/start")
    public Trip startTrip(@PathVariable Long id) {
        return tripService.startTrip(id);
    }


}


