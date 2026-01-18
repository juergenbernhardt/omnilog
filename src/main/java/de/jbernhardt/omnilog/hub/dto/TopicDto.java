package de.jbernhardt.omnilog.hub.dto;

import java.time.Instant;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class TopicDto {
    private Long id;

    private String name;

    private Instant createdAt;

    private Instant updatedAt;
}
