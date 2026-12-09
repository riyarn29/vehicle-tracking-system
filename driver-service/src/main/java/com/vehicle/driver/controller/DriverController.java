package com.vehicle.driver.controller;

import com.vehicle.driver.entity.Driver;
import com.vehicle.driver.enums.DriverStatus;
import com.vehicle.driver.service.DriverService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/drivers")
public class DriverController {

    private final DriverService driverService;

    public DriverController(DriverService driverService) {
        this.driverService = driverService;
    }

    @PostMapping
    public Driver addDriver(@Valid @RequestBody Driver driver) {
        return driverService.addDriver(driver);
    }

    @GetMapping
    public List<Driver> getAllDrivers() {
        return driverService.getAllDrivers();
    }

    @GetMapping("/{id}")
    public Driver getDriverById(@PathVariable Long id) {
        return driverService.getDriverById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteDriver(@PathVariable Long id) {
        driverService.deleteDriver(id);
    }


    @PutMapping("/{id}")
    public Driver updateDriver(
            @PathVariable Long id,
            @Valid @RequestBody Driver driver) {

        return driverService.updateDriver(id, driver);
    }

    @PatchMapping("/{id}/status")
    public Driver updateDriverStatus(
            @PathVariable Long id,
            @RequestBody DriverStatus status) {

        return driverService.updateDriverStatus(id, status);
    }

    @GetMapping("/search")
    public Driver searchDriver(@RequestParam String licenseNumber) {
        return driverService.searchByLicenseNumber(licenseNumber);
    }

    @GetMapping("/status/{status}")
    public List<Driver> getDriversByStatus(
            @PathVariable DriverStatus status) {

        return driverService.getDriversByStatus(status);
    }

    @GetMapping("/{id}/status")
    public DriverStatus getDriverStatus(@PathVariable Long id) {
        return driverService.getDriverById(id).getStatus();
    }
}