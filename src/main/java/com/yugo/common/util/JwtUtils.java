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

    public static String getRoleFromToken(String token) {
        return parseToken(token).get("role", String.class);
    }

    public static UUID getOrgIdFromToken(String token) {
        String orgId = parseToken(token).get("org_id", String.class);
        return orgId != null ? UUID.fromString(orgId) : null;
    }

    public static Claims parseToken(String token) {
        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}
