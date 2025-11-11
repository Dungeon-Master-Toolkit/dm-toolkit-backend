package com.dm.toolkit.auth.persistence.repository;

import com.dm.toolkit.auth.domain.entity.Role;
import com.dm.toolkit.auth.domain.enumeration.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleJpaRepository extends JpaRepository<Role, Long> {

    Optional<Role> findByName(UserRole name);

}
