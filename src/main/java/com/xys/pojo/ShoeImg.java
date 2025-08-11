package com.xys.pojo;

/**
 * 鞋子图片实体类
 */
public class ShoeImg {
    private Integer imgId;
    private Integer shoeId;
    private String imagePath;

    public ShoeImg() {
    }

    public ShoeImg(Integer shoeId, String imagePath) {
        this.shoeId = shoeId;
        this.imagePath = imagePath;
    }

    public Integer getImgId() {
        return imgId;
    }

    public void setImgId(Integer imgId) {
        this.imgId = imgId;
    }

    public Integer getShoeId() {
        return shoeId;
    }

    public void setShoeId(Integer shoeId) {
        this.shoeId = shoeId;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    @Override
    public String toString() {
        return "ShoeImg{" +
                "imgId=" + imgId +
                ", shoeId=" + shoeId +
                ", imagePath='" + imagePath + '\'' +
                '}';
    }
}
