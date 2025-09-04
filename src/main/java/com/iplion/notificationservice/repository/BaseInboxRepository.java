package com.iplion.notificationservice.repository;

import com.iplion.notificationservice.model.entity.BaseInbox;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import java.util.List;
import java.util.UUID;

@NoRepositoryBean
public interface BaseInboxRepository<T extends BaseInbox> extends JpaRepository<T, UUID> {
    boolean existsByKeyAndValue(String key, String value);

    List<T> findAllByProcessedFalse(org.springframework.data.domain.Pageable pageable);
}
