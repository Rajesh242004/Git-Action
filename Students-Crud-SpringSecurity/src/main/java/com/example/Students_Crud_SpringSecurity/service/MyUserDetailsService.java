package com.example.Students_Crud_SpringSecurity.service;

import com.example.Students_Crud_SpringSecurity.model.UserModel;
import com.example.Students_Crud_SpringSecurity.model.UserPrincipalModel;
import com.example.Students_Crud_SpringSecurity.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserModel userModel = userRepo.findByUsername(username);

        if(userModel == null){
            throw new RuntimeException("user not found");
        }
        else {
            return new UserPrincipalModel(userModel);
        }
    }
}
