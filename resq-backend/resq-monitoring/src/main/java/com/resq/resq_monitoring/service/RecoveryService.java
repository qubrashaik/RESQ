
package com.resq.resq_monitoring.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
@Service
public class RecoveryService {

    @Value("${resq.services.user-service}")
    private String userServiceJar;

    @Value("${resq.services.order-service}")
    private String orderServiceJar;

    @Value("${resq.services.payment-service}")
    private String paymentServiceJar;

    private final Map<String, Process> runningProcesses = new HashMap<>();

    public synchronized String recoverService(String serviceName) {

        String jarPath;

        switch (serviceName) {
            case "user-service":
                jarPath = userServiceJar;
                break;

            case "order-service":
                jarPath = orderServiceJar;
                break;

            case "payment-service":
                jarPath = paymentServiceJar;
                break;

            default:
                return "Unknown service. Recovery not possible";
        }

        try {
            Process oldProcess = runningProcesses.get(serviceName);

            // Stop an earlier process launched by RESQ, if still alive.
            if (oldProcess != null && oldProcess.isAlive()) {
                oldProcess.destroy();

                if (!oldProcess.waitFor(5, TimeUnit.SECONDS)) {
                    oldProcess.destroyForcibly();
                    oldProcess.waitFor();
                }
            }

            // Start the service again.
            ProcessBuilder builder = new ProcessBuilder(
                    "C:\\Program Files\\Java\\jdk-23\\bin\\java.exe",
                    "-jar",
                    jarPath
            );

            builder.inheritIO();

            Process newProcess = builder.start();

            runningProcesses.put(serviceName, newProcess);

            boolean recovered = waitForService(serviceName);

            if (recovered) {
                return serviceName + " restarted successfully and is UP";
            }

            return serviceName + " restart failed: service did not become healthy within 30 seconds";

        } catch (IOException e) {
            return "Recovery failed for " + serviceName
                    + ": " + e.getMessage();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return "Recovery interrupted for " + serviceName;
        }
    }
    private boolean waitForService(String serviceName) {

        int port;

        switch (serviceName) {
            case "user-service":
                port = 8081;
                break;
            case "order-service":
                port = 8082;
                break;
            case "payment-service":
                port = 8083;
                break;
            default:
                return false;
        }

        for (int i = 0; i < 30; i++) {

            try {
                URL url = new URL(
                        "http://localhost:" + port + "/actuator/health"
                );

                HttpURLConnection connection =
                        (HttpURLConnection) url.openConnection();

                connection.setConnectTimeout(1000);
                connection.setReadTimeout(1000);

                try {
                    String response = new String(
                            connection.getInputStream().readAllBytes(),
                            StandardCharsets.UTF_8
                    );

                    if (connection.getResponseCode() == 200
                            && response.contains("\"status\":\"UP\"")) {
                        return true;
                    }
                } finally {
                    connection.disconnect();
                }

            } catch (Exception e) {
                // Service may still be starting.
            }

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return false;
            }
        }

        return false;
    }
}
