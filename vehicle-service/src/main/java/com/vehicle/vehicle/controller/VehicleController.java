package com.vehicle.vehicle.controller;

import com.vehicle.vehicle.entity.Vehicle;
import com.vehicle.vehicle.enums.VehicleStatus;
import com.vehicle.vehicle.service.VehicleService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    // Add vehicle
    @PostMapping
    public Vehicle addVehicle(@Valid @RequestBody Vehicle vehicle) {
        return vehicleService.addVehicle(vehicle);
    }

    // Get all vehicles
    @GetMapping
    public List<Vehicle> getAllVehicles() {
        return vehicleService.getAllVehicles();
    }

    // Get vehicle by ID
    @GetMapping("/{id}")
    public Vehicle getVehicleById(@PathVariable Long id) {
        return vehicleService.getVehicleById(id);
    }

    // Update complete vehicle
    @PutMapping("/{id}")
    public Vehicle updateVehicle(
            @PathVariable Long id,
            @Valid @RequestBody Vehicle vehicle) {

        return vehicleService.updateVehicle(id, vehicle);
    }

    // Update vehicle status
    @PatchMapping("/{id}/status")
    public Vehicle updateVehicleStatus(
            @PathVariable Long id,
            @RequestBody VehicleStatus status) {

        return vehicleService.updateVehicleStatus(id, status);
    }

    // Delete vehicle
    @DeleteMapping("/{id}")
    public void deleteVehicle(@PathVariable Long id) {
        vehicleService.deleteVehicle(id);
    }

    @GetMapping("/search")
    public Vehicle searchVehicle(@RequestParam String vehicleNumber) {
        return vehicleService.searchByVehicleNumber(vehicleNumber);
    }

    @GetMapping("/status/{status}")
    public List<Vehicle> getVehiclesByStatus(
            @PathVariable VehicleStatus status) {

        return vehicleService.getVehiclesByStatus(status);
    }

    @GetMapping("/{id}/status")
    public VehicleStatus getVehicleStatus(@PathVariable Long id) {
        return vehicleService.getVehicleById(id).getStatus();
    }

}
