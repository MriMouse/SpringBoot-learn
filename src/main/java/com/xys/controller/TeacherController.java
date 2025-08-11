package com.xys.controller;

import com.xys.pojo.Teacher;
import com.xys.service.TeacherService;
import com.xys.util.ResponseResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
//import com.xys.util.ResponseResult;

import java.util.List;

@RestController
@RequestMapping("/teachers")
public class TeacherController {
    @Autowired
    private TeacherService teacherService;

    @RequestMapping("/getAllTeachers")
    public ResponseResult<List<Teacher>> getAllTeachers() {
        List<Teacher> teachers = teacherService.getTeachers();
        if (teachers != null) {
            return ResponseResult.success(ResponseResult.SUCCESS, "获取教师信息成功", teachers);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "获取教师信息失败");
        }
    }
}
