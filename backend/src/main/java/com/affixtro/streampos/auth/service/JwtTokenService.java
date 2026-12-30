package com.affixtro.streampos.auth.service;

import com.affixtro.streampos.auth.entity.UserRole;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
public class JwtTokenService {

    private final JwtEncoder jwtEncoder;
    private final String issuer;
    private final String audience;
    private final long accessTokenSeconds;

    public JwtTokenService(
            JwtEncoder jwtEncoder,
            @Value("${streampos.security.jwt.issuer}") String issuer,
            @Value("${streampos.security.jwt.audience}") String audience,
            @Value("${streampos.security.jwt.access-token-seconds}")
            long accessTokenSeconds
    ) {
        this.jwtEncoder = jwtEncoder;
        this.issuer = issuer;
        this.audience = audience;
        this.accessTokenSeconds = accessTokenSeconds;
    }

    public String generateAccessToken(UUID userId, UserRole role) {

        Instant now = Instant.now();

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer(issuer)
                .subject(userId.toString())
                .audience(List.of(audience))
                .issuedAt(now)
                .expiresAt(now.plusSeconds(accessTokenSeconds))
                .id(UUID.randomUUID().toString())
                .claim("roles", List.of(role.name()))
                .claim("token_use", "access")
                .build();

        JwsHeader header = JwsHeader
                .with(MacAlgorithm.HS256)
                .build();

        return jwtEncoder.encode(
                JwtEncoderParameters.from(header, claims)
        ).getTokenValue();
    }
}