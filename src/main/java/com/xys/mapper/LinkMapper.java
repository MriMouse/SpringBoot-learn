package com.xys.mapper;

import com.xys.pojo.link;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface LinkMapper {
    @Select("select * from link")
    List<link> getAll();

    @Insert("insert into link(name, url, img, remark) values(#{link.name}, #{link.url}, #{link.img}, #{link.remark})")
    int insertLink(@Param("link") link link);

    @Update("update link set name = #{link.name}, url = #{link.url}, img = #{link.img}, remark = #{link.remark} where id = #{link.id}")
    int updateLink(@Param("link") link link);

    @Delete("delete from link where name = #{name}")
    int deleteLink(String name);


}