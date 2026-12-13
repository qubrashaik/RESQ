package com.resq.resq_monitoring.controller;

import com.resq.resq_monitoring.model.Diagnosis;
import com.resq.resq_monitoring.model.ServiceHealth;
import com.resq.resq_monitoring.service.DiagnosisService;
import com.resq.resq_monitoring.service.HealthCheckService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class DiagnosisController {

    private final HealthCheckService healthCheckService;
    private final DiagnosisService diagnosisService;

    public DiagnosisController(
            HealthCheckService healthCheckService,
            DiagnosisService diagnosisService) {
        this.healthCheckService = healthCheckService;
        this.diagnosisService = diagnosisService;
    }

    @GetMapping("/api/diagnosis")
    public List<Diagnosis> getDiagnoses() {

        List<ServiceHealth> services =
                healthCheckService.checkAllServices();

        return diagnosisService.diagnoseServices(services);
    }
}