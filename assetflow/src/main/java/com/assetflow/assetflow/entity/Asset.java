package com.assetflow.assetflow.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "assets")
@Getter @Setter
@NoArgsConstructor
public class Asset {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 1. 누가 가진 자산인지 알아야겠죠? (User와 연결)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // 2. 종목명 (예: 삼성전자, BTC)
    @Column(nullable = false)
    private String name;

    // 3. 자산 종류 (STOCK, CRYPTO, CASH, BOND)
    // 예전에 만들어둔 Enum을 재활용합니다!
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AssetCategory category;

    // 4. 보유 수량 (주식은 10주, 코인은 0.5개일 수 있으니 소수점 지원)
    @Column(nullable = false)
    private Double quantity;

    // 5. 매수 평균가 (평단가)
    @Column(nullable = false)
    private Double avgPrice;
}