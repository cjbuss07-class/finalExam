package com.itccloud.finalExam.model;

public class Asset {
    private Integer asset_id;
    private String asset_name;
    private String serial_number;
    private String status;
    private Integer employee_id; // Maps directly to the FK column

    // Getters and Setters
    public Integer getAsset_id() { return asset_id; }
    public void setAsset_id(Integer asset_id) { this.asset_id = asset_id; }

    public String getAsset_name() { return asset_name; }
    public void setAsset_name(String asset_name) { this.asset_name = asset_name; }

    public String getSerial_number() { return serial_number; }
    public void setSerial_number(String serial_number) { this.serial_number = serial_number; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Integer getEmployee_id() { return employee_id; }
    public void setEmployee_id(Integer employee_id) { this.employee_id = employee_id; }
}