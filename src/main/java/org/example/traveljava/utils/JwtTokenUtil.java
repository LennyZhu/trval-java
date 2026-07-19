package org.example.traveljava.utils;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.example.traveljava.config.jwtConfig;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtTokenUtil {

    private final jwtConfig jwtConfig;

    public JwtTokenUtil(jwtConfig jwtConfig) {
        this.jwtConfig = jwtConfig;
    }

    /**
     * 生成 JWT Token
     */
    public String generateToken(Long userId, String username, int roleType) {
        Date now = new Date();
        Date expiration = new Date(now.getTime() + jwtConfig.getExpiration());

        return JWT.create()
                .withClaim("userId", userId)
                .withClaim("username", username)
                .withClaim("roleType", roleType)
                .withIssuedAt(now)
                .withExpiresAt(expiration)
                .withIssuer("mental-health-assistant")
                .sign(Algorithm.HMAC256(jwtConfig.getSecret()));
    }

    /**
     * 验证 Token
     */
    public DecodedJWT validateToken(String token) {
        try {
            return JWT.require(Algorithm.HMAC256(jwtConfig.getSecret()))
                    .build()
                    .verify(token);
        } catch (JWTVerificationException e) {
            return null;
        }
    }

    /**
     * 从 Token 中获取 userId
     */
    public Long getUserId(String token) {
        DecodedJWT jwt = validateToken(token);
        return jwt != null ? jwt.getClaim("userId").asLong() : null;
    }
}
