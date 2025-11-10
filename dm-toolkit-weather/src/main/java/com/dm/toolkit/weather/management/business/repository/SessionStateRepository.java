package com.dm.toolkit.weather.management.business.repository;


import com.dm.toolkit.weather.management.business.bo.SessionStateBusinessObject;

public interface SessionStateRepository {

    SessionStateBusinessObject save(SessionStateBusinessObject sessionState);

}
