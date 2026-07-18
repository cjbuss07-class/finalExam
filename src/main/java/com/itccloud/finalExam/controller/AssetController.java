package com.itccloud.finalExam.controller;

import com.itccloud.finalExam.model.Asset;
import com.itccloud.finalExam.service.AssetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/assets")
public class AssetController {

    @Autowired
    private AssetService assetService;

    // View all assets
    @GetMapping
    public String listAssets(Model model, 
                             @RequestParam(value = "success", required = false) Boolean success,
                             @RequestParam(value = "error", required = false) Boolean error) {
        model.addAttribute("assets", assetService.getAllAssets());
        model.addAttribute("employees", assetService.getAllEmployees());
        model.addAttribute("success", success);
        model.addAttribute("error", error);
        return "assets-list";
    }

    // Show form to add a new asset
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("asset", new Asset());
        model.addAttribute("employees", assetService.getAllEmployees());
        return "asset-form";
    }

    // Show form to edit an existing asset
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Integer id, Model model) {
        Asset asset = assetService.getAssetById(id);
        if (asset == null) {
            return "redirect:/assets?error=true";
        }
        model.addAttribute("asset", asset);
        model.addAttribute("employees", assetService.getAllEmployees());
        return "asset-form";
    }

    // Handle form submission (Insert or Update)
    @PostMapping("/save")
    public String saveAsset(@ModelAttribute("asset") Asset asset) {
        boolean isSaved = assetService.saveAsset(asset);
        if (isSaved) {
            return "redirect:/assets?success=true";
        } else {
            return "redirect:/assets?error=true";
        }
    }

    // Delete an asset
    @GetMapping("/delete/{id}")
    public String deleteAsset(@PathVariable("id") Integer id) {
        boolean isDeleted = assetService.deleteAsset(id);
        if (isDeleted) {
            return "redirect:/assets?success=true";
        } else {
            return "redirect:/assets?error=true";
        }
    }
}