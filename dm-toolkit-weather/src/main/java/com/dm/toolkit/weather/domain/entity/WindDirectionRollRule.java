package com.dm.toolkit.weather.domain.entity;

import com.dm.toolkit.persistence.domain.entity.AbstractEntity;
import com.dm.toolkit.weather.domain.enumeration.WindDirection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "wind_direction_roll_rule")
public class WindDirectionRollRule extends AbstractEntity {

    private int roll_from;

    private int roll_to;

    @Enumerated(EnumType.STRING)
    private WindDirection currentWindDirection;

    @Enumerated(EnumType.STRING)
    private WindDirection resultWindDirection;

}
