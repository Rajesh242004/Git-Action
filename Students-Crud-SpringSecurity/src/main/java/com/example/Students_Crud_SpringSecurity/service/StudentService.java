package com.example.Students_Crud_SpringSecurity.service;

import com.example.Students_Crud_SpringSecurity.model.StudentModel;
import com.example.Students_Crud_SpringSecurity.repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepo studentRepo;


    public List<StudentModel> showAllStudent() {
        return studentRepo.findAll();
    }


    public StudentModel getStudentByID(int id) {
        return studentRepo.findById(id)
                .orElseThrow(() ->new RuntimeException("student not found"));
    }

    public StudentModel addNewStudent(StudentModel studentModel) {
        return studentRepo.save(studentModel);
    }

    public StudentModel updateStudent(StudentModel studentModel, int id) {
        StudentModel studentModel1 = studentRepo.findById(id)
                .orElseThrow(() ->new RuntimeException("student not found"));
       // studentModel1.setId(studentModel.getId());
        studentModel1.setStudentName(studentModel.getStudentName());
        studentModel1.setStudentDept(studentModel.getStudentDept());
        return studentRepo.save(studentModel1);
    }

    public void deleteByID(int id) {
        studentRepo.deleteById(id);
    }
}
