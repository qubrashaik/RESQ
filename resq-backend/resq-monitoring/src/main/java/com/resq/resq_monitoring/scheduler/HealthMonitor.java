
package com.resq.resq_monitoring.scheduler;

import com.resq.resq_monitoring.model.Incident;
import com.resq.resq_monitoring.model.ServiceHealth;
import com.resq.resq_monitoring.service.HealthCheckService;
import com.resq.resq_monitoring.service.IncidentService;
import com.resq.resq_monitoring.service.RecoveryService;
import com.resq.resq_monitoring.service.AiDiagnosisIntegrationService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class HealthMonitor {

    private final HealthCheckService healthCheckService;
    private final RecoveryService recoveryService;
    private final IncidentService incidentService;
    private final AiDiagnosisIntegrationService aiDiagnosisIntegrationService;
    private final Map<String, String> previousStatuses =
            new HashMap<>();

    public HealthMonitor(
            HealthCheckService healthCheckService,
            RecoveryService recoveryService,
            IncidentService incidentService, AiDiagnosisIntegrationService aiDiagnosisIntegrationService) {

        this.healthCheckService = healthCheckService;
        this.recoveryService = recoveryService;
        this.incidentService = incidentService;
        this.aiDiagnosisIntegrationService = aiDiagnosisIntegrationService;
    }

    @Scheduled(fixedRate = 10000)
    public void monitorServices() {

        List<ServiceHealth> services =
                healthCheckService.checkAllServices();

        for (ServiceHealth service : services) {

            String name = service.getServiceName();
            String currentStatus = service.getStatus();

            String previousStatus = previousStatuses.get(name);

            if (previousStatus == null) {

                System.out.println(
                        name + " INITIAL STATUS: " + currentStatus
                );

                if (currentStatus.equals("DOWN")) {
                    handleFailure(name, service.getErrorMessage());
                }

            } else if (!previousStatus.equals(currentStatus)) {

                if (currentStatus.equals("DOWN")) {

                    handleFailure(name, service.getErrorMessage());

                } else {

                    System.out.println(
                            "RECOVERY: " + name + " is UP again!"
                    );

                    incidentService.addIncident(
                            new Incident(
                                    name,
                                    "RECOVERY",
                                    name + " is back online"
                            )
                    );
                }
            }

            previousStatuses.put(name, currentStatus);
        }

        System.out.println("-------------------------");
    }


    private void handleFailure(String name, String errorMessage) {

        System.out.println("ALERT: " + name + " is DOWN!");

        safeRecordIncident(
                new Incident(name, "DOWN", name + " is unavailable")
        );

        // STEP 1: AI Diagnosis
        try {

            System.out.println("Requesting AI Diagnosis...");

            var diagnosis = aiDiagnosisIntegrationService.diagnoseFailure(
                    name,
                    errorMessage
            );

            System.out.println("AI ROOT CAUSE: " + diagnosis.getRootCause());
            System.out.println("AI EXPLANATION: " + diagnosis.getExplanation());
            System.out.println("AI RECOMMENDATION: " + diagnosis.getRecommendation());

            safeRecordIncident(
                    new Incident(
                            name,
                            "AI_DIAGNOSIS",
                            "Root Cause: " + diagnosis.getRootCause()
                                    + " | Recommendation: "
                                    + diagnosis.getRecommendation()
                    )
            );

        } catch (Exception e) {

            System.out.println("AI DIAGNOSIS FAILED: " + e.getMessage());

            safeRecordIncident(
                    new Incident(
                            name,
                            "AI_DIAGNOSIS_FAILED",
                            e.getMessage()
                    )
            );
        }

        // STEP 2: Recovery - runs independently of AI
        try {

            String recoveryResult =
                    recoveryService.recoverService(name);

            System.out.println("RECOVERY ACTION: " + recoveryResult);

            safeRecordIncident(
                    new Incident(
                            name,
                            "RECOVERY_ATTEMPT",
                            recoveryResult
                    )
            );

        } catch (Exception e) {

            System.out.println("RECOVERY FAILED: " + e.getMessage());

            safeRecordIncident(
                    new Incident(
                            name,
                            "RECOVERY_FAILED",
                            e.getMessage()
                    )
            );
        }
    }

    // Safely save incidents without interrupting recovery
    private void safeRecordIncident(Incident incident) {

        try {
            incidentService.addIncident(incident);

        } catch (Exception e) {

            System.out.println(
                    "INCIDENT LOGGING FAILED: " + e.getMessage()
            );
        }
    }

}

