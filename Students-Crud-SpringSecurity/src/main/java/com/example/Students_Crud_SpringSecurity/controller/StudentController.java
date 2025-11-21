package com.example.Students_Crud_SpringSecurity.controller;

import com.example.Students_Crud_SpringSecurity.model.StudentModel;
import com.example.Students_Crud_SpringSecurity.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping
    public List<StudentModel> showAllStudent(){
        return studentService.showAllStudent();
    }

    @GetMapping("{id}")
    public StudentModel getStudentByID(@PathVariable int id){
        StudentModel studentModel= studentService.getStudentByID(id);
        if(studentModel != null){
             return studentModel;
        }else{
             return null;
        }
    }

    @PostMapping
    public StudentModel addNewStudent(@RequestBody StudentModel studentModel){
        return studentService.addNewStudent(studentModel);
    }

    @PutMapping("{id}")
    public StudentModel updateStudent(@RequestBody StudentModel studentModel,@PathVariable int id){
        StudentModel studentModel1= studentService.updateStudent(studentModel,id);
        if(studentModel1 != null){
            return studentModel;
        }
        else {
            return null;
        }
    }

    @DeleteMapping("{id}")
    public void deleteByID(@PathVariable int id){
        StudentModel studentModel= studentService.getStudentByID(id);
        if(studentModel != null){
            studentService.deleteByID(id);

        }


    }
}
