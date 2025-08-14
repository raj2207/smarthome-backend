package com.example.smarthome.service;

import com.example.smarthome.exception.ResourceNotFoundException;
import com.example.smarthome.exception.UnauthorizedException;
import com.example.smarthome.model.Device;
import com.example.smarthome.model.User;
import com.example.smarthome.repository.DeviceRepository;
import com.example.smarthome.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DeviceService {

    private final DeviceRepository deviceRepository;
    private final UserRepository userRepository;

    public DeviceService(DeviceRepository deviceRepository, UserRepository userRepository) {
        this.deviceRepository = deviceRepository;
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public List<Device> getDevicesForUser(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return deviceRepository.findByOwner(user);
    }

    @Transactional
    public Device createDevice(Device device, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        device.setOwner(user);
        return deviceRepository.save(device);
    }

    @Transactional
    public void deleteDevice(Long deviceId, String username) {
        Device device = deviceRepository.findById(deviceId)
                .orElseThrow(() -> new ResourceNotFoundException("Device not found with id: " + deviceId));

        if (!device.getOwner().getUsername().equals(username)) {
            throw new UnauthorizedException("You are not authorized to delete this device");
        }

        deviceRepository.delete(device);
    }
}