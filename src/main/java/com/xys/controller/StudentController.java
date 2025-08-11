package com.xys.controller;

import com.xys.pojo.Student;
import com.xys.service.StudentService;
import com.xys.util.ResponseResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Api(tags = "学生信息接口")
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @RequestMapping("/getAllStudents")
    @ApiOperation("获取所有学生信息")
    public ResponseResult<List<Student>> getAllStudents() {
        List<Student> students = studentService.getStudents();
        if(students!=null){
            return ResponseResult.success(ResponseResult.SUCCESS, "获取学生信息成功", students);
        } else {
            return ResponseResult.failure(ResponseResult.FAILED, "获取学生信息失败");
        }
    }
}
