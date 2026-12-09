package com.vehicle.trip.repository;

import com.vehicle.trip.entity.Trip;
import com.vehicle.trip.enums.TripStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TripRepository extends JpaRepository<Trip, Long> {

    List<Trip> findByStatus(TripStatus status);
}