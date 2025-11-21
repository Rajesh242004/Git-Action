package com.example.Students_Crud_SpringSecurity.controller;

import com.example.Students_Crud_SpringSecurity.model.UserModel;
import com.example.Students_Crud_SpringSecurity.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserModel> registerNewUser(@RequestBody UserModel userModel){
        try{
            UserModel userModel1 = userService.registerNewUser(userModel);
            return new ResponseEntity<>(userModel1, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/login")
    public String loginUser(@RequestBody UserModel userModel){
        return userService.loginUser(userModel);
    }
}
