
package com.resq.ai_diagnosis_service.controller;

import com.resq.ai_diagnosis_service.model.DiagnosisRequest;
import com.resq.ai_diagnosis_service.model.DiagnosisResponse;
import com.resq.ai_diagnosis_service.service.AiDiagnosisService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
public class AiDiagnosisController {

    private final AiDiagnosisService aiDiagnosisService;

    public AiDiagnosisController(AiDiagnosisService aiDiagnosisService) {
        this.aiDiagnosisService = aiDiagnosisService;
    }

    @PostMapping("/diagnose")
    public DiagnosisResponse diagnose(
            @RequestBody DiagnosisRequest request) {

        return aiDiagnosisService.diagnose(request);
    }
}
