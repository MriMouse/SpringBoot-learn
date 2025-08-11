package com.xys.pojo;

public class Brand {
    private Integer brandId;
    private String brandName;
    private String brandRemark;
    private Boolean brandDisabled;

    public Integer getBrandId() {
        return brandId;
    }

    public void setBrandId(Integer brandId) {
        this.brandId = brandId;
    }

    public String getBrandName() {
        return brandName;
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName;
    }

    public String getBrandRemark() {
        return brandRemark;
    }

    public void setBrandRemark(String brandRemark) {
        this.brandRemark = brandRemark;
    }

    public Boolean getBrandDisabled() {
        return brandDisabled;
    }

    public void setBrandDisabled(Boolean brandDisabled) {
        this.brandDisabled = brandDisabled;
    }
}
