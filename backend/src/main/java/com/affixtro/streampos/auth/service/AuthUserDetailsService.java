package com.affixtro.streampos.auth.service;

import com.affixtro.streampos.auth.entity.UserAccount;
import com.affixtro.streampos.auth.repository.UserRepository;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AuthUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public AuthUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String identifier)
            throws UsernameNotFoundException {

        String login = identifier.trim();

        UserAccount account = (
                login.contains("@")
                        ? userRepository.findByEmailIgnoreCase(login)
                        : userRepository.findByUsernameIgnoreCase(login)
        ).orElseThrow(() ->
                new UsernameNotFoundException("Invalid credentials")
        );

        return User.withUsername(account.getUsername())
                .password(account.getPasswordHash())
                .roles(account.getRole().name())
                .disabled(!account.isActive())
                .build();
    }
}