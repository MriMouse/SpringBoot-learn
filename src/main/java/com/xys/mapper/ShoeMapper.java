package com.xys.mapper;

import com.xys.pojo.Shoe;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ShoeMapper {

    /**
     * 查询所有鞋子（联合查询品牌、类型、颜色）
     *
     * @return 鞋子列表
     */
    List<Shoe> selectAll();

    /**
     * 根据主键查询鞋子（联合查询品牌、类型、颜色）
     *
     * @param shoeId 鞋子ID
     * @return 鞋子信息
     */
    Shoe selectByPrimaryKey(Integer shoeId);

    /**
     * 插入鞋子
     *
     * @param shoe 鞋子信息
     * @return 影响行数
     */
    int insert(Shoe shoe);

    /**
     * 根据主键删除鞋子
     *
     * @param shoeId 鞋子ID
     * @return 影响行数
     */
    int deleteByPrimaryKey(Integer shoeId);

    /**
     * 根据主键更新鞋子
     *
     * @param shoe 鞋子信息
     * @return 影响行数
     */
    int updateByPrimaryKey(Shoe shoe);

    /**
     * 修改禁用状态
     *
     * @param shoeId 鞋子ID
     * @return 影响行数
     */
    int updateDisabled(Integer shoeId);

    /**
     * 根据品牌ID查询鞋子（联合查询品牌、类型、颜色）
     *
     * @param brandId 品牌ID
     * @return 鞋子列表
     */
    List<Shoe> selectByBrandId(Integer brandId);

    /**
     * 根据类型ID查询鞋子（联合查询品牌、类型、颜色）
     *
     * @param typeId 类型ID
     * @return 鞋子列表
     */
    List<Shoe> selectByTypeId(Integer typeId);

    /**
     * 根据颜色ID查询鞋子（联合查询品牌、类型、颜色）
     *
     * @param colorId 颜色ID
     * @return 鞋子列表
     */
    List<Shoe> selectByColorId(Integer colorId);
}
