package com.xys.pojo;

public class Inventory {
    private Integer shoeId;
    private Integer sizeId;
    private Integer inventoryNumber;

    // 关联对象
    private Shoe shoe;
    private ShoesSize shoesSize;

    public Integer getShoeId() {
        return shoeId;
    }

    public void setShoeId(Integer shoeId) {
        this.shoeId = shoeId;
    }

    public Integer getSizeId() {
        return sizeId;
    }

    public void setSizeId(Integer sizeId) {
        this.sizeId = sizeId;
    }

    public Integer getInventoryNumber() {
        return inventoryNumber;
    }

    public void setInventoryNumber(Integer inventoryNumber) {
        this.inventoryNumber = inventoryNumber;
    }

    public Shoe getShoe() {
        return shoe;
    }

    public void setShoe(Shoe shoe) {
        this.shoe = shoe;
    }

    public ShoesSize getShoesSize() {
        return shoesSize;
    }

    public void setShoesSize(ShoesSize shoesSize) {
        this.shoesSize = shoesSize;
    }
}
