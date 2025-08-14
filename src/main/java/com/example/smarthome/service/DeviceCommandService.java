package com.example.smarthome.service;

import com.example.smarthome.exception.ResourceNotFoundException;
import com.example.smarthome.exception.UnauthorizedException;
import com.example.smarthome.model.Device;
import com.example.smarthome.model.DeviceCommand;
import com.example.smarthome.repository.DeviceCommandRepository;
import com.example.smarthome.repository.DeviceRepository;
import com.example.smarthome.util.DeviceCommandRegistry;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class DeviceCommandService {

    private final DeviceRepository deviceRepository;
    private final DeviceCommandRepository commandRepository;
    private final DeviceCommandRegistry commandRegistry;
    private final TelemetryService telemetryService;

    public DeviceCommandService(DeviceRepository deviceRepository,
                                DeviceCommandRepository commandRepository,
                                DeviceCommandRegistry commandRegistry,
                                TelemetryService telemetryService) {
        this.deviceRepository = deviceRepository;
        this.commandRepository = commandRepository;
        this.commandRegistry = commandRegistry;
        this.telemetryService = telemetryService;
    }

    @Transactional
    public DeviceCommand sendCommand(Long deviceId, String command, String username) {
        Device device = deviceRepository.findById(deviceId)
                .orElseThrow(() -> new ResourceNotFoundException("Device not found"));

        if (!device.getOwner().getUsername().equals(username)) {
            throw new UnauthorizedException("Not authorized to control this device");
        }

        if (!commandRegistry.isCommandSupported(device.getType(), command)) {
            throw new IllegalArgumentException("Unsupported command for this device type");
        }

        DeviceCommand deviceCommand = new DeviceCommand();
        deviceCommand.setDevice(device);
        deviceCommand.setCommand(command);
        deviceCommand.setExecutedAt(LocalDateTime.now());

        telemetryService.processCommand(device, command);

        return commandRepository.save(deviceCommand);
    }

    public List<String> getDeviceCommands(Long deviceId, String username) {
        Device device = deviceRepository.findById(deviceId)
                .orElseThrow(() -> new ResourceNotFoundException("Device not found"));

        if (!device.getOwner().getUsername().equals(username)) {
            throw new UnauthorizedException("Not authorized to view this device's commands");
        }

        return new ArrayList<>(commandRegistry.getSupportedCommands(device.getType()));
    }
}