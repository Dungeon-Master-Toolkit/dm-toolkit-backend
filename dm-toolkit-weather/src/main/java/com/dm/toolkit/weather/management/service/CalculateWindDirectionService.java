package com.dm.toolkit.weather.management.service;

import com.dm.toolkit.weather.domain.enumeration.WindDirection;
import com.dm.toolkit.weather.persistence.repository.WindDirectionRollRuleJpaRepository;

public class CalculateWindDirectionService {

    private final WindDirectionRollRuleJpaRepository windDirectionRollRuleJpaRepository;

    public CalculateWindDirectionService(WindDirectionRollRuleJpaRepository windDirectionRollRuleJpaRepository) {
        this.windDirectionRollRuleJpaRepository = windDirectionRollRuleJpaRepository;
    }

    public WindDirection calculateWindDirection(int roll, WindDirection currentWindDirection) {
        return windDirectionRollRuleJpaRepository.findResultWindDirection(currentWindDirection, roll);
    }

}
