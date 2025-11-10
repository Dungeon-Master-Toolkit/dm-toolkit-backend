package com.dm.toolkit.weather.management.mapper.entity;

import com.dm.toolkit.weather.domain.entity.Session;
import com.dm.toolkit.weather.management.business.bo.SessionBusinessObject;
import org.springframework.stereotype.Component;

@Component
public interface SessionMapper {

    // Entity -> BO
    SessionBusinessObject toBO(Session entity);

    // BO -> Entity
    Session toEntity(SessionBusinessObject bo);

}
