package com.vehicle.trip.grpc;

import com.vehicle.vehicle.grpc.VehicleGrpcServiceGrpc;
import com.vehicle.vehicle.grpc.VehicleRequest;
import com.vehicle.vehicle.grpc.UpdateVehicleRequest;
import com.vehicle.vehicle.grpc.VehicleResponse;

import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Component;

@Component
public class VehicleGrpcClient {

    @GrpcClient(
            value = "vehicle-service",
            interceptors = {JwtClientInterceptor.class}
    )    private VehicleGrpcServiceGrpc.VehicleGrpcServiceBlockingStub vehicleStub;

    public VehicleResponse getVehicleStatus(Long vehicleId) {

        VehicleRequest request = VehicleRequest.newBuilder()
                .setVehicleId(vehicleId)
                .build();

        return vehicleStub.getVehicleStatus(request);
    }

    public VehicleResponse updateVehicleStatus(Long vehicleId, String status) {

        UpdateVehicleRequest request = UpdateVehicleRequest.newBuilder()
                .setVehicleId(vehicleId)
                .setStatus(status)
                .build();

        return vehicleStub.updateVehicleStatus(request);
    }
}