package com.reena.Auth.model;

import lombok.Data;
import java.sql.Timestamp;

@Data
public class Users {

    private int userId;
    private String userName;
    private String userEmail;
    private String userPassword;
    private boolean enabled;
    private boolean accountNonLocked;
    private Timestamp createdAt;
    private String verificationToken;
}
