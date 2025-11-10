package com.dm.toolkit.weather.management.business.bo;

import com.dm.toolkit.auth.domain.entity.UserData;
import com.dm.toolkit.weather.domain.enumeration.WeatherType;
import com.dm.toolkit.weather.domain.enumeration.WindDirection;
import com.dm.toolkit.weather.domain.enumeration.WindType;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Getter
@Setter
@SuperBuilder(toBuilder = true)
public class SessionBusinessObject {
    private final Long id;
    private final LocalDateTime creationDate;
    private final LocalDateTime modificationDate;
    private final Long version;
    private final String name;
    private final UserData userData; // TODO: Change to DTO
    private final SessionStateBusinessObject stateBusinessObject;

    public SessionBusinessObject changeWeather(WeatherType weatherType) {
        return this.toBuilder()
                .stateBusinessObject(stateBusinessObject.withWeather(weatherType))
                .build();
    }

    public SessionBusinessObject changeWind(WindType windType) {
        return this.toBuilder()
                .stateBusinessObject(stateBusinessObject.withWind(windType))
                .build();
    }

    public SessionBusinessObject changeWindDirection(WindDirection windDirection) {
        return this.toBuilder()
                .stateBusinessObject(stateBusinessObject.withWindDirection(windDirection))
                .build();
    }

    public SessionBusinessObject changeHour(Integer hour) {
        return this.toBuilder()
                .stateBusinessObject(stateBusinessObject.withHour(hour))
                .build();
    }

    public SessionBusinessObject changeMinute(Integer minute) {
        return this.toBuilder()
                .stateBusinessObject(stateBusinessObject.withMinute(minute))
                .build();
    }

    public WeatherType getCurrentWeather() {
        return stateBusinessObject.getWeather();
    }

    public WindType getCurrentWind() {
        return stateBusinessObject.getWind();
    }

    public WindDirection getCurrentWindDirection() {
        return stateBusinessObject.getWindDirection();
    }

    public Integer getCurrentDuration() {
        return this.stateBusinessObject.getHour(); //TODO: Duration has to be implemented, check if hour:minute concept is useful
    }

}
