package com.example.smarthome.controller;

import com.example.smarthome.exception.ResourceNotFoundException;
import com.example.smarthome.exception.UnauthorizedException;
import com.example.smarthome.model.DeviceCommand;
import com.example.smarthome.service.DeviceCommandService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/devices/{deviceId}/commands")
@SecurityRequirement(name = "bearerAuth")
public class CommandController {

    private final DeviceCommandService commandService;

    public CommandController(DeviceCommandService commandService) {
        this.commandService = commandService;
    }

    @PostMapping
    public ResponseEntity<DeviceCommand> sendCommand(
            @PathVariable Long deviceId,
            @RequestBody String command,
            Authentication authentication) {

        String username = authentication.getName();
        DeviceCommand deviceCommand = commandService.sendCommand(deviceId, command, username);
        return ResponseEntity.ok(deviceCommand);
    }

    @GetMapping
    public ResponseEntity<List<String>> getSupportedCommands(
            @PathVariable Long deviceId,
            Authentication authentication) {

        String username = authentication.getName();
        List<String> commands = commandService.getDeviceCommands(deviceId, username);
        return ResponseEntity.ok(commands);
    }
}