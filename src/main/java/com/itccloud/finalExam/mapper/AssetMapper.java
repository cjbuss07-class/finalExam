package com.itccloud.finalExam.mapper;

import com.itccloud.finalExam.model.Asset;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface AssetMapper {
    List<Asset> getAllAssets();
    Asset getAssetById(Integer asset_id);
    void insertAsset(Asset asset);
    void updateAsset(Asset asset);
    void deleteAsset(Integer asset_id);
}