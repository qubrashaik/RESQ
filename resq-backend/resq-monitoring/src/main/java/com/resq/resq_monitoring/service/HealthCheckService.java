package com.resq.resq_monitoring.service;

import com.resq.resq_monitoring.model.ServiceHealth;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.List;

@Service
public class HealthCheckService {

    private final RestClient restClient;

    public HealthCheckService(RestClient.Builder builder) {
        this.restClient = builder.build();
    }

    public List<ServiceHealth> checkAllServices() {

        List<ServiceHealth> services = new ArrayList<>();

        services.add(checkService(
                "user-service",
                "http://localhost:8081/actuator/health"
        ));

        services.add(checkService(
                "order-service",
                "http://localhost:8082/actuator/health"
        ));

        services.add(checkService(
                "payment-service",
                "http://localhost:8083/actuator/health"
        ));

        return services;
    }

    private ServiceHealth checkService(String name, String url) {

        try {
            String response = restClient.get()
                    .uri(url)
                    .retrieve()
                    .body(String.class);

            return new ServiceHealth(name, "UP", url);

        } catch (Exception e) {

            ServiceHealth health =
                    new ServiceHealth(name, "DOWN", url);

            health.setErrorMessage(e.getMessage());

            return health;
        }
    }
}