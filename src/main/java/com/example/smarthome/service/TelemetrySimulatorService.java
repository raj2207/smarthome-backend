package com.example.smarthome.service;

import com.example.smarthome.model.Device;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class TelemetrySimulatorService {

    private final TelemetryService telemetryService;
    private final Random random = new Random();

    public TelemetrySimulatorService(TelemetryService telemetryService) {
        this.telemetryService = telemetryService;
    }

    @Scheduled(fixedRate = 30000) // Every 30 seconds
    public void simulateRandomDeviceEvents() {
        // In a real implementation, this would interact with actual devices
        // For simulation, we can log or update dummy statuses
    }
}