package com.ecom.service;

import com.ecom.model.RefreshToken;
import com.ecom.model.User;
import com.ecom.repository.RefreshTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {
    private final RefreshTokenRepository refreshTokenRepository;
    public String create(User user) {
        RefreshToken token = new RefreshToken();
        token.setUser(user);
        token.setToken(UUID.randomUUID().toString());
        token.setExpiryDate(Instant.now().plusSeconds(7 * 86400));
        token.setRevoked(false);

        refreshTokenRepository.save(token);
        return token.getToken();
    }

}
