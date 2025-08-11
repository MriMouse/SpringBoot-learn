package com.xys.service;

import com.github.pagehelper.PageInfo;
import com.xys.pojo.Color;

import java.util.List;

public interface ColorService {

    /**
     * 获取所有颜色
     *
     * @return 颜色列表
     */
    List<Color> getAll();

    /**
     * 插入颜色
     *
     * @param colorName   颜色名称
     * @param colorValue  颜色值
     * @param colorRemark 颜色备注
     * @return 操作结果
     */
    Boolean insertColor(String colorName, String colorValue, String colorRemark);

    /**
     * 删除颜色
     *
     * @param colorId 颜色ID
     * @return 操作结果
     */
    Boolean deleteColor(Integer colorId);

    /**
     * 更新颜色
     *
     * @param colorId       颜色ID
     * @param colorName     颜色名称
     * @param colorValue    颜色值
     * @param colorRemark   颜色备注
     * @param colorDisabled 是否禁用
     * @return 操作结果
     */
    Boolean updateColor(Integer colorId, String colorName, String colorValue, String colorRemark, Boolean colorDisabled);

    /**
     * 分页获取颜色
     *
     * @param pageNum  页码
     * @param pageSize 每页大小
     * @return 分页结果
     */
    PageInfo<Color> getPage(Integer pageNum, Integer pageSize);

    /**
     * 根据ID获取颜色
     *
     * @param colorId 颜色ID
     * @return 颜色信息
     */
    Color getById(Integer colorId);

    /**
     * 启用/禁用颜色
     *
     * @param colorId 颜色ID
     * @return 操作结果
     */
    Boolean toggleStatus(Integer colorId);
}
