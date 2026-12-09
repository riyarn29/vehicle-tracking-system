
package com.vehicle.trip.service;

import com.vehicle.trip.entity.Trip;
import com.vehicle.trip.enums.TripStatus;
import com.vehicle.trip.exception.TripNotFoundException;
import com.vehicle.trip.grpc.DriverGrpcClient;
import com.vehicle.trip.grpc.VehicleGrpcClient;
import com.vehicle.trip.repository.TripRepository;

import org.springframework.http.*;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class TripService {

    private final TripRepository tripRepository;
    private final VehicleGrpcClient vehicleGrpcClient;
    private final DriverGrpcClient driverGrpcClient;

    public TripService(
            TripRepository tripRepository,

            VehicleGrpcClient vehicleGrpcClient,
            DriverGrpcClient driverGrpcClient) {

        this.tripRepository = tripRepository;

        this.vehicleGrpcClient = vehicleGrpcClient;
        this.driverGrpcClient = driverGrpcClient;
    }

    public Trip addTrip(Trip trip) {
        return tripRepository.save(trip);
    }

    public List<Trip> getAllTrips() {
        return tripRepository.findAll();
    }

    public Trip getTripById(Long id) {
        return tripRepository.findById(id)
                .orElseThrow(() ->
                        new TripNotFoundException("Trip not found with id: " + id));
    }

    public void deleteTrip(Long id) {
        getTripById(id);
        tripRepository.deleteById(id);
    }

    public Trip updateTrip(Long id, Trip updatedTrip) {

        Trip trip = getTripById(id);

        trip.setSource(updatedTrip.getSource());
        trip.setDestination(updatedTrip.getDestination());
        trip.setDriverId(updatedTrip.getDriverId());
        trip.setVehicleId(updatedTrip.getVehicleId());
        trip.setTripDate(updatedTrip.getTripDate());

        return tripRepository.save(trip);
    }

    public Trip updateTripStatus(Long id, TripStatus status) {

        Trip trip = getTripById(id);
        trip.setStatus(status);

        return tripRepository.save(trip);
    }

    public List<Trip> getTripsByStatus(TripStatus status) {
        return tripRepository.findByStatus(status);
    }

    // Assign Driver and Vehicle
    public Trip assignDriverAndVehicle(
            Long tripId,
            Long driverId,
            Long vehicleId) {

        Trip trip = getTripById(tripId);

        // Check trip status
        if (trip.getStatus() != TripStatus.SCHEDULED) {
            throw new RuntimeException("Only scheduled trips can be assigned");
        }

        // Get driver status
        String driverStatus = driverGrpcClient
                .getDriverStatus(driverId)
                .getStatus();

        if (!"AVAILABLE".equals(driverStatus)) {
            throw new RuntimeException("Driver is not available");
        }

        // Get vehicle status
        String vehicleStatus = vehicleGrpcClient
                .getVehicleStatus(vehicleId)
                .getStatus();
        if (!"AVAILABLE".equals(vehicleStatus)) {
            throw new RuntimeException("Vehicle is not available");
        }

        // Update driver status
        driverGrpcClient.updateDriverStatus(driverId, "ASSIGNED");
        // Update vehicle status
        vehicleGrpcClient.updateVehicleStatus(vehicleId, "ASSIGNED");

        // Save driver and vehicle IDs in trip
        trip.setDriverId(driverId);
        trip.setVehicleId(vehicleId);

        return tripRepository.save(trip);
    }

    // Complete Trip
    public Trip completeTrip(Long id) {

        Trip trip = getTripById(id);

        if (trip.getStatus() != TripStatus.IN_PROGRESS) {
            throw new RuntimeException(
                    "Only in-progress trips can be completed");
        }

        releaseDriverAndVehicle(trip);

        trip.setStatus(TripStatus.COMPLETED);

        return tripRepository.save(trip);
    }

    // Cancel Trip
    public Trip cancelTrip(Long id) {

        Trip trip = getTripById(id);

        if (trip.getStatus() == TripStatus.COMPLETED ||
                trip.getStatus() == TripStatus.CANCELLED) {

            throw new RuntimeException("Trip cannot be cancelled");
        }

        if (trip.getDriverId() != null && trip.getVehicleId() != null) {
            releaseDriverAndVehicle(trip);
        }

        trip.setStatus(TripStatus.CANCELLED);

        return tripRepository.save(trip);
    }

    // Release assigned resources
    private void releaseDriverAndVehicle(Trip trip) {

        driverGrpcClient.updateDriverStatus(
                trip.getDriverId(),
                "AVAILABLE"
        );

        vehicleGrpcClient.updateVehicleStatus(
                trip.getVehicleId(),
                "AVAILABLE"
        );
    }



    public Trip startTrip(Long id) {

        Trip trip = getTripById(id);

        if (trip.getStatus() != TripStatus.SCHEDULED) {
            throw new RuntimeException("Only scheduled trips can be started");
        }

        if (trip.getDriverId() == null || trip.getVehicleId() == null) {
            throw new RuntimeException("Assign driver and vehicle first");
        }

        trip.setStatus(TripStatus.IN_PROGRESS);

        return tripRepository.save(trip);
    }
}
