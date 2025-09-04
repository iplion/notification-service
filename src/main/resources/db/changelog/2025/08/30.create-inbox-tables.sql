CREATE TABLE IF NOT EXISTS notification_service.email_inbox
(
    id UUID PRIMARY KEY,
    created_at TIMESTAMP NOT NULL DEFAULT now(),
    topic VARCHAR NOT NULL,
    key VARCHAR NOT NULL,
    value TEXT NOT NULL,
    processed BOOLEAN NOT NULL DEFAULT false,
    attempt INTEGER NOT NULL DEFAULT 1,
    CONSTRAINT email_inbox_key_value_unique UNIQUE (key, value)
);

CREATE TABLE IF NOT EXISTS notification_service.push_inbox
(
    id UUID PRIMARY KEY,
    created_at TIMESTAMP NOT NULL DEFAULT now(),
    topic VARCHAR NOT NULL,
    key VARCHAR NOT NULL,
    value TEXT NOT NULL,
    processed BOOLEAN NOT NULL DEFAULT false,
    attempt INTEGER NOT NULL DEFAULT 1,
    CONSTRAINT push_inbox_key_value_unique UNIQUE (key, value)
);

CREATE TABLE IF NOT EXISTS notification_service.sms_inbox
(
    id UUID PRIMARY KEY,
    created_at TIMESTAMP NOT NULL DEFAULT now(),
    topic VARCHAR NOT NULL,
    key VARCHAR NOT NULL,
    value TEXT NOT NULL,
    processed BOOLEAN NOT NULL DEFAULT false,
    attempt INTEGER NOT NULL DEFAULT 1,
    CONSTRAINT sms_inbox_key_value_unique UNIQUE (key, value)
);

CREATE TABLE IF NOT EXISTS notification_service.telegram_inbox
(
    id UUID PRIMARY KEY,
    created_at TIMESTAMP NOT NULL DEFAULT now(),
    topic VARCHAR NOT NULL,
    key VARCHAR NOT NULL,
    value TEXT NOT NULL,
    processed BOOLEAN NOT NULL DEFAULT false,
    attempt INTEGER NOT NULL DEFAULT 1,
    CONSTRAINT telegram_inbox_key_value_unique UNIQUE (key, value)
)