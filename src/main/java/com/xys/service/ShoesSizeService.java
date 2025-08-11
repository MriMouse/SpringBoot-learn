package com.xys.service;

import com.github.pagehelper.PageInfo;
import com.xys.pojo.ShoesSize;

import java.util.List;

public interface ShoesSizeService {

    /**
     * 获取所有鞋码
     *
     * @return 鞋码列表
     */
    List<ShoesSize> getAll();

    /**
     * 插入鞋码
     *
     * @param size       鞋码值
     * @param sizeRemark 鞋码备注
     * @return 操作结果
     */
    Boolean insertShoesSize(Integer size, String sizeRemark);

    /**
     * 删除鞋码
     *
     * @param sizeId 鞋码ID
     * @return 操作结果
     */
    Boolean deleteShoesSize(Integer sizeId);

    /**
     * 更新鞋码
     *
     * @param sizeId       鞋码ID
     * @param size         鞋码值
     * @param sizeRemark   鞋码备注
     * @param sizeDisabled 是否禁用
     * @return 操作结果
     */
    Boolean updateShoesSize(Integer sizeId, Integer size, String sizeRemark, Integer sizeDisabled);

    /**
     * 分页获取鞋码
     *
     * @param pageNum  页码
     * @param pageSize 每页大小
     * @return 分页结果
     */
    PageInfo<ShoesSize> getPage(Integer pageNum, Integer pageSize);

    /**
     * 根据ID获取鞋码
     *
     * @param sizeId 鞋码ID
     * @return 鞋码信息
     */
    ShoesSize getById(Integer sizeId);

    /**
     * 启用/禁用鞋码
     *
     * @param sizeId 鞋码ID
     * @return 操作结果
     */
    Boolean toggleStatus(Integer sizeId);
}
