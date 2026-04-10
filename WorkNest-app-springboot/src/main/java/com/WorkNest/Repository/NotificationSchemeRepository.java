package com.WorkNest.Repository;


import com.WorkNest.Entity.NotificationScheme;
import com.WorkNest.Enum.NotificationEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface NotificationSchemeRepository extends JpaRepository<NotificationScheme, Long> {
    Optional<NotificationScheme> findByProjectIdAndEventType(Long projectId, NotificationEvent eventType);
}