package de.jbernhardt.omnilog.hub.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import de.jbernhardt.omnilog.hub.entity.WidgetEntity;

@Repository
public interface WidgetRepository extends CrudRepository<WidgetEntity, Long> {

}