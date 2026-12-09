package com.vehicle.vehicle.grpc;

import io.grpc.*;

import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.stereotype.Component;

@Component
public class JwtServerInterceptor implements ServerInterceptor {

    private final JwtDecoder jwtDecoder;

    public JwtServerInterceptor(JwtDecoder jwtDecoder) {
        this.jwtDecoder = jwtDecoder;
    }

    private static final Metadata.Key<String> AUTHORIZATION =
            Metadata.Key.of(
                    "Authorization",
                    Metadata.ASCII_STRING_MARSHALLER
            );

    @Override
    public <ReqT, RespT> ServerCall.Listener<ReqT> interceptCall(
            ServerCall<ReqT, RespT> call,
            Metadata headers,
            ServerCallHandler<ReqT, RespT> next) {

        String authHeader = headers.get(AUTHORIZATION);

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            call.close(
                    Status.UNAUTHENTICATED.withDescription("Missing JWT token"),
                    new Metadata()
            );
            return new ServerCall.Listener<>() {};
        }

        try {
            String token = authHeader.substring(7);

            Jwt jwt = jwtDecoder.decode(token);

            return next.startCall(call, headers);

        } catch (Exception e) {

            call.close(
                    Status.UNAUTHENTICATED.withDescription("Invalid JWT token"),
                    new Metadata()
            );

            return new ServerCall.Listener<>() {};
        }
    }
}