package com.dm.toolkit.weather.persistence.repository;

import com.dm.toolkit.weather.domain.entity.Session;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SessionJpaRepository extends JpaRepository<Session, Long> {

    Session findByUserDataId(long userId);

}
