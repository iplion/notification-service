package com.iplion.notificationservice.repository;

import com.iplion.notificationservice.model.entity.SmsInbox;
import org.springframework.stereotype.Repository;

@Repository
public interface SmsInboxRepository extends BaseInboxRepository<SmsInbox> {
}