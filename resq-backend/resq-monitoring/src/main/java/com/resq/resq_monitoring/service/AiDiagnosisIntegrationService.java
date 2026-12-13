
package com.resq.resq_monitoring.service;

import com.resq.resq_monitoring.client.AiDiagnosisClient;
import com.resq.resq_monitoring.model.AiDiagnosisRequest;
import com.resq.resq_monitoring.model.AiDiagnosisResponse;

import org.springframework.stereotype.Service;

@Service
public class AiDiagnosisIntegrationService {

    private final AiDiagnosisClient aiDiagnosisClient;

    public AiDiagnosisIntegrationService(
            AiDiagnosisClient aiDiagnosisClient) {
        this.aiDiagnosisClient = aiDiagnosisClient;
    }

    public AiDiagnosisResponse diagnoseFailure(
            String serviceName, String errorMessage) {

        AiDiagnosisRequest request = new AiDiagnosisRequest(
                serviceName,
                "DOWN",
                errorMessage
        );

        AiDiagnosisResponse response =
                aiDiagnosisClient.diagnose(request);

        // Check whether AI returned a response
        if (response == null) {
            throw new IllegalStateException(
                    "AI Diagnosis Service returned an empty response"
            );
        }

        // Validate the required diagnosis fields
        if (isBlank(response.getRootCause())
                || isBlank(response.getExplanation())
                || isBlank(response.getRecommendation())) {

            throw new IllegalStateException(
                    "AI Diagnosis Service returned an incomplete diagnosis"
            );
        }

        return response;
    }

    private boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
