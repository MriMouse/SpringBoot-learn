package com.xys.mapper;

import com.xys.pojo.Inventory;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface InventoryMapper {

    /**
     * 根据鞋子ID查询库存信息
     *
     * @param shoeId 鞋子ID
     * @return 库存列表
     */
    List<Inventory> selectByShoeId(@Param("shoeId") Integer shoeId);

    /**
     * 查询所有库存信息（带关联查询）
     *
     * @return 库存列表
     */
    List<Inventory> selectAllWithDetails();

    /**
     * 根据鞋子ID和尺码ID查询具体库存
     *
     * @param shoeId 鞋子ID
     * @param sizeId 尺码ID
     * @return 库存信息
     */
    Inventory selectByShoeIdAndSizeId(@Param("shoeId") Integer shoeId, @Param("sizeId") Integer sizeId);

    /**
     * 更新库存数量
     *
     * @param inventory 库存信息
     * @return 影响行数
     */
    int updateInventoryNumber(Inventory inventory);

    /**
     * 插入库存记录
     *
     * @param inventory 库存信息
     * @return 影响行数
     */
    int insert(Inventory inventory);

    /**
     * 删除库存记录
     *
     * @param shoeId 鞋子ID
     * @param sizeId 尺码ID
     * @return 影响行数
     */
    int deleteByShoeIdAndSizeId(@Param("shoeId") Integer shoeId, @Param("sizeId") Integer sizeId);
}
