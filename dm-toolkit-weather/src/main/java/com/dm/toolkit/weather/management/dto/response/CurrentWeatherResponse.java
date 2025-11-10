package com.dm.toolkit.weather.management.dto.response;

import com.dm.toolkit.weather.domain.enumeration.WeatherType;
import com.dm.toolkit.weather.domain.enumeration.WindDirection;
import com.dm.toolkit.weather.domain.enumeration.WindType;
import lombok.Builder;

@Builder
public record CurrentWeatherResponse(WeatherType weatherType, WindType windType, WindDirection windDirection, int duration) {
}