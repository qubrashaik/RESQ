
package com.resq.resq_monitoring.model;

import java.time.LocalDateTime;

public class Diagnosis {

    private String serviceName;
    private String problem;
    private String suggestedAction;
    private LocalDateTime timestamp;

    public Diagnosis() {
    }

    public Diagnosis(String serviceName, String problem,
                     String suggestedAction) {

        this.serviceName = serviceName;
        this.problem = problem;
        this.suggestedAction = suggestedAction;
        this.timestamp = LocalDateTime.now();
    }

    public String getServiceName() {
        return serviceName;
    }

    public String getProblem() {
        return problem;
    }

    public String getSuggestedAction() {
        return suggestedAction;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
