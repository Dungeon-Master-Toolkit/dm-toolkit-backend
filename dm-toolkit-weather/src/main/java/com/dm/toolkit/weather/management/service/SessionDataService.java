package com.dm.toolkit.weather.management.service;

import com.dm.toolkit.auth.domain.entity.UserData;
import com.dm.toolkit.auth.service.impl.CurrentUserService;
import com.dm.toolkit.weather.management.business.bo.SessionBusinessObject;
import com.dm.toolkit.weather.management.business.bo.SessionStateBusinessObject;
import com.dm.toolkit.weather.management.business.repository.SessionRepository;
import com.dm.toolkit.weather.management.dto.request.CreateNewSessionRequest;
import com.dm.toolkit.weather.management.dto.response.SessionDataResponse;
import com.dm.toolkit.weather.management.mapper.dto.SessionDtoMapper;
import org.springframework.transaction.annotation.Transactional;

public class SessionDataService {

    private final CurrentUserService currentUserService;
    private final SessionRepository sessionRepository;
    private final SessionDtoMapper sessionDtoMapper;

    public SessionDataService(CurrentUserService currentUserService, SessionRepository sessionRepository, SessionDtoMapper sessionDtoMapper) {
        this.currentUserService = currentUserService;
        this.sessionRepository = sessionRepository;
        this.sessionDtoMapper = sessionDtoMapper;
    }

    @Transactional
    public SessionDataResponse createNewSessionData(CreateNewSessionRequest request) {
        UserData currentUser = currentUserService.getCurrentUser();

        SessionStateBusinessObject sessionStateBusinessObject = SessionStateBusinessObject.builder()
                .weather(request.weather())
                .wind(request.wind())
                .windDirection(request.windDirection())
                .hour(request.hour())
                .minute(request.minute())
                .build();

        SessionBusinessObject sessionBusinessObject = SessionBusinessObject.builder()
                .userData(currentUser)
                .name(request.sessionName())
                .stateBusinessObject(sessionStateBusinessObject)
                .build();

        return sessionDtoMapper.toResponse(sessionRepository.save(sessionBusinessObject));
    }

}
