package com.assetflow.assetflow.service;

import com.assetflow.assetflow.dto.LoginRequestDto;
import com.assetflow.assetflow.dto.SignupRequestDto;
import com.assetflow.assetflow.entity.User;
import com.assetflow.assetflow.jwt.TokenProvider;
import com.assetflow.assetflow.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenProvider tokenProvider; // [추가] 토큰 발행기 가져오기

    // 회원가입 (기존과 동일)
    public void signup(SignupRequestDto requestDto) {
        if (userRepository.existsByEmail(requestDto.getEmail())) {
            throw new IllegalArgumentException("이미 존재하는 이메일입니다.");
        }
        String encodedPassword = passwordEncoder.encode(requestDto.getPassword());
        User user = new User();
        user.setEmail(requestDto.getEmail());
        user.setPassword(encodedPassword);
        user.setName(requestDto.getName());
        userRepository.save(user);
    }

    // [신규] 로그인 메서드
    public String login(LoginRequestDto requestDto) {
        // 1. 이메일로 사용자 찾기 (없으면 에러)
        User user = userRepository.findByEmail(requestDto.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("가입되지 않은 이메일입니다."));

        // 2. 비밀번호 확인 (입력한 비번 vs DB의 암호화된 비번 비교)
        // matches(입력비번, 암호화된비번) 순서입니다.
        if (!passwordEncoder.matches(requestDto.getPassword(), user.getPassword())) {
            throw new IllegalArgumentException("비밀번호가 일치하지 않습니다.");
        }

        // 3. 인증 성공! 토큰 발행
        return tokenProvider.createToken(user.getEmail());
    }
}