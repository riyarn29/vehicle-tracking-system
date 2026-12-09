
package com.vehicle.geofencing.service;

import com.vehicle.geofencing.dto.GeofenceRequest;
import com.vehicle.geofencing.dto.GeoapifyLocation;
import com.vehicle.geofencing.entity.Geofence;
import com.vehicle.geofencing.repository.GeofenceRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GeofenceService {

    private final GeofenceRepository geofenceRepository;
    private final GeoapifyService geoapifyService;

    public GeofenceService(
            GeofenceRepository geofenceRepository,
            GeoapifyService geoapifyService) {

        this.geofenceRepository = geofenceRepository;
        this.geoapifyService = geoapifyService;
    }

    public Geofence createGeofence(GeofenceRequest request) {

        GeoapifyLocation location =
                geoapifyService.searchAddress(request.getAddress());

        Geofence geofence = new Geofence();

        geofence.setName(request.getName());
        geofence.setLatitude(location.getLat());
        geofence.setLongitude(location.getLon());
        geofence.setRadius(request.getRadius());

        return geofenceRepository.save(geofence);
    }

    public List<Geofence> getAllGeofences() {
        return geofenceRepository.findAll();
    }
}
