
package com.resq.resq_monitoring.model;

public class AiDiagnosisRequest {

    private String serviceName;
    private String status;
    private String errorMessage;

    public AiDiagnosisRequest() {
    }

    public AiDiagnosisRequest(String serviceName, String status,
                              String errorMessage) {
        this.serviceName = serviceName;
        this.status = status;
        this.errorMessage = errorMessage;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }
}
