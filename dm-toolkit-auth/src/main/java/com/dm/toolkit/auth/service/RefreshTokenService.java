package com.dm.toolkit.auth.service;


import com.dm.toolkit.auth.domain.entity.RefreshToken;

import java.util.Optional;

public interface RefreshTokenService {

    Optional<RefreshToken> findByToken(String token);

    RefreshToken getRefreshToken(Long userId);

    RefreshToken verifyExpiration(RefreshToken token);

    void removeRefreshToken(String token);

}
