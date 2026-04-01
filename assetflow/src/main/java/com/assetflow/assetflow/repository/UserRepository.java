package com.assetflow.assetflow.repository;

import com.assetflow.assetflow.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

// JpaRepository<User, Long> : User 엔티티를 관리하고, PK는 Long 타입이다.
public interface UserRepository extends JpaRepository<User, Long> {

    // "이메일로 회원 찾기" 기능을 스프링이 자동으로 만들어줍니다.
    // 결과가 없을 수도 있으니 Optional로 감쌉니다.
    Optional<User> findByEmail(String email);

    // "이메일이 이미 존재하는지 확인"하는 기능 (중복 가입 방지용)
    boolean existsByEmail(String email);
}