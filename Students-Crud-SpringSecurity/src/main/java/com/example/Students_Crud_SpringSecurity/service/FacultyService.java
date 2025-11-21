package com.example.Students_Crud_SpringSecurity.service;

import com.example.Students_Crud_SpringSecurity.model.FacultyModel;
import com.example.Students_Crud_SpringSecurity.repository.FacultyRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FacultyService {


    @Autowired
    private FacultyRepo facultyRepo;

    public List<FacultyModel> showAllFaculty() {
        return facultyRepo.findAll();
    }

    public FacultyModel findByID(int id) {
        return facultyRepo.findById(id).orElse(null);
    }

    public FacultyModel addNewFaculty(FacultyModel facultyModel) {
        return facultyRepo.save(facultyModel);
    }

    public FacultyModel updateFacultyByID(FacultyModel facultyModel, int id) {
        FacultyModel facultyModel1 = facultyRepo.findById(id)
                .orElseThrow(() ->new RuntimeException("faculty not found"));

        facultyModel1.setFacultyDept(facultyModel.getFacultyDept());
        facultyModel1.setFacultySubject(facultyModel.getFacultySubject());
        return facultyRepo.save(facultyModel1);
    }

    public void deleteFacultyByID(int id) {
        facultyRepo.deleteById(id);
    }
}
