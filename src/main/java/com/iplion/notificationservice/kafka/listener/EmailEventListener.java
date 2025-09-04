package com.iplion.notificationservice.kafka.listener;

import com.iplion.notificationservice.model.entity.EmailInbox;
import com.iplion.notificationservice.repository.EmailInboxRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmailEventListener {

    private final EmailInboxRepository repository;

    @KafkaListener(topics = "email-events", groupId = "notification-service")
    public void consume(ConsumerRecord<String, String> event) {
        String key = event.key();
        String value = event.value();
        String topic = event.topic();

        if (repository.existsByKeyAndValue(key, value)) {
            log.warn("Сообщение из {}, key {}, value {} было получен ранее", topic, key, value);

            return;
        }

        EmailInbox inbox = EmailInbox.builder()
            .key(key)
            .value(value)
            .topic(topic)
            .build();

        repository.save(inbox);
    }
}
