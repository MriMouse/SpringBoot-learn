package com.xys.pojo;

public class Color {
    private int colorId;
    private String colorName;
    private String colorValue;  // 新增色值字段
    private Boolean colorDisabled;
    private String colorRemark;

    public int getColorId() {
        return colorId;
    }

    public void setColorId(int colorId) {
        this.colorId = colorId;
    }

    public String getColorName() {
        return colorName;
    }

    public void setColorName(String colorName) {
        this.colorName = colorName;
    }

    public String getColorValue() {
        return colorValue;
    }

    public void setColorValue(String colorValue) {
        this.colorValue = colorValue;
    }

    public Boolean getColorDisabled() {
        return colorDisabled;
    }

    public void setColorDisabled(Boolean colorDisabled) {
        this.colorDisabled = colorDisabled;
    }

    public String getColorRemark() {
        return colorRemark;
    }

    public void setColorRemark(String colorRemark) {
        this.colorRemark = colorRemark;
    }
}
