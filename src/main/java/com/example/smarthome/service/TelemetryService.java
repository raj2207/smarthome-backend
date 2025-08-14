package com.example.smarthome.service;

import com.example.smarthome.model.Device;
import com.example.smarthome.repository.DeviceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TelemetryService {
    private final DeviceRepository deviceRepository;

    public TelemetryService(DeviceRepository deviceRepository) {
        this.deviceRepository = deviceRepository;
    }

    @Transactional
    public void processCommand(Device device, String command) {
        String newStatus = switch (command) {
            case "TURN_ON" -> "ON";
            case "TURN_OFF" -> "OFF";
            case "DIM" -> "DIMMED";
            case "BRIGHTEN" -> "BRIGHT";
            case "SET_SPEED" -> "SPEED_SET";
            case "SET_TEMPERATURE" -> "TEMP_SET";
            default -> "UNKNOWN_COMMAND";
        };

        device.setStatus(newStatus);
        deviceRepository.save(device);
    }
}