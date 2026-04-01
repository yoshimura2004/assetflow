package com.assetflow.assetflow.jwt;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Collections;
import java.util.Date;
import java.util.List;

@Slf4j // 로그 출력을 위해 추가
@Component
public class TokenProvider {

    // 1. 암호화 키 (실무에서는 application.properties에 숨겨야 하지만, 지금은 하드코딩)
    // 32글자 이상이어야 안전합니다.
    private final Key key = Keys.hmacShaKeyFor("AssetFlowSecretKeyMustBeVeryVeryLongString1234".getBytes());

    private final long EXPIRATION_TIME = 1000 * 60 * 60 * 24; // 24시간 (테스트 편의상 늘림)

    // 2. 토큰 생성 (로그인 시 호출)
    public String createToken(String email) {
        return Jwts.builder()
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    // [신규] 3. 토큰에서 인증 정보(Authentication) 꺼내기
    // 필터가 이 메서드를 호출해서 "누가 로그인했는지" 알아냅니다.
    public Authentication getAuthentication(String token) {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody();

        // 유저 객체를 만들어서 Spring Security에게 넘겨줍니다.
        User principal = new User(claims.getSubject(), "",
                List.of(new SimpleGrantedAuthority("ROLE_USER")));

        return new UsernamePasswordAuthenticationToken(principal, token, principal.getAuthorities());
    }

    // [신규] 4. 토큰이 유효한지 검사하기
    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
            return true;
        } catch (SecurityException | MalformedJwtException e) {
            log.info("잘못된 JWT 서명입니다.");
        } catch (ExpiredJwtException e) {
            log.info("만료된 JWT 토큰입니다.");
        } catch (UnsupportedJwtException e) {
            log.info("지원되지 않는 JWT 토큰입니다.");
        } catch (IllegalArgumentException e) {
            log.info("JWT 토큰이 잘못되었습니다.");
        }
        return false;
    }
}