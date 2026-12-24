package com.bookmyrooms.main.services;

import com.bookmyrooms.main.entities.auth.CustomUserDetails;
import com.bookmyrooms.main.entities.auth.User;
import com.bookmyrooms.main.exceptions.ResourceNotFoundException;
import com.bookmyrooms.main.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(username).orElseThrow(
                () -> new ResourceNotFoundException("User", "email", username)
        );

        return new CustomUserDetails(user);
    }
}
