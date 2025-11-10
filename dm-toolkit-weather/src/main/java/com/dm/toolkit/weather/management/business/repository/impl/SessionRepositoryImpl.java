package com.dm.toolkit.weather.management.business.repository.impl;


import com.dm.toolkit.weather.management.business.bo.SessionBusinessObject;
import com.dm.toolkit.weather.management.business.repository.SessionRepository;
import com.dm.toolkit.weather.management.mapper.entity.SessionMapper;
import com.dm.toolkit.weather.persistence.repository.SessionJpaRepository;

public class SessionRepositoryImpl implements SessionRepository {

    private final SessionJpaRepository sessionJpaRepository;
    private final SessionMapper sessionMapper;

    public SessionRepositoryImpl(SessionJpaRepository sessionJpaRepository, SessionMapper sessionMapper) {
        this.sessionJpaRepository = sessionJpaRepository;
        this.sessionMapper = sessionMapper;
    }

    @Override
    public SessionBusinessObject save(SessionBusinessObject session) {
        System.out.println("lala");
        return sessionMapper.toBO(sessionJpaRepository.save(sessionMapper.toEntity(session)));
    }

    @Override
    public SessionBusinessObject findByUserDataId(Long sessionId) {
        return sessionMapper.toBO(sessionJpaRepository.findByUserDataId(sessionId));
    }
}
