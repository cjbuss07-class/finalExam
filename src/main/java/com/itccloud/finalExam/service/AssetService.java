package com.itccloud.finalExam.service;

import com.itccloud.finalExam.model.Asset;
import com.itccloud.finalExam.model.Employee;
import com.itccloud.finalExam.mapper.AssetMapper;
import com.itccloud.finalExam.mapper.EmployeeMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AssetService {

    @Autowired
    private AssetMapper assetMapper;

    @Autowired
    private EmployeeMapper employeeMapper;

    // Asset Operations
    public List<Asset> getAllAssets() {
        return assetMapper.getAllAssets();
    }

    public Asset getAssetById(Integer asset_id) {
        return assetMapper.getAssetById(asset_id);
    }

    public boolean saveAsset(Asset asset) {
        try {
            if (asset.getAsset_id() == null) {
                assetMapper.insertAsset(asset);
            } else {
                assetMapper.updateAsset(asset);
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteAsset(Integer asset_id) {
        try {
            assetMapper.deleteAsset(asset_id);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Employee Operations (for listing or assigning assets)
    public List<Employee> getAllEmployees() {
        return employeeMapper.getAllEmployees();
    }
}