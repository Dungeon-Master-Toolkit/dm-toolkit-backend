package com.dm.toolkit.weather.persistence.repository;

import com.dm.toolkit.weather.domain.entity.SessionState;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SessionStateJpaRepository extends JpaRepository<SessionState, Long> {

}
