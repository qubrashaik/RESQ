
package com.resq.ai_diagnosis_service.model;

public class DiagnosisResponse {

    private String serviceName;
    private String rootCause;
    private String explanation;
    private String recommendation;

    public DiagnosisResponse() {
    }

    public DiagnosisResponse(String serviceName, String rootCause,
                             String explanation, String recommendation) {
        this.serviceName = serviceName;
        this.rootCause = rootCause;
        this.explanation = explanation;
        this.recommendation = recommendation;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getRootCause() {
        return rootCause;
    }

    public void setRootCause(String rootCause) {
        this.rootCause = rootCause;
    }

    public String getExplanation() {
        return explanation;
    }

    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }

    public String getRecommendation() {
        return recommendation;
    }

    public void setRecommendation(String recommendation) {
        this.recommendation = recommendation;
    }
}
