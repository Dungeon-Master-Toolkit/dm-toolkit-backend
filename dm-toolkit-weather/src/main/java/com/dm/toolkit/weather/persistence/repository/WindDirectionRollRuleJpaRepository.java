package com.dm.toolkit.weather.persistence.repository;

import com.dm.toolkit.weather.domain.entity.WindDirectionRollRule;
import com.dm.toolkit.weather.domain.enumeration.WindDirection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface WindDirectionRollRuleJpaRepository extends JpaRepository<WindDirectionRollRule, Long> {

    @Query("SELECT r.resultWindDirection FROM WindDirectionRollRule r WHERE r.currentWindDirection = :currentWindDirection AND :roll BETWEEN r.roll_from AND r.roll_to")
    WindDirection findResultWindDirection(WindDirection currentWindDirection, int roll);

}
