package com.vehicle.driver.grpc;

import com.vehicle.driver.entity.Driver;
import com.vehicle.driver.enums.DriverStatus;
import com.vehicle.driver.service.DriverService;

import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService(interceptors = {JwtServerInterceptor.class})
public class DriverGrpcServer extends DriverGrpcServiceGrpc.DriverGrpcServiceImplBase {

    private final DriverService driverService;

    public DriverGrpcServer(DriverService driverService) {
        this.driverService = driverService;
    }

    @Override
    public void getDriverStatus(
            DriverRequest request,
            StreamObserver<DriverResponse> responseObserver) {

        try {
            Driver driver = driverService.getDriverById(
                    request.getDriverId()
            );

            DriverResponse response = DriverResponse.newBuilder()
                    .setDriverId(driver.getId())
                    .setStatus(driver.getStatus().name())
                    .setMessage("Driver found successfully")
                    .build();

            responseObserver.onNext(response);
            responseObserver.onCompleted();

        } catch (Exception e) {
            responseObserver.onError(
                    Status.NOT_FOUND
                            .withDescription(e.getMessage())
                            .asRuntimeException()
            );
        }
    }

    @Override
    public void updateDriverStatus(
            UpdateDriverRequest request,
            StreamObserver<DriverResponse> responseObserver) {

        try {
            DriverStatus status = DriverStatus.valueOf(
                    request.getStatus().toUpperCase()
            );

            Driver driver = driverService.updateDriverStatus(
                    request.getDriverId(),
                    status
            );

            DriverResponse response = DriverResponse.newBuilder()
                    .setDriverId(driver.getId())
                    .setStatus(driver.getStatus().name())
                    .setMessage("Driver status updated successfully")
                    .build();

            responseObserver.onNext(response);
            responseObserver.onCompleted();

        } catch (IllegalArgumentException e) {
            responseObserver.onError(
                    Status.INVALID_ARGUMENT
                            .withDescription("Invalid driver status")
                            .asRuntimeException()
            );

        } catch (Exception e) {
            responseObserver.onError(
                    Status.NOT_FOUND
                            .withDescription(e.getMessage())
                            .asRuntimeException()
            );
        }
    }
}