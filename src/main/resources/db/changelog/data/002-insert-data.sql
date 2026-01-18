--liquibase formatted sql
--changeset jbernhardt:002-insert-data
INSERT INTO topic (id, name, created_at, updated_at) VALUES
(1, 'System', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(2, 'Audit',  CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO widget (id, name, payload, created_at, updated_at) VALUES
(1, 'HeaderWidget', 'Header payload', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(2, 'FooterWidget', 'Footer payload', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO body (id, name, topic_id) VALUES
(1, 'RequestBody', 1),
(2, 'ResponseBody', 1);

INSERT INTO part (id, widget_id, body_id, sort_order, created_at, updated_at) VALUES
(1, 1, 1, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(2, 2, 1, 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(3, 1, 2, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO log_entry (id, part_id, payload, sort_order, created_at, updated_at) VALUES
(1, 1, 'Part 1 - created', 1 , CURRENT_TIMESTAMP - INTERVAL '10' MINUTE, CURRENT_TIMESTAMP - INTERVAL '10' MINUTE),
(2, 1, 'Part 1 - validated',2, CURRENT_TIMESTAMP - INTERVAL '5' MINUTE, CURRENT_TIMESTAMP - INTERVAL '5' MINUTE),
(3, 1, 'Part 1 - persisted',3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
(4, 2, 'Part 2 - created',1, CURRENT_TIMESTAMP - INTERVAL '7' MINUTE, CURRENT_TIMESTAMP - INTERVAL '7' MINUTE),
(5, 2, 'Part 2 - error',2, CURRENT_TIMESTAMP - INTERVAL '2' MINUTE, CURRENT_TIMESTAMP - INTERVAL '2' MINUTE);