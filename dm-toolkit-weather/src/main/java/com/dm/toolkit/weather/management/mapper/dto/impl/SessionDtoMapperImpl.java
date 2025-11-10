package com.dm.toolkit.weather.management.mapper.dto.impl;


import com.dm.toolkit.weather.management.business.bo.SessionBusinessObject;
import com.dm.toolkit.weather.management.dto.response.SessionDataResponse;
import com.dm.toolkit.weather.management.mapper.dto.SessionDtoMapper;

public class SessionDtoMapperImpl implements SessionDtoMapper {

    @Override
    public SessionDataResponse toResponse(SessionBusinessObject sessionBusinessObject) {
        return SessionDataResponse.builder()
                .sessionId(sessionBusinessObject.getId())
                .sessionName(sessionBusinessObject.getName())
                .sessionStateId(sessionBusinessObject.getStateBusinessObject().getId())
                .build();
    }

}
