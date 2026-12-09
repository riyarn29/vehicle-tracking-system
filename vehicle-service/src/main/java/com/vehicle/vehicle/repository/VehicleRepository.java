package com.vehicle.vehicle.repository;

import com.vehicle.vehicle.entity.Vehicle;
import com.vehicle.vehicle.enums.VehicleStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    boolean existsByVehicleNumber(String vehicleNumber);

    Optional<Vehicle> findByVehicleNumber(String vehicleNumber);

    List<Vehicle> findByStatus(VehicleStatus status);
}
