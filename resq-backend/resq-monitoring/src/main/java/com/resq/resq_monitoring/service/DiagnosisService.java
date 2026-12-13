
package com.resq.resq_monitoring.service;

import com.resq.resq_monitoring.model.Diagnosis;
import com.resq.resq_monitoring.model.ServiceHealth;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DiagnosisService {

    public List<Diagnosis> diagnoseServices(
            List<ServiceHealth> services) {

        List<Diagnosis> diagnoses = new ArrayList<>();

        for (ServiceHealth service : services) {

            if (service.getStatus().equals("DOWN")) {

                String name = service.getServiceName();

                String problem =
                        name + " is unreachable";

                String action =
                        "Check whether the service is running";

                if (name.equals("user-service")) {
                    action = "Check User Service and its database connection";
                }
                else if (name.equals("order-service")) {
                    action = "Check Order Service and its database connection";
                }
                else if (name.equals("payment-service")) {
                    action = "Check Payment Service and its database connection";
                }

                Diagnosis diagnosis = new Diagnosis(
                        name,
                        problem,
                        action
                );

                diagnoses.add(diagnosis);
            }
        }

        return diagnoses;
    }
}
