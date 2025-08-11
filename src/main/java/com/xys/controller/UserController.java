package com.xys.controller;

import com.github.pagehelper.PageInfo;
import com.xys.pojo.User;
import com.xys.service.UserService;
import com.xys.util.ResponseResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Api(tags = "用户相关接口")
@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;

    @ApiOperation("查询用户列表")
    @PostMapping("/getAllUsers")
    public ResponseResult<List<User>> getAllUsers() {
        List<User> users = userService.getAllUers();
        if (users != null) {
            return ResponseResult.success(ResponseResult.SUCCESS, "获取用户信息成功", users);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "获取用户信息失败");
        }
    }

    @ApiOperation("修改用户状态(Username)")
    @PostMapping("/changeBanStatus")
    public ResponseResult<Boolean> changeBanStatus(String Username) {
        boolean result = userService.changeBanStatus(Username);
        if (result) {
            return ResponseResult.success(ResponseResult.SUCCESS, "用户封禁状态修改成功", true);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "用户封禁状态修改失败");
        }
    }

    @ApiOperation("分页查询用户")
    @PostMapping("/pageList")
    public ResponseResult<PageInfo<User>> pageList(@RequestParam(defaultValue = "1") int pageNum, @RequestParam(defaultValue = "5") int pageSize) {
        PageInfo<User> result = userService.getPageList(pageNum, pageSize);
        if (result.getList().size() > 0) {
            return ResponseResult.success(ResponseResult.SUCCESS, "查询成功", result);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "查询为0");
        }
    }
}
