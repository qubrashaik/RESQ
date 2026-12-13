
package com.resq.ai_diagnosis_service.service;

import com.resq.ai_diagnosis_service.model.DiagnosisRequest;
import com.resq.ai_diagnosis_service.model.DiagnosisResponse;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;
@Service
public class AiDiagnosisService {

    private final ChatClient chatClient;

    public AiDiagnosisService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public DiagnosisResponse diagnose(DiagnosisRequest request) {

        String prompt = """
                You are RESQ, a microservice failure diagnosis assistant.

                Analyze this failure:

                Service: %s
                Status: %s
                Error: %s

                Return ONLY a valid JSON object.
                Do not use Markdown or code fences.

                Use exactly these three fields:
                {
                  "rootCause": "Short likely cause",
                  "explanation": "Brief explanation",
                  "recommendation": "Practical troubleshooting steps"
                }

                All three values must be strings.
                Keep each value concise, preferably under 40 words.
                Do not invent facts.
                If evidence is insufficient, say so.
                Never claim that recovery has already happened.
                """.formatted(
                request.getServiceName(),
                request.getStatus(),
                request.getErrorMessage()
        );

        String response = chatClient.prompt()
                .user(prompt)
                .call()
                .content();
        System.out.println("========== RAW AI RESPONSE ==========");
        System.out.println("Response length: " +
                (response == null ? 0 : response.length()));
        System.out.println("Response content: " + response);
        System.out.println("========== END AI RESPONSE ==========");

        try {
            String json = response
                    .replace("```json", "")
                    .replace("```", "")
                    .trim();

            if (!json.endsWith("}")) {
                json = json + "}";
            }

            DiagnosisResponse diagnosis =
                    new ObjectMapper().readValue(json, DiagnosisResponse.class);

            diagnosis.setServiceName(request.getServiceName());

            return diagnosis;
        } catch (Exception e) {
            throw new RuntimeException(
                    "AI returned an invalid diagnosis response: "
                            + e.getMessage()
            );
        }
    }
}
