package com.vehicle.geofencing.repository;

import com.vehicle.geofencing.entity.GeofenceEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GeofenceEventRepository
        extends JpaRepository<GeofenceEvent, Long> {
}