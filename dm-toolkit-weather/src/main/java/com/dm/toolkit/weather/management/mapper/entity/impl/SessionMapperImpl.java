package com.dm.toolkit.weather.management.mapper.entity.impl;

import com.dm.toolkit.weather.domain.entity.Session;
import com.dm.toolkit.weather.management.business.bo.SessionBusinessObject;
import com.dm.toolkit.weather.management.mapper.entity.SessionMapper;
import com.dm.toolkit.weather.management.mapper.entity.SessionStateMapper;

public class SessionMapperImpl implements SessionMapper {

    private final SessionStateMapper sessionStateMapper;

    public SessionMapperImpl(SessionStateMapper sessionStateMapper) {
        this.sessionStateMapper = sessionStateMapper;
    }

    @Override
    public SessionBusinessObject toBO(Session entity) {
        return SessionBusinessObject.builder()
                .id(entity.getId())
                .creationDate(entity.getCreationDate())
                .modificationDate(entity.getModificationDate())
                .version(entity.getVersion())
                .name(entity.getName())
                .stateBusinessObject(sessionStateMapper.toBO(entity.getSessionState()))
                .userData(entity.getUserData())
                .build();
    }

    @Override
    public Session toEntity(SessionBusinessObject bo) {
        return Session.builder()
                .id(bo.getId())
                .creationDate(bo.getCreationDate())
                .modificationDate(bo.getModificationDate())
                .version(bo.getVersion())
                .name(bo.getName())
                .sessionState(sessionStateMapper.toEntity(bo.getStateBusinessObject()))
                .userData(bo.getUserData())
                .build();
    }
}
