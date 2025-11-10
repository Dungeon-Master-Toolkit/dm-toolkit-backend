package com.dm.toolkit.weather.persistence.repository;

import com.dm.toolkit.weather.domain.entity.WindRollRule;
import com.dm.toolkit.weather.domain.enumeration.WindType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface WindRollRuleJpaRepository extends JpaRepository<WindRollRule, Long> {

    @Query("SELECT r.resultWind FROM WindRollRule r WHERE r.currentWind = :currentWind AND :roll BETWEEN r.roll_from AND r.roll_to")
    WindType findResultWind(WindType currentWind, int roll);

}
