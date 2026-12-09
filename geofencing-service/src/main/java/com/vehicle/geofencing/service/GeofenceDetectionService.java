
package com.vehicle.geofencing.service;

import com.vehicle.geofencing.entity.Geofence;
import com.vehicle.geofencing.entity.GeofenceEvent;
import com.vehicle.geofencing.repository.GeofenceRepository;
import com.vehicle.geofencing.repository.GeofenceEventRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class GeofenceDetectionService {

    private final GeofenceRepository geofenceRepository;
    private final DistanceCalculator distanceCalculator;
    private final GeofenceEventRepository geofenceEventRepository;

    // Remember previous state of each vehicle and geofence
    private final Map<String, Boolean> previousStates = new HashMap<>();

    public GeofenceDetectionService(
            GeofenceRepository geofenceRepository,
            DistanceCalculator distanceCalculator,
            GeofenceEventRepository geofenceEventRepository) {

        this.geofenceRepository = geofenceRepository;
        this.distanceCalculator = distanceCalculator;
        this.geofenceEventRepository = geofenceEventRepository;
    }

    public void checkVehicleLocation(
            Long vehicleId,
            double latitude,
            double longitude) {

        // Get all geofences from MySQL
        List<Geofence> geofences = geofenceRepository.findAll();

        // Check vehicle location against every geofence
        for (Geofence geofence : geofences) {

            // Calculate distance from geofence centre
            double distance = distanceCalculator.calculateDistance(
                    latitude,
                    longitude,
                    geofence.getLatitude(),
                    geofence.getLongitude()
            );

            // Check whether vehicle is inside the radius
            boolean isInside = distance <= geofence.getRadius();

            // Unique key for vehicle + geofence
            String key = vehicleId + "-" + geofence.getId();

            // Get previous location state
            Boolean wasInside = previousStates.get(key);

            // Vehicle entered the geofence
            if (wasInside != null && !wasInside && isInside) {

                System.out.println(
                        "ENTRY: Vehicle " + vehicleId
                                + " entered " + geofence.getName()
                );

                saveGeofenceEvent(
                        vehicleId,
                        geofence.getId(),
                        "ENTRY"
                );
            }

            // Vehicle exited the geofence
            else if (wasInside != null && wasInside && !isInside) {

                System.out.println(
                        "EXIT: Vehicle " + vehicleId
                                + " left " + geofence.getName()
                );

                saveGeofenceEvent(
                        vehicleId,
                        geofence.getId(),
                        "EXIT"
                );
            }

            // First location or no change
            else {

                System.out.println(
                        "Vehicle " + vehicleId
                                + (isInside ? " is INSIDE " : " is OUTSIDE ")
                                + geofence.getName()
                );
            }

            // Update latest state
            previousStates.put(key, isInside);
        }
    }

    // Save ENTRY/EXIT event in MySQL
    private void saveGeofenceEvent(
            Long vehicleId,
            Long geofenceId,
            String eventType) {

        GeofenceEvent event = new GeofenceEvent();

        event.setVehicleId(vehicleId);
        event.setGeofenceId(geofenceId);
        event.setEventType(eventType);
        event.setEventTime(LocalDateTime.now());

        geofenceEventRepository.save(event);

        System.out.println("Geofence event saved: " + eventType);
    }
}
