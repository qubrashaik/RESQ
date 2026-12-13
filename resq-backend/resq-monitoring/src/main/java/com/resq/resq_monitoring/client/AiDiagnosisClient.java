
package com.resq.resq_monitoring.client;

import com.resq.resq_monitoring.model.AiDiagnosisRequest;
import com.resq.resq_monitoring.model.AiDiagnosisResponse;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(
        name = "ai-diagnosis-service",
        url = "http://localhost:8085"
)
public interface AiDiagnosisClient {

    @PostMapping("/api/ai/diagnose")
    AiDiagnosisResponse diagnose(
            @RequestBody AiDiagnosisRequest request
    );
}
