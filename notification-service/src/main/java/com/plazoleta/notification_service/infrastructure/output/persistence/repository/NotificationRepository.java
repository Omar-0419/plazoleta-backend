
package com.plazoleta.notification_service.infrastructure.output.persistence.repository;

import com.plazoleta.notification_service.infrastructure.output.persistence.entity.NotificationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface NotificationRepository
        extends JpaRepository<NotificationEntity, Long> {

    List<NotificationEntity> findByUserIdOrderByCreatedAtDesc(Long userId);
}
