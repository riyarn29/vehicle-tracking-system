package com.vehicle.geofencing.kafka;

import com.vehicle.geofencing.service.GeofenceDetectionService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class VehicleLocationConsumer {

    private final GeofenceDetectionService geofenceDetectionService;

    public VehicleLocationConsumer(GeofenceDetectionService geofenceDetectionService) {
        this.geofenceDetectionService = geofenceDetectionService;
    }

    @KafkaListener(topics = "vehicle-location")
    public void consumeLocation(VehicleLocationEvent event) {

        geofenceDetectionService.checkVehicleLocation(
                event.getVehicleId(),
                event.getLatitude(),
                event.getLongitude()
        );
    }
}