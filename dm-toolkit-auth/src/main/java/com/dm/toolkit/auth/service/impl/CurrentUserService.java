package com.dm.toolkit.auth.service.impl;

import com.dm.toolkit.auth.domain.entity.UserData;
import com.dm.toolkit.auth.persistence.repository.UserDataJpaRepository;
import com.dm.toolkit.auth.security.UserDetailsImpl;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;


public class CurrentUserService {

    private final UserDataJpaRepository userDataJpaRepository;

    public CurrentUserService(UserDataJpaRepository userDataJpaRepository) {
        this.userDataJpaRepository = userDataJpaRepository;
    }

    public UserData getCurrentUser() {
        UserDetailsImpl userDetails = (UserDetailsImpl) SecurityContextHolder.getContext()
                .getAuthentication()
                .getPrincipal();

        String username = userDetails.getUsername();

        return userDataJpaRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }
}
