package com.vehicle.vehicle.grpc;

import com.vehicle.vehicle.entity.Vehicle;
import com.vehicle.vehicle.enums.VehicleStatus;
import com.vehicle.vehicle.exception.VehicleNotFoundException;
import com.vehicle.vehicle.service.VehicleService;

import io.grpc.Status;
import io.grpc.stub.StreamObserver;

import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService(interceptors = {JwtServerInterceptor.class})
public class VehicleGrpcServer
        extends VehicleGrpcServiceGrpc.VehicleGrpcServiceImplBase {

    private final VehicleService vehicleService;

    public VehicleGrpcServer(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    // Get vehicle status
    @Override
    public void getVehicleStatus(
            VehicleRequest request,
            StreamObserver<VehicleResponse> responseObserver) {

        try {
            Vehicle vehicle = vehicleService.getVehicleById(
                    request.getVehicleId()
            );

            VehicleResponse response = VehicleResponse.newBuilder()
                    .setVehicleId(vehicle.getId())
                    .setStatus(vehicle.getStatus().name())
                    .setMessage("Vehicle status fetched successfully")
                    .build();

            responseObserver.onNext(response);
            responseObserver.onCompleted();

        } catch (VehicleNotFoundException ex) {
            responseObserver.onError(
                    Status.NOT_FOUND
                            .withDescription(ex.getMessage())
                            .asRuntimeException()
            );
        }
    }

    // Update vehicle status
    @Override
    public void updateVehicleStatus(
            UpdateVehicleRequest request,
            StreamObserver<VehicleResponse> responseObserver) {

        try {
            VehicleStatus status = VehicleStatus.valueOf(
                    request.getStatus().toUpperCase()
            );

            Vehicle vehicle = vehicleService.updateVehicleStatus(
                    request.getVehicleId(),
                    status
            );

            VehicleResponse response = VehicleResponse.newBuilder()
                    .setVehicleId(vehicle.getId())
                    .setStatus(vehicle.getStatus().name())
                    .setMessage("Vehicle status updated successfully")
                    .build();

            responseObserver.onNext(response);
            responseObserver.onCompleted();

        } catch (IllegalArgumentException ex) {
            responseObserver.onError(
                    Status.INVALID_ARGUMENT
                            .withDescription("Invalid vehicle status")
                            .asRuntimeException()
            );

        } catch (VehicleNotFoundException ex) {
            responseObserver.onError(
                    Status.NOT_FOUND
                            .withDescription(ex.getMessage())
                            .asRuntimeException()
            );
        }
    }
}
