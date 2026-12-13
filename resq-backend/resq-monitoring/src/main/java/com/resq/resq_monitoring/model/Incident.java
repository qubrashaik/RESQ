
package com.resq.resq_monitoring.model;

import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Entity
@Table(name = "incidents")
public class Incident {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String serviceName;

    @Column(name = "event_type")
    private String event;

    @Column(length = 2000)
    private String message;

    private LocalDateTime timestamp;

    public Incident() {
    }

    public Incident(String serviceName, String event, String message) {
        this.serviceName = serviceName;
        this.event = event;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public void setEvent(String event) {
        this.event = event;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
