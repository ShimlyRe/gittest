package com.study.mybatis.controller;

import com.study.mybatis.pojo.Course;
import com.study.mybatis.pojo.Student;
import com.study.mybatis.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/student")
@RestController
public class StudentController {
    @Autowired
    private StudentService studentService;

    @GetMapping
    public List<Student> getlist(){
        return studentService.getlist();
    }
    // 2. 根据ID查询学生（GET）
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Integer id) {
        return studentService.getStudentById(id);
    }

    // 3. 添加学生（POST）
    @PostMapping
    public int addStudent(@RequestBody Student student) {
        return studentService.addStudent(student);
    }

    // 4. 更新学生（PUT）
    @PutMapping
    public int updateStudent(@RequestBody Student student) {
        return studentService.updateStudent(student);
    }

    // 5. 删除学生（DELETE）
    @DeleteMapping("/{id}")
    public int deleteStudent(@PathVariable Integer id) {
        return studentService.deleteStudent(id);
    }

    @GetMapping("/getcourse/{id}")
    public List<Course> getcourse(@PathVariable Integer id) {
        return studentService.getcourse(id);
    }
}
