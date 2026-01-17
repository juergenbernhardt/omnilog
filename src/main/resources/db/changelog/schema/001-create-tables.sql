--liquibase formatted sql
--changeset jbernhardt:001-create-tables
CREATE TABLE widget (
    id BIGINT NOT NULL,
    name VARCHAR(255) NOT NULL,
    payload CLOB,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    CONSTRAINT pk_widget PRIMARY KEY (id)
);

CREATE TABLE log_entry (
    id BIGINT NOT NULL,
    payload CLOB,
    widget_id BIGINT,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    CONSTRAINT pk_log_entry PRIMARY KEY (id),
    CONSTRAINT fk_widget_entry FOREIGN KEY (widget_id) REFERENCES widget (id)
);

CREATE TABLE topic (
    id BIGINT NOT NULL,
    name VARCHAR(255) NOT NULL,
    widget_id BIGINT,
    log_entry BIGINT,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    CONSTRAINT pk_log_entry PRIMARY KEY (id),
    CONSTRAINT fk_widget FOREIGN KEY (widget_id) REFERENCES widget (id),
    CONSTRAINT fk_log_entry FOREIGN KEY (log_entry) REFERENCES log_entry (id)
);

CREATE TABLE tag (
    id BIGINT NOT NULL,
    search_value VARCHAR(255) NOT NULL,
    topic_id BIGINT,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    CONSTRAINT pk_tag PRIMARY KEY (id),
    CONSTRAINT fk_topic FOREIGN KEY (topic_id) REFERENCES topic (id)
);