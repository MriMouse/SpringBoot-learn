package com.xys.service;

import com.github.pagehelper.PageInfo;
import com.xys.pojo.User;

import java.util.List;

public interface UserService {
    List<User> getAllUers();

    boolean changeBanStatus(String username);

    PageInfo<User> getPageList(int pageNum, int pageSize);
}
