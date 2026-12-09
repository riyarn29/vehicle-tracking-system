package com.vehicle.vehicle.kafka;

import java.time.LocalDateTime;

public class VehicleLocationEvent {

    private Long vehicleId;
    private double latitude;
    private double longitude;
    private LocalDateTime timestamp;

    public VehicleLocationEvent() {
    }

    public VehicleLocationEvent(Long vehicleId, double latitude,
                                double longitude, LocalDateTime timestamp) {
        this.vehicleId = vehicleId;
        this.latitude = latitude;
        this.longitude = longitude;
        this.timestamp = timestamp;
    }

    public Long getVehicleId() {
        return vehicleId;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setVehicleId(Long vehicleId) {
        this.vehicleId = vehicleId;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
