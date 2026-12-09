package com.vehicle.geofencing.controller;

import com.vehicle.geofencing.entity.GeofenceEvent;
import com.vehicle.geofencing.repository.GeofenceEventRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/geofence-events")
public class GeofenceEventController {

    private final GeofenceEventRepository geofenceEventRepository;

    public GeofenceEventController(
            GeofenceEventRepository geofenceEventRepository) {
        this.geofenceEventRepository = geofenceEventRepository;
    }

    @GetMapping
    public List<GeofenceEvent> getAllEvents() {
        return geofenceEventRepository.findAll();
    }
}
