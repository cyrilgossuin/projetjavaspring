package com.example.projetjava.repository;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.projetjava.domain.DeviceEvent;
import com.example.projetjava.domain.EventTypeCamera;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;



@RepositoryRestResource
public interface DeviceEventRepository extends JpaRepository<DeviceEvent, Long> {
    List<DeviceEvent> findByDeviceIdAndTimestampBetween(Long deviceId, LocalDateTime from, LocalDateTime to);
    List<DeviceEvent> findByCameraEventType(EventTypeCamera eventType);
    
}