package com.xys.service.impl;

import com.xys.mapper.TeacherMapper;
import com.xys.pojo.Teacher;
import com.xys.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TeacherServiceImpl implements TeacherService {

    @Autowired
    private TeacherMapper teacherMapper;
    @Override
    public List<Teacher> getTeachers() {
        return teacherMapper.getAllTeachers();
    }

}
