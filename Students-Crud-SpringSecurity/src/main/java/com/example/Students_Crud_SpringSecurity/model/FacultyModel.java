package com.example.Students_Crud_SpringSecurity.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class FacultyModel {

    @Id
    private int id;
    private String facultyDept;
    private String facultySubject;
}
