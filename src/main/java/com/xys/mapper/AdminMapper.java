package com.xys.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface AdminMapper {

    @Select("SELECT COUNT(*) FROM admins WHERE username = #{username} AND password = #{password}")
    int isAdmin(@Param("username") String username, @Param("password") String password);
}
