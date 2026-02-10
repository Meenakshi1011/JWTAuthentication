package com.reena.Auth.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/home")
public class HomePageController {

//    @GetMapping("/sessionId")
//    public String HomePage(HttpServletRequest request)
//    {
//        return "Welcome Reena" + request.getSession().getId();
//    }
//
//    @GetMapping("/csrf")
//    public String csrfToken(HttpServletRequest request) {
//        CsrfToken csrf = (CsrfToken) request.getAttribute("_csrf");
//
//        return "Token: " + csrf.getToken() +
//                ", Header Name: " + csrf.getHeaderName() +
//                ", Parameter Name: " + csrf.getParameterName();
//    }
//
    @GetMapping
    public String Hello()
    {
        return "Hello Developer !!! Welcome you have done security";
    }
}

