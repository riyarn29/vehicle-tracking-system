package com.vehicle.driver.service;

import com.vehicle.driver.entity.Driver;
import com.vehicle.driver.enums.DriverStatus;
import com.vehicle.driver.exception.DuplicateDriverException;
import com.vehicle.driver.repository.DriverRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DriverService {

    private final DriverRepository driverRepository;

    public DriverService(DriverRepository driverRepository) {

        this.driverRepository = driverRepository;
    }

    public Driver addDriver(Driver driver) {

        if (driverRepository.existsByLicenseNumber(driver.getLicenseNumber())) {
            throw new DuplicateDriverException("License number already exists!");
        }

        return driverRepository.save(driver);
    }

    public List<Driver> getAllDrivers() {
        return driverRepository.findAll();
    }

    public Driver getDriverById(Long id) {
        return driverRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Driver not found"));
    }

    public void deleteDriver(Long id) {

        driverRepository.deleteById(id);
    }

    public Driver updateDriver(Long id, Driver updatedDriver) {

        Driver driver = getDriverById(id);

        driver.setName(updatedDriver.getName());
        driver.setLicenseNumber(updatedDriver.getLicenseNumber());
        driver.setPhoneNumber(updatedDriver.getPhoneNumber());
        driver.setExperience(updatedDriver.getExperience());

        return driverRepository.save(driver);
    }

    public Driver updateDriverStatus(Long id, DriverStatus status) {

        Driver driver = getDriverById(id);
        driver.setStatus(status);

        return driverRepository.save(driver);
    }

    public Driver searchByLicenseNumber(String licenseNumber) {
        return driverRepository.findByLicenseNumber(licenseNumber)
                .orElseThrow(() -> new RuntimeException("Driver not found"));
    }

    public List<Driver> getDriversByStatus(DriverStatus status) {
        return driverRepository.findByStatus(status);
    }

}