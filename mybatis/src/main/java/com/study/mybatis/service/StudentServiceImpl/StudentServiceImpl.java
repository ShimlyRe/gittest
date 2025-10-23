package com.study.mybatis.service.StudentServiceImpl;

import com.study.mybatis.Mapper.StudentMapper;
import com.study.mybatis.pojo.Course;
import com.study.mybatis.pojo.Student;
import com.study.mybatis.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    // 注入 Mapper 接口（MyBatis 会自动生成实现类）
    @Autowired
    private StudentMapper studentMapper;

    @Override
    public List<Student> getlist() {
        // 调用 Mapper 的方法（实际执行数据库操作）
        return studentMapper.getlist();
    }
    @Override
    public Student getStudentById(Integer id) {
        return studentMapper.getStudentById(id);
    }

    @Override
    public int addStudent(Student student) {
        return studentMapper.addStudent(student);
    }

    @Override
    public int updateStudent(Student student) {
        return studentMapper.updateStudent(student);
    }

    @Override
    public int deleteStudent(Integer id) {
        return studentMapper.deleteStudent(id);
    }

    @Override
    public List<Course> getcourse(Integer id) {
        return studentMapper.getcourse(id);
    }
}
