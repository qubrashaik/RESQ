
package com.resq.resq_monitoring.service;

import com.resq.resq_monitoring.model.Incident;
import com.resq.resq_monitoring.repository.IncidentRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class IncidentService {

    private final IncidentRepository incidentRepository;

    public IncidentService(IncidentRepository incidentRepository) {
        this.incidentRepository = incidentRepository;
    }

    public void addIncident(Incident incident) {
        incidentRepository.save(incident);
    }

    public List<Incident> getAllIncidents() {
        return incidentRepository.findAll();
    }
}
