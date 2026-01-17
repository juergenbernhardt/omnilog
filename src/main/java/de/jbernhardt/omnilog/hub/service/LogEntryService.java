package de.jbernhardt.omnilog.hub.service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import de.jbernhardt.omnilog.hub.dto.LogEntryDto;
import de.jbernhardt.omnilog.hub.mapper.LogEntryMapper;
import de.jbernhardt.omnilog.hub.repository.LogEntryEntity;
import de.jbernhardt.omnilog.hub.repository.LogEntryRepository;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class LogEntryService {

    private LogEntryRepository repository;


    public LogEntryDto createLog(){
        var newEntry = new LogEntryEntity();
        newEntry.setPayload(UUID.randomUUID().toString());
        newEntry.setCreatedAt(Instant.now());
        LogEntryEntity save = repository.save(newEntry);
        return LogEntryMapper.INSTANCE.tLogEntryDto(save);
    }

    public List<LogEntryDto> getList() {
        List<LogEntryEntity> all = (List<LogEntryEntity>) repository.findAll();
        return all.stream().map(LogEntryMapper.INSTANCE::tLogEntryDto).toList();
    }





    
}
