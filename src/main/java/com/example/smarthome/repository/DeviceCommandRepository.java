package com.example.smarthome.repository;

import com.example.smarthome.model.Device;
import com.example.smarthome.model.DeviceCommand;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DeviceCommandRepository extends JpaRepository<DeviceCommand, Long> {
    List<DeviceCommand> findByDevice(Device device);
}