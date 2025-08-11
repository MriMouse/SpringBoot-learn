package com.xys.mapper;

import com.xys.pojo.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface UserMapper {
    @Select("SELECT * FROM USER")
    List<User> getAllUsers();

    @Update("UPDATE USER SET BANNED = 1 - BANNED WHERE USERNAME = #{username}")
    int changeBanStatus(@Param("username") String username);

    @Select("select * from user")
    List<User> getPageList();
}
