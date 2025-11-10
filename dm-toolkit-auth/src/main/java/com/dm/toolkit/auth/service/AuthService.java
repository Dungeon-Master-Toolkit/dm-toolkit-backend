package com.dm.toolkit.auth.service;

import com.dm.toolkit.auth.domain.entity.UserData;
import com.dm.toolkit.auth.payload.request.LoginRequest;
import com.dm.toolkit.auth.payload.request.RegisterRequest;
import com.dm.toolkit.auth.security.UserDetailsImpl;
import org.springframework.http.ResponseCookie;
import org.springframework.security.core.userdetails.UserDetails;

public interface AuthService {

    UserDetails createUserDetails(LoginRequest loginRequest);

    Boolean doesUserExistByUsername(String username);

    Boolean doesUserExistByEmail(String email);

    UserData registerNewUser(RegisterRequest registerRequest);

    ResponseCookie createRefreshTokenCookie(UserDetailsImpl userDetails);

}
