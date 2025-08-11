package com.xys.service.impl;

import com.xys.mapper.AdminMapper;
import com.xys.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private AdminMapper adminMapper;

    @Override
    public Boolean login(String username, String password) {
        int result = adminMapper.isAdmin(username, password);
        if (result == 1) {
            return true;
        } else {
            return false;
        }
    }

}
