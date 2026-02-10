package com.reena.Auth.service;

import com.reena.Auth.model.LoginDTO;
import com.reena.Auth.model.Users;
import com.reena.Auth.repo.RegisterRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class loginService {


    private final JWTService JWTService ;
    private final RegisterRepo registerRepo;
    private final BCryptPasswordEncoder passwordEncoder;


    public loginService(RegisterRepo registerRepo, JWTService JWTService, BCryptPasswordEncoder passwordEncoder) {
        this.registerRepo = registerRepo;
        this.JWTService = JWTService;
        this.passwordEncoder = passwordEncoder;
    }


    public String postLogin(LoginDTO loginDTO) {
        // go to security -> check the databse for the name check with the password if its correct
        // call the token from jwt service if not return eror crediata doent atch

        Users users;


            users = registerRepo.findByUserName(loginDTO.getUserName());
            if(users ==null)
            {
                throw new RuntimeException("user not found");
            }

        if (!users.isEnabled()) {
            throw new RuntimeException("Email not verified");
        }

        if (!passwordEncoder.matches(loginDTO.getUserPassword(), users.getUserPassword())) {
        throw new RuntimeException("Invalid password");
     }

        return JWTService.generateToken(loginDTO.getUserName());


    }

    }

