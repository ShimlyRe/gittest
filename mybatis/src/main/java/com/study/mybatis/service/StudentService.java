package com.study.mybatis.service;

import com.study.mybatis.pojo.Course;
import com.study.mybatis.pojo.Student;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface StudentService {
    List<Student> getlist();
    Student getStudentById(Integer id);  // 根据ID查询
    int addStudent(Student student);  // 添加
    int updateStudent(Student student);  // 更新
    int deleteStudent(Integer id);  // 删除

    List<Course> getcourse(Integer id);
}
