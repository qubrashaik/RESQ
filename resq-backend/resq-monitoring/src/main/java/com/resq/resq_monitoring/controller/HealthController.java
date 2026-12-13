package com.resq.resq_monitoring.controller;

import com.resq.resq_monitoring.model.ServiceHealth;
import com.resq.resq_monitoring.service.HealthCheckService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class HealthController {

    private final HealthCheckService healthCheckService;

    public HealthController(HealthCheckService healthCheckService) {
        this.healthCheckService = healthCheckService;
    }

    @GetMapping("/api/health")
    public List<ServiceHealth> checkHealth() {
        return healthCheckService.checkAllServices();
    }
}