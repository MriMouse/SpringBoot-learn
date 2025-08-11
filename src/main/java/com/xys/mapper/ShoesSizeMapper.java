package com.xys.mapper;

import com.xys.pojo.ShoesSize;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ShoesSizeMapper {

    /**
     * 查询所有鞋码
     *
     * @return 鞋码列表
     */
    List<ShoesSize> selectAll();

    /**
     * 根据主键查询鞋码
     *
     * @param sizeId 鞋码ID
     * @return 鞋码信息
     */
    ShoesSize selectByPrimaryKey(Integer sizeId);

    /**
     * 插入鞋码
     *
     * @param shoesSize 鞋码信息
     * @return 影响行数
     */
    int insert(ShoesSize shoesSize);

    /**
     * 根据主键删除鞋码
     *
     * @param sizeId 鞋码ID
     * @return 影响行数
     */
    int deleteByPrimaryKey(Integer sizeId);

    /**
     * 根据主键更新鞋码
     *
     * @param shoesSize 鞋码信息
     * @return 影响行数
     */
    int updateByPrimaryKey(ShoesSize shoesSize);

    /**
     * 动态更新鞋码信息
     *
     * @param shoesSize 鞋码信息
     * @return 影响行数
     */
    int updateByPrimaryKeySelective(ShoesSize shoesSize);
}
