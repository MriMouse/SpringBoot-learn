package com.xys.pojo.dto;

import java.util.List;

/**
 * 鞋子库存信息DTO
 */
public class ShoeInventoryDTO {
    private Integer shoeId;
    private String shoeName;
    private String serialNumber;
    private List<SizeInventoryDTO> sizeInventories;

    public ShoeInventoryDTO() {
    }

    public ShoeInventoryDTO(Integer shoeId, String shoeName, String serialNumber, List<SizeInventoryDTO> sizeInventories) {
        this.shoeId = shoeId;
        this.shoeName = shoeName;
        this.serialNumber = serialNumber;
        this.sizeInventories = sizeInventories;
    }

    public Integer getShoeId() {
        return shoeId;
    }

    public void setShoeId(Integer shoeId) {
        this.shoeId = shoeId;
    }

    public String getShoeName() {
        return shoeName;
    }

    public void setShoeName(String shoeName) {
        this.shoeName = shoeName;
    }

    public String getSerialNumber() {
        return serialNumber;
    }

    public void setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    public List<SizeInventoryDTO> getSizeInventories() {
        return sizeInventories;
    }

    public void setSizeInventories(List<SizeInventoryDTO> sizeInventories) {
        this.sizeInventories = sizeInventories;
    }

    /**
     * 单个尺码的库存信息
     */
    public static class SizeInventoryDTO {
        private Integer sizeId;
        private Integer size;
        private Integer inventoryNumber;

        public SizeInventoryDTO() {
        }

        public SizeInventoryDTO(Integer sizeId, Integer size, Integer inventoryNumber) {
            this.sizeId = sizeId;
            this.size = size;
            this.inventoryNumber = inventoryNumber;
        }

        public Integer getSizeId() {
            return sizeId;
        }

        public void setSizeId(Integer sizeId) {
            this.sizeId = sizeId;
        }

        public Integer getSize() {
            return size;
        }

        public void setSize(Integer size) {
            this.size = size;
        }

        public Integer getInventoryNumber() {
            return inventoryNumber;
        }

        public void setInventoryNumber(Integer inventoryNumber) {
            this.inventoryNumber = inventoryNumber;
        }
    }
}
