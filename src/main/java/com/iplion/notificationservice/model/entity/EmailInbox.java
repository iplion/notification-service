package com.iplion.notificationservice.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "email_inbox", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"key", "value"})})
@NoArgsConstructor
@SuperBuilder
public class EmailInbox extends BaseInbox {
}
