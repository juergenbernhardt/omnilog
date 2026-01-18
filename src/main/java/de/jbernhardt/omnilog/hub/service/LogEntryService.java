package de.jbernhardt.omnilog.hub.service;

import org.springframework.stereotype.Service;

import de.jbernhardt.omnilog.hub.repository.LogEntryRepository;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class LogEntryService {

    private LogEntryRepository repository;

    // public LogEntryDto createLog(){
    // var newEntry = new LogEntryEntity();
    // newEntry.setPayload(UUID.randomUUID().toString());
    // newEntry.setCreatedAt(Instant.now());
    // LogEntryEntity save = repository.save(newEntry);
    // return LogEntryMapper.INSTANCE.tLogEntryDto(save);
    // }

    // public List<LogEntryDto> getList() {
    // List<LogEntryEntity> all = (List<LogEntryEntity>) repository.findAll();
    // return all.stream().map(LogEntryMapper.INSTANCE::tLogEntryDto).toList();
    // }

}
