package de.jbernhardt.omnilog.hub.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import de.jbernhardt.omnilog.hub.entity.PartEntity;

@Repository
public interface PartRepository extends CrudRepository<PartEntity, Long> {

}
