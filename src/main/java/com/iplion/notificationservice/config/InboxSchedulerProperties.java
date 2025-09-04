package com.iplion.notificationservice.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "inbox")
@Data
public class InboxSchedulerProperties {
    private int batchSize;
    private long delayMs;
}
