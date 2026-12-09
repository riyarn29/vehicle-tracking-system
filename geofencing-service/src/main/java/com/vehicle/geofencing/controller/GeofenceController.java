
package com.vehicle.geofencing.controller;

import com.vehicle.geofencing.dto.GeofenceRequest;
import com.vehicle.geofencing.entity.Geofence;
import com.vehicle.geofencing.service.GeofenceService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/geofences")
public class GeofenceController {

    private final GeofenceService geofenceService;

    public GeofenceController(GeofenceService geofenceService) {
        this.geofenceService = geofenceService;
    }

    @PostMapping
    public Geofence createGeofence(@RequestBody GeofenceRequest request) {
        return geofenceService.createGeofence(request);
    }

    @GetMapping
    public List<Geofence> getAllGeofences() {
        return geofenceService.getAllGeofences();
    }
}
