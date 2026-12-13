package com.resq.resq_monitoring.model;

public class ServiceHealth {

    private String serviceName;
    private String status;
    private String url;
    private String errorMessage;

    public ServiceHealth() {
    }

    public ServiceHealth(String serviceName, String status, String url) {
        this.serviceName = serviceName;
        this.status = status;
        this.url = url;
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

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }
}