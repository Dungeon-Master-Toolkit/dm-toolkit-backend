package com.dm.toolkit.weather.domain.entity;

import com.dm.toolkit.persistence.domain.entity.AbstractEntity;
import com.dm.toolkit.weather.domain.enumeration.WeatherType;
import com.dm.toolkit.weather.domain.enumeration.WindDirection;
import com.dm.toolkit.weather.domain.enumeration.WindType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@Entity
@SuperBuilder
@NoArgsConstructor
@Table(name = "session_state")
public class SessionState extends AbstractEntity {

    private int hour;

    private int minute;

    @Enumerated(EnumType.STRING)
    private WeatherType weather;

    @Enumerated(EnumType.STRING)
    private WindType wind;

    @Enumerated(EnumType.STRING)
    private WindDirection windDirection;

}
