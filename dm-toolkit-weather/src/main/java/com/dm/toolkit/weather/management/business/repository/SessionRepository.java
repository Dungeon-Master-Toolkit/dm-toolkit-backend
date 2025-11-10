package com.dm.toolkit.weather.management.business.repository;


import com.dm.toolkit.weather.management.business.bo.SessionBusinessObject;

public interface SessionRepository {

    SessionBusinessObject save(SessionBusinessObject session);
    SessionBusinessObject findByUserDataId(Long sessionId);

}
