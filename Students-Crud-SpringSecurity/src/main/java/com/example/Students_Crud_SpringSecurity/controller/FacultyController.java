package com.example.Students_Crud_SpringSecurity.controller;

import com.example.Students_Crud_SpringSecurity.model.FacultyModel;
import com.example.Students_Crud_SpringSecurity.service.FacultyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/faculty")
public class FacultyController {

    @Autowired
    private FacultyService facultyService;

    @GetMapping
    public ResponseEntity<List<FacultyModel>> showAllFaculty(){
        return new ResponseEntity<>(facultyService.showAllFaculty(), HttpStatus.OK);
    }

    @GetMapping("{id}")
    public ResponseEntity<FacultyModel> findByID(@PathVariable int id){
        FacultyModel facultyModel = facultyService.findByID(id);
        if(facultyModel != null){
            return new ResponseEntity<>(facultyModel,HttpStatus.FOUND);
        }
        else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public ResponseEntity<FacultyModel> addNewFaculty(@RequestBody FacultyModel facultyModel){
        try{
            FacultyModel facultyModel1 = facultyService.addNewFaculty(facultyModel);
            return new ResponseEntity<>(facultyModel,HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("{id}")
    public ResponseEntity<FacultyModel> updateFacultyByID(@RequestBody FacultyModel facultyModel, @PathVariable int id){
        FacultyModel facultyModel1 = facultyService.updateFacultyByID(facultyModel,id);
        if(facultyModel1 != null){
            return new ResponseEntity<>(facultyModel1,HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteFacultyByID(@PathVariable int id){
        FacultyModel facultyModel = facultyService.findByID(id);
        if(facultyModel != null){
            facultyService.deleteFacultyByID(id);
            return new ResponseEntity<>(HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
