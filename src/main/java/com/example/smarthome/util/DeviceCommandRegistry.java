package com.example.smarthome.util;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

@Service
public class DeviceCommandRegistry {

    // Registry for device types and their commands
    private final Map<String, Set<String>> supportedCommands = new HashMap<>();

    @PostConstruct
    public void init() {
        // Initialize with supported device types and their commands
        supportedCommands.put("light", Set.of("TURN_ON", "TURN_OFF", "DIM", "BRIGHTEN", "SET_BRIGHTNESS"));
        supportedCommands.put("thermostat", Set.of("TURN_ON", "TURN_OFF", "SET_TEMPERATURE", "INCREASE_TEMP", "DECREASE_TEMP"));
        supportedCommands.put("fan", Set.of("TURN_ON", "TURN_OFF", "SET_SPEED", "OSCILLATE"));
        supportedCommands.put("lock", Set.of("LOCK", "UNLOCK", "TOGGLE"));
        supportedCommands.put("outlet", Set.of("TURN_ON", "TURN_OFF", "TOGGLE"));
    }

    /**
     * Checks if a command is supported for a given device type
     * @param deviceType The type of device (e.g., "light", "thermostat")
     * @param command The command to check (e.g., "TURN_ON")
     * @return true if the command is supported, false otherwise
     */
    public boolean isCommandSupported(String deviceType, String command) {
        if (deviceType == null || command == null) {
            return false;
        }
        return supportedCommands.getOrDefault(deviceType.toLowerCase(), Collections.emptySet())
                .contains(command.toUpperCase());
    }

    /**
     * Gets all supported commands for a device type
     * @param deviceType The type of device
     * @return Set of supported commands (empty set if device type not found)
     */
    public Set<String> getSupportedCommands(String deviceType) {
        if (deviceType == null) {
            return Collections.emptySet();
        }
        return Collections.unmodifiableSet(
                supportedCommands.getOrDefault(deviceType.toLowerCase(), Collections.emptySet())
        );
    }

    /**
     * Adds new command support for a device type
     * @param deviceType The device type to extend
     * @param newCommand The new command to support
     */
    public void addCommandSupport(String deviceType, String newCommand) {
        if (deviceType != null && newCommand != null) {
            supportedCommands.computeIfAbsent(deviceType.toLowerCase(), k -> Collections.emptySet())
                    .add(newCommand.toUpperCase());
        }
    }
}