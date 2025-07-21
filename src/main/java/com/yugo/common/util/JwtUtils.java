package com.yugo.common.util;


import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.util.Base64;
import java.util.UUID;

public class JwtUtils {

    private static String jwtSecret;
    private static SecretKey key;

    public static void setJwtSecret(String secret) {
        jwtSecret = secret;
        key = Keys.hmacShaKeyFor(Base64.getDecoder().decode(jwtSecret));
    }

    public static boolean validateToken(String token) {
        try {
            parseToken(token);
            return true;
        } catch (JwtException | IllegalArgumentException e) {
            return false;
        }
    }

    public static UUID getUserIdFromToken(String token) {
        return UUID.fromString(parseToken(token).getSubject());
    }

    public static Claims parseToken(String token) {
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}
