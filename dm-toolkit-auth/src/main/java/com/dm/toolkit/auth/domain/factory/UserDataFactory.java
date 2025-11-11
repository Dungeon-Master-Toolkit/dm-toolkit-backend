package com.dm.toolkit.auth.domain.factory;

import com.dm.toolkit.auth.domain.entity.Role;
import com.dm.toolkit.auth.domain.entity.UserData;
import com.dm.toolkit.auth.domain.enumeration.UserRole;
import com.dm.toolkit.auth.persistence.repository.RoleJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserDataFactory {
    private final RoleJpaRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserData createNewUser(String username, String rawPassword, String email) {
        Role freeRole = roleRepository.findByName(UserRole.FREE)
                .orElseThrow(() -> new IllegalStateException("Default role '" + UserRole.FREE.name() + "' not found"));

        UserData user = new UserData();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(rawPassword));
        user.setEmail(email);
        user.getRoles().add(freeRole);

        return user;
    }
}
