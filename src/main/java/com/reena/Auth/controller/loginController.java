package com.reena.Auth.controller;

import com.reena.Auth.model.LoginDTO;
import com.reena.Auth.service.loginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class loginController {


    private final loginService loginService;

    public loginController(loginService loginService) {
        this.loginService = loginService;
    }

    @PostMapping("/login")
    public String postLogin(@RequestBody LoginDTO loginDTO)
    {
        return loginService.postLogin(loginDTO);
    }
}
