package com.iplion.notificationservice.service;

import com.iplion.notificationservice.config.InboxSchedulerProperties;
import com.iplion.notificationservice.model.entity.PushInbox;
import com.iplion.notificationservice.repository.PushInboxRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Log4j2
public class PushInboxSchedulerService {

    private final PushInboxRepository repository;
    private final InboxSchedulerProperties properties;

    @Scheduled(fixedDelayString = "${inbox.delay-ms}")
    public void processEmailInbox() {
        List<PushInbox> messages = repository.findAllByProcessedFalse(PageRequest.of(
            0,
            properties.getBatchSize(),
            Sort.by("createdAt").ascending())
        );

        for (PushInbox msg : messages) {
            try {
                msg.setProcessed(true);
                log.info("Обработано событие: Key: {}, Payload: {}, topic: {}", msg.getKey(), msg.getValue(), msg.getTopic());
            } catch (Exception e) {
                msg.setAttempt(msg.getAttempt() + 1);
                log.error("Ошибка при обработке события: key={}, attempt={}", msg.getKey(), msg.getAttempt(), e);
            }

            repository.save(msg);
        }
    }
}