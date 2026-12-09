
package com.vehicle.vehicle.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class VehicleLocationProducer {

    private static final String TOPIC = "vehicle-location";

    private final KafkaTemplate<String, VehicleLocationEvent> kafkaTemplate;

    public VehicleLocationProducer(
            KafkaTemplate<String, VehicleLocationEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendLocation(VehicleLocationEvent event) {

        kafkaTemplate.send(
                TOPIC,
                String.valueOf(event.getVehicleId()),
                event
        );

    }
}
