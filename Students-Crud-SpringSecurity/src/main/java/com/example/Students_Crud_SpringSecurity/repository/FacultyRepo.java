package com.example.Students_Crud_SpringSecurity.repository;

import com.example.Students_Crud_SpringSecurity.model.FacultyModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FacultyRepo extends JpaRepository<FacultyModel,Integer> {
}
