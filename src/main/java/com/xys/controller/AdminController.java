package com.xys.controller;

import com.xys.service.AdminService;
import com.xys.util.ResponseResult;
import io.swagger.annotations.Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Api(tags = "管理员相关接口")
@RequestMapping("/admin")
@RestController
public class AdminController {

    @Autowired
    private AdminService adminService;

    @RequestMapping("/login")
    public ResponseResult<Boolean> login(String username, String password) {
        Boolean result =  adminService.login(username, password);
        if (result) {
            return ResponseResult.success(ResponseResult.SUCCESS, "管理员登录成功", true);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "管理员登录失败");
        }
    }
}
