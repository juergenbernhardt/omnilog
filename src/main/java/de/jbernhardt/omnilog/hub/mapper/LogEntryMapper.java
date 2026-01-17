package de.jbernhardt.omnilog.hub.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import de.jbernhardt.omnilog.hub.dto.LogEntryDto;
import de.jbernhardt.omnilog.hub.repository.LogEntryEntity;

@Mapper
public interface LogEntryMapper {

    LogEntryMapper INSTANCE = Mappers.getMapper( LogEntryMapper.class );

    LogEntryEntity toLogEntryEntity(LogEntryDto dto);

    LogEntryDto tLogEntryDto(LogEntryEntity entity);

}
