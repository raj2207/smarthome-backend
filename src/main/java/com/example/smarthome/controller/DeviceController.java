package com.example.smarthome.controller;

import com.example.smarthome.model.Device;
import com.example.smarthome.service.DeviceService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

import java.util.List;

@RestController
@RequestMapping("/api/devices")
@SecurityRequirement(name = "bearerAuth")
public class DeviceController {

    private final DeviceService deviceService;

    public DeviceController(DeviceService deviceService) {
        this.deviceService = deviceService;
    }

    @GetMapping
    public ResponseEntity<List<Device>> getUserDevices(Authentication authentication) {
        String username = authentication.getName();
        List<Device> devices = deviceService.getDevicesForUser(username);
        return ResponseEntity.ok(devices);
    }

    @PostMapping
    public ResponseEntity<Device> createDevice(
            @RequestBody Device device,
            Authentication authentication) {
        String username = authentication.getName();
        Device createdDevice = deviceService.createDevice(device, username);
        return ResponseEntity.ok(createdDevice);
    }

    @DeleteMapping("/{deviceId}")
    public ResponseEntity<Void> deleteDevice(
            @PathVariable Long deviceId,
            Authentication authentication) {
        String username = authentication.getName();
        deviceService.deleteDevice(deviceId, username);
        return ResponseEntity.noContent().build();
    }
}