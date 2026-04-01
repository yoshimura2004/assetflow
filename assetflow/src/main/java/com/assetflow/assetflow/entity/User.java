package com.assetflow.assetflow.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity // 1. 스프링에게 "이건 DB 테이블이야"라고 알려줍니다.
@Table(name = "users") // 2. 실제 DB에는 'users'라는 이름으로 테이블을 만듭니다.
@Getter @Setter // 3. Lombok이 데이터를 가져오고(Get) 넣는(Set) 코드를 자동 생성합니다.
@NoArgsConstructor // 4. 기본 생성자를 자동으로 만듭니다 (JPA 필수).
public class User {

    @Id // 5. PK(Primary Key, 주민등록번호 같은 고유 키)입니다.
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 6. 번호를 1, 2, 3... 자동으로 올립니다 (MySQL Auto Increment).
    private Long id;

    @Column(nullable = false, unique = true) // 7. 비어있으면 안 되고, 중복되면 안 됩니다.
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String name;

    // 가입일 (자동으로 현재 시간 저장)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Enumerated(EnumType.STRING) // DB에 숫자가 아닌 "KO", "JA" 글자로 저장하라는 뜻
    @Column(nullable = false)
    private Language language = Language.KO;
}