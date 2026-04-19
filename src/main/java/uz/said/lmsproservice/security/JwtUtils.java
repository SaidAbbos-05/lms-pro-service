package uz.said.lmsproservice.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import uz.said.lmsproservice.common.properties.JwtProperties;
import uz.said.lmsproservice.security.dto.AuthResponse;
import uz.said.lmsproservice.security.dto.TokenDto;

import javax.crypto.SecretKey;
import java.util.*;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Component
public class JwtUtils {

    private final JwtProperties jwtProperties;

    public String buildToken(String username, Map<String, Object> claims, Date exp) {
        return Jwts.builder()
                .signWith(getSecretKey())
                .issuedAt(new Date())
                .subject(username)
                .expiration(exp)
                .claims(claims)
                .compact();

    }

    public TokenDto generateAccessToken(String username, Map<String, Object> claims) {

        Date accessTokenExp = new Date(System.currentTimeMillis() + jwtProperties.getAccessTokenExpire());
        return TokenDto.builder()
                .expiry(accessTokenExp)
                .token(buildToken(username, claims, accessTokenExp))
                .build();
    }

    public TokenDto generateRefreshToken(String username, Map<String, Object> claims) {
        Date exp = new Date(System.currentTimeMillis() + jwtProperties.getRefreshTokenExpire());
        return TokenDto.builder()
                .expiry(exp)
                .token(buildToken(username, claims, exp))
                .build();
    }

    public AuthResponse refreshToken(String refreshToken, Locale locale) {
        Claims claims = validateToken(refreshToken, locale);
        TokenDto tokenDto = generateAccessToken(claims.getSubject(), claims);

        return AuthResponse.builder()
                .accessToken(tokenDto)
                .refreshToken(TokenDto.builder()
                        .token(refreshToken)
                        .expiry(claims.getExpiration())
                        .build())
                .build();
    }

    private Claims extractClaims(String refreshToken) {
        return Jwts.parser()
                .verifyWith(getSecretKey())
                .build()
                .parseSignedClaims(refreshToken)
                .getPayload();
    }

    private SecretKey getSecretKey() {
        return Keys.hmacShaKeyFor(jwtProperties.getSecret().getBytes());
    }

    public Claims validateToken(String token, Locale locale) {
        if (token == null || !token.startsWith("Bearer ")) {
            throw new BadCredentialsException("Token not valid");
        }
        token = token.replaceFirst("Bearer ", "");
        try {
            token = token.replace("Bearer ", "");
            Claims claims = extractClaims(token);
            if (claims.getExpiration().before(new Date())) {
                throw new BadCredentialsException("Token not valid");
            }
            return claims;
        } catch (Exception e) {
            throw new BadCredentialsException("Token not valid");
        }
    }


    public UserDetails makeUserDetails(Claims claims, boolean syncDb, Locale locale) {
        String username;
        String password;
        List<SimpleGrantedAuthority> authorities;
        if (syncDb) {
            // Not used
            authorities = List.of();
            username = claims.getSubject();
            password = "";
        } else {

            String roleName = claims.get("role", String.class);
            ArrayList<String> permissions = claims.get("permissions", ArrayList.class);

            authorities = permissions != null ? permissions.stream().map(SimpleGrantedAuthority::new).collect(Collectors.toList()) : List.of();
            if (roleName != null) {
                authorities.add(new SimpleGrantedAuthority("ROLE_" + roleName));
            }
            username = claims.getSubject();
            password = claims.get("password", String.class);
        }

        return new User(username, password != null ? password : "", authorities);

    }


}
