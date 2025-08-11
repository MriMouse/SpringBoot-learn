package com.xys.mapper;

import com.xys.pojo.Brand;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface BrandMapper {

    /**
     * 查询所有品牌
     *
     * @return 品牌列表
     */
    @Select("select * from brand")
    List<Brand> selectAll();

    /**
     * 根据主键查询品牌
     *
     * @param brandId 品牌ID
     * @return 品牌信息
     */
    @Select("select * from brand where brand_id = #{brandId}")
    Brand selectByPrimaryKey(Integer brandId);

    /**
     * 插入品牌
     *
     * @param brand 品牌信息
     * @return 影响行数
     */
    @Insert("insert into brand (brand_name, brand_remark, brand_disabled) values (#{brandName}, #{brandRemark}, #{brandDisabled})")
    int insert(Brand brand);

    /**
     * 根据主键删除品牌
     *
     * @param brandId 品牌ID
     * @return 影响行数
     */
    @Delete("delete from brand where brand_id = #{brandId}")
    int deleteByPrimaryKey(Integer brandId);

    /**
     * 根据主键更新品牌
     *
     * @param brand 品牌信息
     * @return 影响行数
     */
    @Update("update brand set brand_name = #{brandName}, brand_remark = #{brandRemark}, brand_disabled = #{brandDisabled} where brand_id = #{brandId}")
    int updateByPrimaryKey(Brand brand);

    /**
     * 修改禁用状态
     *
     * @param brandId 品牌ID
     * @return 影响行数
     */
    @Update("update brand set brand_disabled = not brand_disabled where brand_id = #{brandId}")
    int updateDisabled(Integer brandId);
}
