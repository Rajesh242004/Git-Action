package com.example.Students_Crud_SpringSecurity.service;

import com.example.Students_Crud_SpringSecurity.model.UserModel;
import com.example.Students_Crud_SpringSecurity.repository.UserRepo;
import com.example.Students_Crud_SpringSecurity.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    public UserModel registerNewUser(UserModel userModel) {
        userModel.setPassword(passwordEncoder.encode(userModel.getPassword()));
        return userRepo.save(userModel);
    }

    public String loginUser(UserModel userModel) {
        Authentication authentication = authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(userModel.getUsername(),userModel.getPassword()));
        if(authentication.isAuthenticated()){
            return jwtUtil.generateToken(userModel.getUsername()) ;
        }
        else {
            return "login failed";
        }

    }
}
