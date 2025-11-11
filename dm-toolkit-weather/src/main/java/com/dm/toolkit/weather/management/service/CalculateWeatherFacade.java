package com.dm.toolkit.weather.management.service;

import com.dm.toolkit.auth.service.impl.CurrentUserService;
import com.dm.toolkit.weather.management.business.bo.SessionBusinessObject;
import com.dm.toolkit.weather.management.business.repository.SessionRepository;
import com.dm.toolkit.weather.management.dto.request.RollWeatherRequest;
import com.dm.toolkit.weather.management.dto.response.CurrentWeatherResponse;
import com.dm.toolkit.weather.management.mapper.dto.CurrentWeatherDtoMapper;
import jakarta.transaction.Transactional;

public class CalculateWeatherFacade {

    private final CurrentUserService currentUserService;
    private final SessionRepository sessionRepository;
    private final CurrentWeatherDtoMapper currentWeatherDtoMapper;
    private final CalculateWeatherService calculateWeatherService;
    private final CalculateWindService calculateWindService;
    private final CalculateWindDirectionService calculateWindDirectionService;
    private final CalculateTimeService calculateTimeService;

    public CalculateWeatherFacade(CurrentUserService currentUserService,
                                  SessionRepository sessionRepository,
                                  CurrentWeatherDtoMapper currentWeatherDtoMapper,
                                  CalculateWeatherService calculateWeatherService,
                                  CalculateWindService calculateWindService,
                                  CalculateWindDirectionService calculateWindDirectionService,
                                  CalculateTimeService calculateTimeService) {
        this.currentUserService = currentUserService;
        this.sessionRepository = sessionRepository;
        this.currentWeatherDtoMapper = currentWeatherDtoMapper;
        this.calculateWeatherService = calculateWeatherService;
        this.calculateWindService = calculateWindService;
        this.calculateWindDirectionService = calculateWindDirectionService;
        this.calculateTimeService = calculateTimeService;
    }

    @Transactional
    public CurrentWeatherResponse calculateWeather(RollWeatherRequest rollWeatherRequest) {
        SessionBusinessObject sessionBusinessObject = sessionRepository.findByUserDataId(currentUserService.getCurrentUser().getId());

        sessionBusinessObject = sessionBusinessObject.changeWeather(calculateWeatherService.calculateWeather(
                        rollWeatherRequest.weatherRoll(),
                        sessionBusinessObject.getCurrentWeather()
                )
        );

        sessionBusinessObject = sessionBusinessObject.changeWind(calculateWindService.calculateWind(
                        rollWeatherRequest.weatherRoll(),
                        sessionBusinessObject.getCurrentWind()
                )
        );

        sessionBusinessObject = sessionBusinessObject.changeWindDirection(calculateWindDirectionService.calculateWindDirection(
                        rollWeatherRequest.weatherRoll(),
                        sessionBusinessObject.getCurrentWindDirection()
                )
        );

        sessionRepository.save(sessionBusinessObject);


        int duration = calculateTimeService.calculateTime(rollWeatherRequest.timeRoll());

        System.out.println("Weather roll [" + rollWeatherRequest.weatherRoll() + "]: duration " + duration + "h "
                + ", weather: " + sessionBusinessObject.getCurrentWeather()
                + ", wind: " + sessionBusinessObject.getCurrentWind()
                + ", wind direction: " + sessionBusinessObject.getCurrentWindDirection()
        );

        return currentWeatherDtoMapper.toResponse(sessionBusinessObject);
    }

}
