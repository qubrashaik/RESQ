package com.resq.resq_monitoring.controller;

import com.resq.resq_monitoring.service.RecoveryService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/recovery")
public class RecoveryController {

    private final RecoveryService recoveryService;

    public RecoveryController(RecoveryService recoveryService) {
        this.recoveryService = recoveryService;
    }

    @PostMapping("/{serviceName}")
    public String recoverService(@PathVariable String serviceName) {
        return recoveryService.recoverService(serviceName);
    }
}