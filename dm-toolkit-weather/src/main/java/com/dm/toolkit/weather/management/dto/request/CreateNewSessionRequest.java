package com.dm.toolkit.weather.management.dto.request;


import com.dm.toolkit.weather.domain.enumeration.WeatherType;
import com.dm.toolkit.weather.domain.enumeration.WindDirection;
import com.dm.toolkit.weather.domain.enumeration.WindType;

public record CreateNewSessionRequest(String sessionName,
                                      WeatherType weather,
                                      WindType wind,
                                      WindDirection windDirection,
                                      int hour,
                                      int minute) {
}
