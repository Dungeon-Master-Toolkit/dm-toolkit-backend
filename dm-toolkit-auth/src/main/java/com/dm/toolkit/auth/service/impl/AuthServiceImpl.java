package com.dm.toolkit.auth.service.impl;

import com.dm.toolkit.auth.domain.entity.RefreshToken;
import com.dm.toolkit.auth.domain.entity.UserData;
import com.dm.toolkit.auth.domain.factory.UserDataFactory;
import com.dm.toolkit.auth.payload.request.LoginRequest;
import com.dm.toolkit.auth.payload.request.RegisterRequest;
import com.dm.toolkit.auth.persistence.repository.UserDataJpaRepository;
import com.dm.toolkit.auth.security.UserDetailsImpl;
import com.dm.toolkit.auth.service.AuthService;
import com.dm.toolkit.auth.service.JwtService;
import com.dm.toolkit.auth.service.RefreshTokenService;
import org.springframework.http.ResponseCookie;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class AuthServiceImpl implements AuthService {

    private final RefreshTokenService refreshTokenService;

    private final JwtService jwtService;

    private final AuthenticationManager authenticationManager;

    private final UserDataJpaRepository userDataJpaRepository;

    private final UserDataFactory userDataFactory;


    public AuthServiceImpl(RefreshTokenService refreshTokenService, JwtService jwtService,
                           AuthenticationManager authenticationManager, UserDataJpaRepository userDataJpaRepository,
                           UserDataFactory userDataFactory) {
        this.refreshTokenService = refreshTokenService;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
        this.userDataJpaRepository = userDataJpaRepository;
        this.userDataFactory = userDataFactory;
    }

    @Override
    public UserDetails createUserDetails(LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));
        SecurityContextHolder.getContext().setAuthentication(authentication);

        return (UserDetailsImpl) authentication.getPrincipal();
    }

    @Override
    public Boolean doesUserExistByUsername(String username) {
        return userDataJpaRepository.existsByUsername(username);
    }

    @Override
    public Boolean doesUserExistByEmail(String email) {
        return userDataJpaRepository.existsByEmail(email);
    }

    @Override
    public ResponseCookie createRefreshTokenCookie(UserDetailsImpl userDetails) {
        RefreshToken refreshToken = refreshTokenService.getRefreshToken(userDetails.getId());
        return jwtService.generateRefreshJwtCookie(refreshToken.getToken());
    }

    @Transactional
    @Override
    public UserData registerNewUser(RegisterRequest registerRequest) {
        UserData userData = userDataFactory.createNewUser(
                registerRequest.getUsername(),
                registerRequest.getPassword(),
                registerRequest.getEmail());

        return userDataJpaRepository.save(userData);
    }

}
