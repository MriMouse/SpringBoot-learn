package com.xys.service;

import com.xys.util.ResponseResult;

public interface AdminService {
    /**
     * 管理员登录
     *
     * @param username 管理员用户名
     * @param password 管理员密码
     * @return 登录结果
     */
    Boolean login(String username, String password);
}
