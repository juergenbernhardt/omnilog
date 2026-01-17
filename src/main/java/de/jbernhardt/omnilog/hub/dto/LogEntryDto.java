package de.jbernhardt.omnilog.hub.dto;

import java.time.Instant;

import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class LogEntryDto {

    private Long id;

    private String payload;

    private Instant createdAt;
    
}
