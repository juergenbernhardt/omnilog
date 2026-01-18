package de.jbernhardt.omnilog.hub.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import de.jbernhardt.omnilog.hub.dto.TopicDto;
import de.jbernhardt.omnilog.hub.entity.TopicEntity;

// import de.jbernhardt.omnilog.hub.dto.LogEntryDto;
// import de.jbernhardt.omnilog.hub.entity.LogEntryEntity;

@Mapper
public interface DtoEntityMapper {

    DtoEntityMapper INSTANCE = Mappers.getMapper(DtoEntityMapper.class);

    // LogEntryEntity toLogEntryEntity(LogEntryDto dto);

    // LogEntryDto tLogEntryDto(LogEntryEntity entity);

    @Mapping(target = "bodies", ignore = true)
    TopicEntity toTopicEntity(TopicDto dto);

    TopicDto toTopicDto(TopicEntity entity);

}
