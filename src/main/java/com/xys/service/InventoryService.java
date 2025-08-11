package com.xys.service;

import com.xys.pojo.dto.ShoeInventoryDTO;

import java.util.List;

public interface InventoryService {

    /**
     * 根据鞋子ID获取库存信息
     *
     * @param shoeId 鞋子ID
     * @return 鞋子库存DTO
     */
    ShoeInventoryDTO getInventoryByShoeId(Integer shoeId);

    /**
     * 获取所有鞋子的库存信息
     *
     * @return 所有鞋子库存DTO列表
     */
    List<ShoeInventoryDTO> getAllShoesInventory();

    /**
     * 根据鞋子ID和尺码ID查询具体库存数量
     *
     * @param shoeId 鞋子ID
     * @param sizeId 尺码ID
     * @return 库存数量
     */
    Integer getInventoryNumber(Integer shoeId, Integer sizeId);

    /**
     * 更新库存数量
     *
     * @param shoeId          鞋子ID
     * @param sizeId          尺码ID
     * @param inventoryNumber 新的库存数量
     * @return 操作结果
     */
    Boolean updateInventoryNumber(Integer shoeId, Integer sizeId, Integer inventoryNumber);

    /**
     * 减少库存数量（用于购买）
     *
     * @param shoeId   鞋子ID
     * @param sizeId   尺码ID
     * @param quantity 减少的数量
     * @return 操作结果
     */
    Boolean decreaseInventory(Integer shoeId, Integer sizeId, Integer quantity);

    /**
     * 增加库存数量（用于补货）
     *
     * @param shoeId   鞋子ID
     * @param sizeId   尺码ID
     * @param quantity 增加的数量
     * @return 操作结果
     */
    Boolean increaseInventory(Integer shoeId, Integer sizeId, Integer quantity);

    /**
     * 检查库存是否充足
     *
     * @param shoeId   鞋子ID
     * @param sizeId   尺码ID
     * @param quantity 需要的数量
     * @return 是否充足
     */
    Boolean checkInventorySufficient(Integer shoeId, Integer sizeId, Integer quantity);

    /**
     * 添加新的库存记录
     *
     * @param shoeId          鞋子ID
     * @param sizeId          尺码ID
     * @param inventoryNumber 初始库存数量
     * @return 操作结果
     */
    Boolean addNewInventory(Integer shoeId, Integer sizeId, Integer inventoryNumber);
}
