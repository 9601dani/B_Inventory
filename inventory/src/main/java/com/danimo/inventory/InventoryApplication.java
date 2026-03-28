package com.danimo.inventory;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestClient;

@SpringBootApplication
public class InventoryApplication {
	@Value("${LOCATION_ROUTE_URI:http://localhost:8004}")
	private String locationRouteUri;

	public static void main(String[] args) {
		SpringApplication.run(InventoryApplication.class, args);
	}
	@Bean("LocationRestApi")
	public RestClient restLocationClient() {
		return RestClient.builder()
				.baseUrl(locationRouteUri + "/v1/locations/check/")
				.build();
	}

}
