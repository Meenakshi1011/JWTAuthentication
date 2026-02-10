package com.reena.Auth.service;

import com.reena.Auth.model.Users;
import com.reena.Auth.repo.RegisterRepo;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final RegisterRepo registerRepo;

    public CustomUserDetailsService(RegisterRepo registerRepo) {
        this.registerRepo = registerRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users user = registerRepo.findByUserName(username);
        if (user == null) {
            throw new UsernameNotFoundException("User not found with username: " + username);
        }

        return User.builder()
                .username(user.getUserName())
                .password(user.getUserPassword()) // encrypted password
                .disabled(!user.isEnabled())
                .accountLocked(!user.isAccountNonLocked())
                //.roles("USER") // assign role
                .authorities(Collections.emptyList())
                .build();
    }
}
