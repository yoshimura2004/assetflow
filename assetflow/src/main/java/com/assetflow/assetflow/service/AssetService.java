package com.assetflow.assetflow.service;

import com.assetflow.assetflow.dto.AddAssetRequestDto;
import com.assetflow.assetflow.entity.Asset;
import com.assetflow.assetflow.entity.User;
import com.assetflow.assetflow.repository.AssetRepository;
import com.assetflow.assetflow.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AssetService {

    private final AssetRepository assetRepository;
    private final UserRepository userRepository;

    // 1. 자산 추가하기
    @Transactional
    public void addAsset(String email, AddAssetRequestDto requestDto) {
        // 이메일로 유저 찾기 (로그인한 사람이 누구인지 확인)
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("사용자를 찾을 수 없습니다."));

        // 자산 엔티티 생성
        Asset asset = new Asset();
        asset.setUser(user); // 이 자산의 주인은 user입니다.
        asset.setName(requestDto.getName());
        asset.setCategory(requestDto.getCategory());
        asset.setQuantity(requestDto.getQuantity());
        asset.setAvgPrice(requestDto.getAvgPrice());

        // DB 저장
        assetRepository.save(asset);
    }

    // 2. 내 자산 목록 가져오기
    @Transactional(readOnly = true)
    public List<Asset> getMyAssets(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("사용자를 찾을 수 없습니다."));

        // 이 유저가 가진 모든 자산을 찾아옵니다.
        return assetRepository.findAllByUserId(user.getId());
    }
}