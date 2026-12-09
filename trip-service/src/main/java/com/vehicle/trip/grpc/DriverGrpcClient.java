package com.vehicle.trip.grpc;

import com.vehicle.driver.grpc.DriverGrpcServiceGrpc;
import com.vehicle.driver.grpc.DriverRequest;
import com.vehicle.driver.grpc.UpdateDriverRequest;
import com.vehicle.driver.grpc.DriverResponse;

import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Component;

@Component
public class DriverGrpcClient {

    @GrpcClient(
            value = "driver-service",
            interceptors = {JwtClientInterceptor.class}
    )
    private DriverGrpcServiceGrpc.DriverGrpcServiceBlockingStub driverStub;

    public DriverResponse getDriverStatus(Long driverId) {

        DriverRequest request = DriverRequest.newBuilder()
                .setDriverId(driverId)
                .build();

        return driverStub.getDriverStatus(request);
    }

    public DriverResponse updateDriverStatus(Long driverId, String status) {

        UpdateDriverRequest request = UpdateDriverRequest.newBuilder()
                .setDriverId(driverId)
                .setStatus(status)
                .build();

        return driverStub.updateDriverStatus(request);
    }
}