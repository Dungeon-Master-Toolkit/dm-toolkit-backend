package com.dm.toolkit.weather.management.service;

import com.dm.toolkit.weather.domain.enumeration.WeatherType;
import com.dm.toolkit.weather.persistence.repository.WeatherRollRuleJpaRepository;

public class CalculateWeatherService {

    private final WeatherRollRuleJpaRepository weatherRollRuleJpaRepository;

    public CalculateWeatherService(WeatherRollRuleJpaRepository weatherRollRuleJpaRepository) {
        this.weatherRollRuleJpaRepository = weatherRollRuleJpaRepository;
    }

    public WeatherType calculateWeather(int roll, WeatherType currentWeather) {
        return weatherRollRuleJpaRepository.findResultWeather(currentWeather, roll);
    }

}
