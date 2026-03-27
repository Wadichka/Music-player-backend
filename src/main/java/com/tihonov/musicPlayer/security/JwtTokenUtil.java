package com.tihonov.musicPlayer.security;
import com.tihonov.musicPlayer.model.User;
import com.tihonov.musicPlayer.service.UserLookupService;
import com.tihonov.musicPlayer.service.UserService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Component
public class JwtTokenUtil {

    @Autowired
    UserLookupService userLookupService;

    private String secretkey = "fgyasgvuadgfudafuiadfuiu2heiu23he23hr23ri32rusuighewioghe8usr98uggsgsgsdg"; // Твой секретный ключ

    // Генерация JWT токена
    public String generateToken(String username) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("authorities", "USER");
        return createToken(claims, username);
    }

    // Валидация токена
    public boolean validateToken(String token, String username) {
        final String extractedUsername = extractUsername(token);
        return (extractedUsername.equals(username) && !isTokenExpired(token));
    }

    // Извлечение имени пользователя из токена
    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    // Проверка, истек ли токен
    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    // Извлечение даты истечения токена
    private Date extractExpiration(String token) {
        return extractAllClaims(token).getExpiration();
    }

    // Извлечение всех claims из токена
    public Claims extractAllClaims(String token) {
        return Jwts.parser()
                .setSigningKey(getKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    // Создание токена
    private String createToken(Map<String, Object> claims, String subject) {
        return Jwts.builder()
                .claims(claims)
                .subject(subject)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10)) // 10 часов
                .signWith(getKey())
                .compact();
    }

    private SecretKey getKey() {
        byte[] keyBytes = Decoders.BASE64.decode(secretkey);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public Long extractUserIdFromToken(String token) {
        // Извлекаем username из токена
        String username = extractUsername(token);

        // Ищем пользователя по имени в базе данных
        User user = userLookupService.findByUsername(username);

        // Возвращаем ID пользователя
        if (user != null) {
            return user.getId();
        } else {
            throw new UsernameNotFoundException("User not found");
        }
    }
}