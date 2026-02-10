package com.reena.Auth.controller;

import com.reena.Auth.model.Users;
import com.reena.Auth.service.RegisterService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/register")
public class RegisterController {

    private final RegisterService registerService;

    public RegisterController(RegisterService registerService) {
        this.registerService = registerService;
    }

    @PostMapping
    public ResponseEntity<String> registerUser(@RequestBody Users users) {
        registerService.registerUserService(users);
        return ResponseEntity.ok("User registered successfully. Please check your email.");

    }

    @GetMapping("/verify")
    public ResponseEntity<String> verify(@RequestParam String token) {
        registerService.verifyUser(token);
        return ResponseEntity.ok("Email verified successfully 🎉");
    }


    @GetMapping
    public List<Users> getRegisterUser() {
        return registerService.getRegisterUserService();
    }
}
