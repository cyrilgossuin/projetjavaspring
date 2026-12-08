package com.example.projetjava.repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.projetjava.domain.Device;
import com.example.projetjava.domain.DeviceType;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource
public interface DeviceRepository extends JpaRepository<Device, Long> {
    List<Device> findByDeviceType(DeviceType deviceType);
}

// repository = liste des appareils.