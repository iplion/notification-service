package com.iplion.notificationservice.repository;

import com.iplion.notificationservice.model.entity.TelegramInbox;
import org.springframework.stereotype.Repository;

@Repository
public interface TelegramInboxRepository extends BaseInboxRepository<TelegramInbox> {
}