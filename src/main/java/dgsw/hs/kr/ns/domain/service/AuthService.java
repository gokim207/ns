package dgsw.hs.kr.ns.domain.service;

import dgsw.hs.kr.ns.domain.dto.request.LoginRequest;
import dgsw.hs.kr.ns.domain.dto.response.TokenResponse;
import dgsw.hs.kr.ns.domain.entity.User;
import dgsw.hs.kr.ns.domain.repository.UserJpaRepo;
import dgsw.hs.kr.ns.global.jwt.TokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserJpaRepo userJpaRepo;
    private final PasswordEncoder passwordEncoder;
    private final TokenProvider tokenProvider;

    public TokenResponse login(LoginRequest request) {
        User user = userJpaRepo.findByEmail(request.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("이메일 또는 비밀번호가 올바르지 않습니다."));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("이메일 또는 비밀번호가 올바르지 않습니다.");
        }

        String accessToken = tokenProvider.generateToken(user, Duration.ofMinutes(30));
        String refreshToken = tokenProvider.generateToken(user, Duration.ofDays(7));

        return TokenResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }
}