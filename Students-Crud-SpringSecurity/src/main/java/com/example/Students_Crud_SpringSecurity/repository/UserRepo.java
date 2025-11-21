package com.example.Students_Crud_SpringSecurity.repository;

import com.example.Students_Crud_SpringSecurity.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<UserModel,Integer> {
    UserModel findByUsername(String username);
}
