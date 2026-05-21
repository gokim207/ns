package dgsw.hs.kr.ns.global.jwt;

import dgsw.hs.kr.ns.domain.entity.User;
import dgsw.hs.kr.ns.domain.repository.UserJpaRepo;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.time.Duration;
import java.util.Date;

@Component
@RequiredArgsConstructor
public class TokenProvider {

    private final JwtProperties jwtProperties;
    private final UserJpaRepo userjpaRepo;
    private SecretKey secretKey;

    @PostConstruct
    void init() {
        byte[] bytes = Decoders.BASE64.decode(
                jwtProperties.getSecretKey()
        );
        this.secretKey = Keys.hmacShaKeyFor(bytes);
    }

    public Authentication getAuthentication(String token){
        String email = getSubject(token);
        User user = userjpaRepo.findByEmail(email).orElseThrow(
                () -> new UsernameNotFoundException("user not found with email : " + email)
        );
        CustomUserDetails userDetails = new CustomUserDetails(user);
        return new UsernamePasswordAuthenticationToken(
                userDetails,
                null,
                userDetails.getAuthorities()
        );
    }


    public String generateToken(User user, Duration expiredAt) {
        Date now = new Date();
        return makeToken(
                new Date(now.getTime() + expiredAt.toMillis()),
                user
        );
    }

    private String makeToken(Date expiry, User user) {
        Date now = new Date();
        return Jwts.builder()
                .header().type("JWT").and()
                .issuer(jwtProperties.getIssuer()) // 토큰 발급자
                .issuedAt(now) // 토큰 발급 시간
                .expiration(expiry) // 토큰 만료 시간
                .subject(user.getEmail()) // 토큰 주체
                .claim("id", user.getId()) //클레임 추가
                .signWith(this.secretKey)
                .compact();
    }

    public boolean validToken(String token) {
        try {
            Jwts.parser()
                    .verifyWith(this.secretKey)
                    .build()
                    .parseSignedClaims(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public String getSubject(String token){
        return getClaims(token).getSubject();
    }
    public Long getUserId(String token){
        return getClaims(token).get("id", Long.class);
    }
    private Claims getClaims(String token) {
        return Jwts.parser()
                .verifyWith(this.secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}

