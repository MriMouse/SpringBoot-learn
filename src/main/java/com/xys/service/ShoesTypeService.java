package com.xys.service;

import com.github.pagehelper.PageInfo;
import com.xys.pojo.ShoesType;

import java.util.List;

public interface ShoesTypeService {

    /**
     * 获取所有鞋型
     *
     * @return 鞋型列表
     */
    List<ShoesType> getAll();

    /**
     * 插入鞋型
     *
     * @param shoesTypeName   鞋型名称
     * @param shoesTypeRemark 鞋型备注
     * @return 操作结果
     */
    Boolean insertShoesType(String shoesTypeName, String shoesTypeRemark);

    /**
     * 删除鞋型
     *
     * @param shoesTypeId 鞋型ID
     * @return 操作结果
     */
    Boolean deleteShoesType(Integer shoesTypeId);

    /**
     * 更新鞋型
     *
     * @param shoesTypeId       鞋型ID
     * @param shoesTypeName     鞋型名称
     * @param shoesTypeRemark   鞋型备注
     * @param shoesTypeDisabled 是否禁用
     * @return 操作结果
     */
    Boolean updateShoesType(Integer shoesTypeId, String shoesTypeName, String shoesTypeRemark, Boolean shoesTypeDisabled);

    /**
     * 分页获取鞋型
     *
     * @param pageNum  页码
     * @param pageSize 每页大小
     * @return 分页结果
     */
    PageInfo<ShoesType> getPage(Integer pageNum, Integer pageSize);

    /**
     * 根据ID获取鞋型
     *
     * @param shoesTypeId 鞋型ID
     * @return 鞋型信息
     */
    ShoesType getById(Integer shoesTypeId);

    /**
     * 启用/禁用鞋型
     *
     * @param shoesTypeId 鞋型ID
     * @return 操作结果
     */
    Boolean toggleStatus(Integer shoesTypeId);
}
