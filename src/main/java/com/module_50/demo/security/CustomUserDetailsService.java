package com.module_50.demo.security;

import com.module_50.demo.exception.InvalidCredentials;
import com.module_50.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        var entity = userRepository.findByEmail(email).orElseThrow(() -> new InvalidCredentials("Email and/or Password incorrect"));
        return new UserSecurity(entity.getEmail(), entity.getPassword());
    }
}
