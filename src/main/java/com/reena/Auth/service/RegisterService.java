package com.reena.Auth.service;

import com.reena.Auth.model.Users;
import com.reena.Auth.repo.RegisterRepo;
import jakarta.mail.MessagingException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegisterService {

    private final RegisterRepo registerRepo;
    private final MailService mailService;
    private final BCryptPasswordEncoder passwordEncoder;
    private final VerificationCodeGenerator verificationCodeGenerator;

    public RegisterService(RegisterRepo registerRepo,
                           MailService mailService,
                           VerificationCodeGenerator verificationCodeGenerator,
                           BCryptPasswordEncoder passwordEncoder) {
        this.registerRepo = registerRepo;
        this.mailService = mailService;
        this.passwordEncoder = passwordEncoder;
        this.verificationCodeGenerator = verificationCodeGenerator;
    }

    public String registerUserService(Users users) {

        Users existingUser = registerRepo.findByUserName(users.getUserName());

        if (existingUser != null && existingUser.isEnabled()) {
            return "User already registered & verified";
        }

        String token = verificationCodeGenerator.generateToken(users.getUserName());

        if (existingUser == null) { // once the user register but didnt verify then after 3 to 4 days he is coming back ..but the datas are stored in databse
            users.setUserPassword(passwordEncoder.encode(users.getUserPassword()));
            registerRepo.save(users,token);
        }



        String verificationLink =
                "http://localhost:8080/register/verify?token=" + token;
        String subject = "Verify Your Account on Penguin";

        String body = """
                <h3>Welcome to Penguin 🐧</h3>
                <p>Please verify your email by clicking below:</p>
                <a href="%s">Verify Email</a>
                <br><br>
                <img src='cid:logo'/>
                """.formatted(verificationLink);

        try {
            mailService.sendHTML(users.getUserEmail(), subject, body);
        } catch (MessagingException e) {
            e.printStackTrace();
        }

        return "Registration successful. Please verify your email.";
    }

    public void verifyUser(String token) {
        if (verificationCodeGenerator.isTokenExpired(token)) {
            throw new RuntimeException("Token expired");
        }

        verificationCodeGenerator.verifyToken(token);
        registerRepo.enableUserByToken(token);
    }

    public List<Users> getRegisterUserService() {
        return registerRepo.findAll();
    }
}

