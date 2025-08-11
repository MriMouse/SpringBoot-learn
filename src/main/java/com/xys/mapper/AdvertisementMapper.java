package com.xys.mapper;

import com.xys.pojo.Advertisement;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface AdvertisementMapper {
    @Select("select * from advertisement")
    List<Advertisement> getAll();

    @Insert("insert into advertisement(company_name, fee, period_date, url, img) values(#{advertisement.companyName}, #{advertisement.fee}, #{advertisement.periodDate}, #{advertisement.url}, #{advertisement.img})")
    int insertLink(@Param("advertisement") Advertisement advertisement);

    @Update("update advertisement set company_name = #{advertisement.companyName}, fee = #{advertisement.fee}, period_date = #{advertisement.periodDate}, url = #{advertisement.url}, img = #{advertisement.img} where id = #{advertisement.id}")
    int updateLink(@Param("advertisement") Advertisement advertisement);

    @Delete("delete from advertisement where company_name = #{companyName}")
    int deleteLink(String companyName);
}
