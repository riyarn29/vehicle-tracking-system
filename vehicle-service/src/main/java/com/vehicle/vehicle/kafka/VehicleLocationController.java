
package com.vehicle.vehicle.kafka;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleLocationController {

    private final VehicleLocationProducer producer;

    public VehicleLocationController(VehicleLocationProducer producer) {
        this.producer = producer;
    }

    @PostMapping("/{vehicleId}/location")
    public ResponseEntity<String> updateLocation(
            @PathVariable Long vehicleId,
            @RequestBody VehicleLocationRequest request) {

        VehicleLocationEvent event = new VehicleLocationEvent(
                vehicleId,
                request.getLatitude(),
                request.getLongitude(),
                LocalDateTime.now()
        );

        producer.sendLocation(event);

        return ResponseEntity.ok("Vehicle location published to Kafka");
    }
}
