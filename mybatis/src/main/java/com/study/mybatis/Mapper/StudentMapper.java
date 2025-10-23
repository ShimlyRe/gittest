package com.study.mybatis.Mapper;

import com.study.mybatis.pojo.Course;
import com.study.mybatis.pojo.Student;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface StudentMapper {

    List<Student> getlist();
    // 根据ID查询学生
    Student getStudentById(Integer id);

    // 添加学生
    int addStudent(Student student);

    // 更新学生
    int updateStudent(Student student);

    // 删除学生
    int deleteStudent(Integer id);

    List<Course> getcourse(Integer id);
}
