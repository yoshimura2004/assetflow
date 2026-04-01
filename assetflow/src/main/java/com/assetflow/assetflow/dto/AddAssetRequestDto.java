package com.assetflow.assetflow.dto;

import com.assetflow.assetflow.entity.AssetCategory;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class AddAssetRequestDto {
    private String name;
    private AssetCategory category; // 프론트에서 "STOCK"이라고 보내면 자동으로 변환됩니다.
    private Double quantity;
    private Double avgPrice;
}