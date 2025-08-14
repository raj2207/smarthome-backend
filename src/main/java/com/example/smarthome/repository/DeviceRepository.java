package com.example.smarthome.repository;

import com.example.smarthome.model.Device;
import com.example.smarthome.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DeviceRepository extends JpaRepository<Device, Long> {
    List<Device> findByOwner(User user);
    boolean existsByIdAndOwner(Long deviceId, User owner);
}