package com.assetflow.assetflow.repository;

import com.assetflow.assetflow.entity.Asset;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AssetRepository extends JpaRepository<Asset, Long> {
    // "특정 유저(User ID)가 가진 자산 목록만 다 가져와!" 라는 명령어입니다.
    List<Asset> findAllByUserId(Long userId);
}