package com.assetflow.assetflow.controller;

import com.assetflow.assetflow.dto.LoginRequestDto; // [추가]
import com.assetflow.assetflow.dto.SignupRequestDto;
import com.assetflow.assetflow.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    // 회원가입 (기존 코드 유지)
    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody SignupRequestDto requestDto) {
        userService.signup(requestDto);
        return ResponseEntity.ok("회원가입이 성공적으로 완료되었습니다!");
    }

    // [신규] 로그인 요청 받는 곳
    // 주소: POST http://localhost:8080/api/auth/login
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequestDto requestDto) {
        // 1. 서비스에게 로그인 시도 (이메일/비번 확인)
        String token = userService.login(requestDto);

        // 2. 성공하면 '토큰(입장권)'을 반환
        return ResponseEntity.ok(token);
    }
}