package com.vehicle.vehicle.service;
import com.vehicle.vehicle.enums.VehicleStatus;
import com.vehicle.vehicle.entity.Vehicle;
import com.vehicle.vehicle.exception.DuplicateVehicleException;
import com.vehicle.vehicle.exception.VehicleNotFoundException;
import com.vehicle.vehicle.repository.VehicleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehicleService {

    private final VehicleRepository vehicleRepository;

    public VehicleService(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    // Add vehicle
    public Vehicle addVehicle(Vehicle vehicle) {

        if (vehicleRepository.existsByVehicleNumber(vehicle.getVehicleNumber())) {
            throw new DuplicateVehicleException("Vehicle number already exists!");
        }

        return vehicleRepository.save(vehicle);
    }

    // Get all vehicles
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    // Get vehicle by ID
    public Vehicle getVehicleById(Long id) {
        return vehicleRepository.findById(id)
                .orElseThrow(() ->
                        new VehicleNotFoundException(
                                "Vehicle not found with id: " + id
                        )
                );
    }

    // Delete vehicle
    public void deleteVehicle(Long id) {
        vehicleRepository.deleteById(id);
    }

    public Vehicle updateVehicle(Long id, Vehicle updatedVehicle) {

        Vehicle existingVehicle = getVehicleById(id);

        existingVehicle.setVehicleNumber(updatedVehicle.getVehicleNumber());
        existingVehicle.setModel(updatedVehicle.getModel());
        existingVehicle.setType(updatedVehicle.getType());
        existingVehicle.setStatus(updatedVehicle.getStatus());

        return vehicleRepository.save(existingVehicle);
    }

    public List<Vehicle> getVehiclesByStatus(VehicleStatus status) {
        return vehicleRepository.findByStatus(status);
    }


    public Vehicle updateVehicleStatus(Long id, VehicleStatus status) {

        Vehicle vehicle = getVehicleById(id);

        vehicle.setStatus(status);

        return vehicleRepository.save(vehicle);
    }

    public Vehicle searchByVehicleNumber(String vehicleNumber) {
        return vehicleRepository.findByVehicleNumber(vehicleNumber)
                .orElseThrow(() ->
                        new VehicleNotFoundException(
                                "Vehicle not found: " + vehicleNumber
                        )
                );
    }

}
