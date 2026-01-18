--liquibase formatted sql
--changeset jbernhardt:001-create-tables
CREATE TABLE topic (
    id BIGINT NOT NULL,
    name VARCHAR(255) NOT NULL,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    CONSTRAINT pk_topic_id PRIMARY KEY (id)
);

CREATE TABLE widget (
    id BIGINT NOT NULL,
    name VARCHAR(255) NOT NULL,
    payload CLOB,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    CONSTRAINT pk_widget_id PRIMARY KEY (id)
);

CREATE TABLE body (
    id BIGINT NOT NULL,
    name VARCHAR(255) NOT NULL,
    topic_id BIGINT,
    CONSTRAINT pk_body_id PRIMARY KEY (id),
    CONSTRAINT fk_body_topic_id FOREIGN KEY (topic_id) REFERENCES body (id)
);

CREATE TABLE part (
    id BIGINT NOT NULL,
    widget_id BIGINT,
    body_id BIGINT,
    sort_order int,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    CONSTRAINT pk_part_id PRIMARY KEY (id),
    CONSTRAINT fk_part_widget_id FOREIGN KEY (widget_id) REFERENCES widget (id),
    CONSTRAINT fk_part_body_id FOREIGN KEY (body_id) REFERENCES body (id)
);

CREATE TABLE log_entry (
    id BIGINT NOT NULL,
    part_id BIGINT,
    payload CLOB,
    sort_order int,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    CONSTRAINT pk_log_entry_id PRIMARY KEY (id),
    CONSTRAINT fl_log_entry_part_id FOREIGN KEY (part_id) REFERENCES part (id)
);

CREATE INDEX idx_log_entry_part_order
ON log_entry (part_id, sort_order);