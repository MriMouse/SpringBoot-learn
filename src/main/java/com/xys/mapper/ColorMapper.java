package com.xys.mapper;

import com.xys.pojo.Color;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ColorMapper {

    /**
     * 查询所有颜色
     *
     * @return 颜色列表
     */
    List<Color> selectAll();

    /**
     * 根据主键查询颜色
     *
     * @param colorId 颜色ID
     * @return 颜色信息
     */
    Color selectByPrimaryKey(Integer colorId);

    /**
     * 插入颜色
     *
     * @param color 颜色信息
     * @return 影响行数
     */
    int insert(Color color);

    /**
     * 根据主键删除颜色
     *
     * @param colorId 颜色ID
     * @return 影响行数
     */
    int deleteByPrimaryKey(Integer colorId);

    /**
     * 根据主键更新颜色
     *
     * @param color 颜色信息
     * @return 影响行数
     */
    int updateByPrimaryKey(Color color);

    /**
     * 动态更新颜色信息
     *
     * @param color 颜色信息
     * @return 影响行数
     */
    int updateByPrimaryKeySelective(Color color);
}
