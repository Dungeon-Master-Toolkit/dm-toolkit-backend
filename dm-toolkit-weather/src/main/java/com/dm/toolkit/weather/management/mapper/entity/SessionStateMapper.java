package com.dm.toolkit.weather.management.mapper.entity;

import com.dm.toolkit.weather.domain.entity.SessionState;
import com.dm.toolkit.weather.management.business.bo.SessionStateBusinessObject;

public interface SessionStateMapper {

    // Entity -> BO
    SessionStateBusinessObject toBO(SessionState entity);

    // BO -> Entity
    SessionState toEntity(SessionStateBusinessObject bo);

}
