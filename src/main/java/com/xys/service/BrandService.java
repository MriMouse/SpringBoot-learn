package com.xys.service;

import com.github.pagehelper.PageInfo;
import com.xys.pojo.Brand;

import java.util.List;

public interface BrandService {

    /**
     * 获取所有品牌
     *
     * @return 品牌列表
     */
    List<Brand> getAll();

    /**
     * 插入品牌
     *
     * @param brandName   品牌名称
     * @param brandRemark 品牌备注
     * @return 操作结果
     */
    Boolean insertBrand(String brandName, String brandRemark);

    /**
     * 删除品牌
     *
     * @param brandId 品牌ID
     * @return 操作结果
     */
    Boolean deleteBrand(Integer brandId);

    /**
     * 更新品牌
     *
     * @param brandId       品牌ID
     * @param brandName     品牌名称
     * @param brandRemark   品牌备注
     * @param brandDisabled 是否禁用
     * @return 操作结果
     */
    Boolean updateBrand(Integer brandId, String brandName, String brandRemark, Boolean brandDisabled);

    /**
     * 分页获取品牌
     *
     * @param pageNum  页码
     * @param pageSize 每页大小
     * @return 分页结果
     */
    PageInfo<Brand> getPage(Integer pageNum, Integer pageSize);

    /**
     * 根据ID获取品牌
     *
     * @param brandId 品牌ID
     * @return 品牌信息
     */
    Brand getById(Integer brandId);

    /**
     * 启用/禁用品牌
     *
     * @param brandId  品牌ID
     * @param disabled 是否禁用
     * @return 操作结果
     */
    Boolean toggleStatus(Integer brandId);
}
