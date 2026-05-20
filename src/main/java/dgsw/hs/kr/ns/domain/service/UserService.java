package dgsw.hs.kr.ns.domain.service;

import dgsw.hs.kr.ns.domain.dto.request.SignUpRequest;
import dgsw.hs.kr.ns.domain.entity.User;
import dgsw.hs.kr.ns.domain.entity.enums.UserRole;
import dgsw.hs.kr.ns.domain.repository.UserJpaRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserJpaRepo userJpaRepo;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public void signUp(SignUpRequest request) {
        if (userJpaRepo.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("이미 사용 중인 이메일입니다.");
        }

        User user = User.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .name(request.getName())
                .role(UserRole.ROLE_USER)
                .build();

        userJpaRepo.save(user);
    }

    public User findByEmail(String email) {
        return userJpaRepo.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 유저입니다."));
    }
}
