package com.tecnm.merida.librarybackend.domain.service;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.ArrayList;

@Service
public class LibraryUserDetailsService implements UserDetailsService {

    private final String encodedPassword = new BCryptPasswordEncoder().encode("1234");

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        if ("josue".equals(username)) {
            return new User("josue", encodedPassword, new ArrayList<>());
        }
        throw new UsernameNotFoundException("Usuario no encontrado: " + username);
    }
}