package com.dm.toolkit.weather.management.configuration;


import com.dm.toolkit.auth.persistence.repository.UserDataJpaRepository;
import com.dm.toolkit.auth.service.impl.CurrentUserService;
import com.dm.toolkit.weather.management.business.repository.SessionRepository;
import com.dm.toolkit.weather.management.business.repository.impl.SessionRepositoryImpl;
import com.dm.toolkit.weather.management.controller.WeatherController;
import com.dm.toolkit.weather.management.mapper.dto.CurrentWeatherDtoMapper;
import com.dm.toolkit.weather.management.mapper.dto.SessionDtoMapper;
import com.dm.toolkit.weather.management.mapper.dto.impl.CurrentWeatherDtoMapperImpl;
import com.dm.toolkit.weather.management.mapper.dto.impl.SessionDtoMapperImpl;
import com.dm.toolkit.weather.management.mapper.entity.SessionMapper;
import com.dm.toolkit.weather.management.mapper.entity.SessionStateMapper;
import com.dm.toolkit.weather.management.mapper.entity.impl.SessionMapperImpl;
import com.dm.toolkit.weather.management.mapper.entity.impl.SessionStateMapperImpl;
import com.dm.toolkit.weather.management.service.*;
import com.dm.toolkit.weather.persistence.repository.SessionJpaRepository;
import com.dm.toolkit.weather.persistence.repository.WeatherRollRuleJpaRepository;
import com.dm.toolkit.weather.persistence.repository.WindDirectionRollRuleJpaRepository;
import com.dm.toolkit.weather.persistence.repository.WindRollRuleJpaRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class WeatherCalculationConfiguration {

    @Bean
    public CurrentWeatherDtoMapper currentWeatherDtoMapper() {
        return new CurrentWeatherDtoMapperImpl();
    }

    @Bean
    public SessionDtoMapper sessionDtoMapper() {
        return new SessionDtoMapperImpl();
    }

    @Bean
    public SessionStateMapper sessionStateMapper() {
        return new SessionStateMapperImpl();
    }

    @Bean
    public SessionMapper sessionMapper(SessionStateMapper sessionStateMapper) {
        return new SessionMapperImpl(sessionStateMapper);
    }

    @Bean
    public SessionRepository sessionRepository(SessionJpaRepository sessionJpaRepository, SessionMapper sessionMapper) {
        return new SessionRepositoryImpl(sessionJpaRepository, sessionMapper);
    }

    @Bean
    public CurrentUserService currentUserService(UserDataJpaRepository userDataJpaRepository) {
        return new CurrentUserService(userDataJpaRepository);
    }

    @Bean
    public SessionDataService sessionDataService(CurrentUserService currentUserService, SessionRepository sessionRepository, SessionDtoMapper sessionDtoMapper) {
        return new SessionDataService(currentUserService, sessionRepository, sessionDtoMapper);
    }

    @Bean
    public CalculateWeatherService calculateWeatherService(WeatherRollRuleJpaRepository weatherRollRuleJpaRepository) {
        return new CalculateWeatherService(weatherRollRuleJpaRepository);
    }

    @Bean
    public CalculateWindService calculateWindService(WindRollRuleJpaRepository windRollRuleJpaRepository) {
        return new CalculateWindService(windRollRuleJpaRepository);
    }

    @Bean
    public CalculateWindDirectionService calculateWindDirectionService(WindDirectionRollRuleJpaRepository windDirectionRollRuleJpaRepository) {
        return new CalculateWindDirectionService(windDirectionRollRuleJpaRepository);
    }

    @Bean
    public CalculateTimeService calculateTimeService() {
        return new CalculateTimeService();
    }

    @Bean
    public CalculateWeatherFacade calculateWeatherFacade(CurrentUserService currentUserService,
                                                         SessionRepository sessionRepository,
                                                         CurrentWeatherDtoMapper currentWeatherDtoMapper,
                                                         CalculateWeatherService calculateWeatherService,
                                                         CalculateWindService calculateWindService,
                                                         CalculateWindDirectionService calculateWindDirectionService,
                                                         CalculateTimeService calculateTimeService) {
        return new CalculateWeatherFacade(currentUserService, sessionRepository, currentWeatherDtoMapper, calculateWeatherService,
                calculateWindService, calculateWindDirectionService, calculateTimeService);
    }

    @Bean
    public WeatherController weatherController(CalculateWeatherFacade calculateWeatherFacade, SessionDataService sessionDataService) {
        return new WeatherController(calculateWeatherFacade, sessionDataService);
    }

}
