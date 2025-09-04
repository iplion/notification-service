package com.iplion.notificationservice.repository;

import com.iplion.notificationservice.model.entity.EmailInbox;
import org.springframework.stereotype.Repository;

@Repository
public interface EmailInboxRepository extends BaseInboxRepository<EmailInbox> {
}