package com.assetflow.assetflow.controller;

import com.assetflow.assetflow.dto.AddAssetRequestDto;
import com.assetflow.assetflow.entity.Asset;
import com.assetflow.assetflow.service.AssetService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assets")
@RequiredArgsConstructor
public class AssetController {

    private final AssetService assetService;

    // 1. 자산 추가 (POST /api/assets)
    @PostMapping
    public ResponseEntity<String> addAsset(
            @RequestBody AddAssetRequestDto requestDto,
            @AuthenticationPrincipal UserDetails userDetails // [마법] 토큰에서 이메일을 자동으로 꺼내줍니다!
    ) {
        // userDetails.getUsername() 이 바로 "이메일"입니다.
        assetService.addAsset(userDetails.getUsername(), requestDto);
        return ResponseEntity.ok("자산이 추가되었습니다.");
    }

    // 2. 내 자산 목록 조회 (GET /api/assets)
    @GetMapping
    public ResponseEntity<List<Asset>> getMyAssets(
            @AuthenticationPrincipal UserDetails userDetails
    ) {
        List<Asset> assets = assetService.getMyAssets(userDetails.getUsername());
        return ResponseEntity.ok(assets);
    }
}