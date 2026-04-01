package com.assetflow.assetflow.dto;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class SignupRequestDto {

    private String email;
    private String password;
    private String name;

    // 언어 설정은 나중에 프론트엔드에서 선택하게 할 수 있습니다.
    // 지금은 값을 안 보내면 자동으로 KO가 되므로 필수는 아닙니다.
}
