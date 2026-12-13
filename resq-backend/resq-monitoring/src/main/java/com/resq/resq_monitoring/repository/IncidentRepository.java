
package com.resq.resq_monitoring.repository;

import com.resq.resq_monitoring.model.Incident;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IncidentRepository extends JpaRepository<Incident, Long> {
}
