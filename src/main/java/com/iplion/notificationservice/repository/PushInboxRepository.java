package com.iplion.notificationservice.repository;

import com.iplion.notificationservice.model.entity.PushInbox;
import org.springframework.stereotype.Repository;

@Repository
public interface PushInboxRepository extends BaseInboxRepository<PushInbox> {
}