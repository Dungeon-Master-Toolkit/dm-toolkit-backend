package com.dm.toolkit.weather.management.mapper.dto;


import com.dm.toolkit.weather.management.business.bo.SessionBusinessObject;
import com.dm.toolkit.weather.management.dto.response.CurrentWeatherResponse;

public interface CurrentWeatherDtoMapper {

    CurrentWeatherResponse toResponse(SessionBusinessObject sessionBusinessObject);

}
