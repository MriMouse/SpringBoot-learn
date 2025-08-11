package com.xys.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.xys.mapper.UserMapper;
import com.xys.pojo.User;
import com.xys.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserMapper userMapper;

    @Override
    public List<User> getAllUers() {
        return userMapper.getAllUsers();
    }

    @Override
    public boolean changeBanStatus(String username) {
        int numOfChanged = userMapper.changeBanStatus(username);
        if (numOfChanged > 0) {
            return true;
        }
        return false;
    }

    @Override
    public PageInfo<User> getPageList(int pageNum, int pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<User> users = userMapper.getPageList();
        return new PageInfo<>(users);
    }
}
