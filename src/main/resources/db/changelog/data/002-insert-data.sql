--liquibase formatted sql
--changeset jbernhardt:002-insert-data
INSERT INTO widget (id, payload, name, updated_at ,created_at)
VALUES
  (1, '', 'name1' ,CURRENT_TIMESTAMP ,CURRENT_TIMESTAMP),
  (2, '', 'name2' , CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO log_entry (id, payload, widget_id ,updated_at ,created_at)
VALUES
  (1, 'i am a text btw', 1, CURRENT_TIMESTAMP ,CURRENT_TIMESTAMP),
  (2, 'sudo pacman -Syu', 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);