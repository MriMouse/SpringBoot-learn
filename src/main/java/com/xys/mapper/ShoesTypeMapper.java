package com.xys.mapper;

import com.xys.pojo.ShoesType;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ShoesTypeMapper {

    /**
     * 查询所有鞋型
     *
     * @return 鞋型列表
     */
    @Select("select * from shoes_type")
    List<ShoesType> selectAll();

    /**
     * 根据主键查询鞋型
     *
     * @param typeId 鞋型ID
     * @return 鞋型信息
     */
    @Select("select * from shoes_type where type_id = #{typeId}")
    ShoesType selectByPrimaryKey(Integer typeId);

    /**
     * 插入鞋型
     *
     * @param shoesType 鞋型信息
     * @return 影响行数
     */
    @Insert("insert into shoes_type (type_name, type_remark, type_disabled) values (#{typeName}, #{typeRemark}, #{typeDisabled})")
    int insert(ShoesType shoesType);

    /**
     * 根据主键删除鞋型
     *
     * @param typeId 鞋型ID
     * @return 影响行数
     */
    @Delete("delete from shoes_type where type_id = #{typeId}")
    int deleteByPrimaryKey(Integer typeId);

    /**
     * 根据主键更新鞋型
     *
     * @param shoesType 鞋型信息
     * @return 影响行数
     */
    @Update("update shoes_type set type_name = #{typeName}, type_remark = #{typeRemark}, type_disabled = #{typeDisabled} where type_id = #{typeId}")
    int updateByPrimaryKey(ShoesType shoesType);

    /**
     * 修改禁用状态
     *
     * @param typeId 鞋型ID
     * @return 影响行数
     */
    @Update("update shoes_type set type_disabled = not type_disabled where type_id = #{typeId}")
    int updateDisabled(Integer typeId);
}
