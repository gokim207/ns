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

    public TokenResponse reissue(String refreshToken) {
        if (!tokenProvider.validToken(refreshToken)) {
            throw new IllegalArgumentException("유효하지 않은 리프레시 토큰입니다.");
        }

        String email = tokenProvider.getSubject(refreshToken);
        User user = userJpaRepo.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 유저입니다."));

        String newAccessToken = tokenProvider.generateToken(user, Duration.ofMinutes(30));
        String newRefreshToken = tokenProvider.generateToken(user, Duration.ofDays(7));

        return TokenResponse.builder()
                .accessToken(newAccessToken)
                .refreshToken(newRefreshToken)
                .build();
    }
}