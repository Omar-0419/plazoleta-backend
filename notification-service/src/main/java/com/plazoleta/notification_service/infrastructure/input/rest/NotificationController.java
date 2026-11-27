
package com.plazoleta.notification_service.infrastructure.input.rest;

import com.plazoleta.notification_service.infrastructure.output.persistence.entity.NotificationEntity;
import com.plazoleta.notification_service.infrastructure.output.persistence.repository.NotificationRepository;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/notifications")
public class NotificationController {

    private final NotificationRepository repository;

    public NotificationController(NotificationRepository repository) {
        this.repository = repository;
    }

    public record CreateNotificationRequest(
            @NotNull Long userId,
            @NotBlank String message,
            @NotBlank String type
    ) {}

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public NotificationEntity create(
            @Valid @RequestBody CreateNotificationRequest request) {

        NotificationEntity notification = new NotificationEntity();
        notification.setUserId(request.userId());
        notification.setMessage(request.message());
        notification.setType(request.type());

        return repository.save(notification);
    }

    @GetMapping("/user/{userId}")
    public List<NotificationEntity> findByUser(
            @PathVariable Long userId) {

        return repository.findByUserIdOrderByCreatedAtDesc(userId);
    }
}
