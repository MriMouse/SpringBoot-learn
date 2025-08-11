package com.xys.service;

import com.github.pagehelper.PageInfo;
import com.xys.pojo.Shoe;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface ShoeService {

    /**
     * 获取所有鞋子
     *
     * @return 鞋子列表
     */
    List<Shoe> getAll();

    /**
     * 插入鞋子
     *
     * @param typeId        类型ID
     * @param brandId       品牌ID
     * @param colorId       颜色ID
     * @param serialNumber  序列号
     * @param name          名称
     * @param price         价格
     * @param discountPrice 折扣价
     * @param launchDate    上市日期
     * @param origin        产地
     * @param description   描述
     * @param salesVolume   销量
     * @param points        积分
     * @param imageUrls     图片URL列表
     * @return 操作结果
     */
    Boolean insertShoe(Integer typeId, Integer brandId, Integer colorId, String serialNumber,
                       String name, BigDecimal price, BigDecimal discountPrice, LocalDate launchDate,
                       String origin, String description, Integer salesVolume, Integer points, List<String> imageUrls);

    /**
     * 删除鞋子
     *
     * @param shoeId 鞋子ID
     * @return 操作结果
     */
    Boolean deleteShoe(Integer shoeId);

    /**
     * 更新鞋子
     *
     * @param shoeId        鞋子ID
     * @param typeId        类型ID
     * @param brandId       品牌ID
     * @param colorId       颜色ID
     * @param serialNumber  序列号
     * @param name          名称
     * @param price         价格
     * @param discountPrice 折扣价
     * @param launchDate    上市日期
     * @param origin        产地
     * @param description   描述
     * @param salesVolume   销量
     * @param points        积分
     * @param shoeDisabled  是否禁用
     * @param imageUrls     图片URL列表
     * @return 操作结果
     */
    Boolean updateShoe(Integer shoeId, Integer typeId, Integer brandId, Integer colorId,
                       String serialNumber, String name, BigDecimal price, BigDecimal discountPrice,
                       LocalDate launchDate, String origin, String description,
                       Integer salesVolume, Integer points, Boolean shoeDisabled, List<String> imageUrls);

    /**
     * 分页获取鞋子
     *
     * @param pageNum  页码
     * @param pageSize 每页大小
     * @return 分页结果
     */
    PageInfo<Shoe> getPage(Integer pageNum, Integer pageSize);

    /**
     * 根据ID获取鞋子
     *
     * @param shoeId 鞋子ID
     * @return 鞋子信息
     */
    Shoe getById(Integer shoeId);

    /**
     * 启用/禁用鞋子
     *
     * @param shoeId 鞋子ID
     * @return 操作结果
     */
    Boolean toggleStatus(Integer shoeId);

    /**
     * 根据品牌ID获取鞋子
     *
     * @param brandId 品牌ID
     * @return 鞋子列表
     */
    List<Shoe> getByBrandId(Integer brandId);

    /**
     * 根据类型ID获取鞋子
     *
     * @param typeId 类型ID
     * @return 鞋子列表
     */
    List<Shoe> getByTypeId(Integer typeId);

    /**
     * 根据颜色ID获取鞋子
     *
     * @param colorId 颜色ID
     * @return 鞋子列表
     */
    List<Shoe> getByColorId(Integer colorId);
}
