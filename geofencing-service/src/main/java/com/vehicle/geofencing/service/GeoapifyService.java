
package com.vehicle.geofencing.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.vehicle.geofencing.dto.GeoapifyLocation;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class GeoapifyService {

    private final RestClient restClient;
    private final String apiKey;

    public GeoapifyService(
            RestClient.Builder restClientBuilder,
            @Value("${geoapify.api.key}") String apiKey) {

        this.restClient = restClientBuilder
                .baseUrl("https://api.geoapify.com")
                .build();

        this.apiKey = apiKey;
    }

    public GeoapifyLocation searchAddress(String address) {

        JsonNode response = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/v1/geocode/search")
                        .queryParam("text", address)
                        .queryParam("format", "json")
                        .queryParam("limit", 1)
                        .queryParam("filter", "countrycode:in")
                        .queryParam("apiKey", apiKey)
                        .build())
                .retrieve()
                .body(JsonNode.class);

        if (response == null
                || !response.has("results")
                || response.get("results").isEmpty()) {

            throw new RuntimeException(
                    "Address not found: " + address);
        }

        JsonNode result = response.get("results").get(0);

        GeoapifyLocation location = new GeoapifyLocation();

        location.setLat(result.get("lat").asDouble());
        location.setLon(result.get("lon").asDouble());
        location.setFormatted(result.get("formatted").asText());

        return location;
    }
}
