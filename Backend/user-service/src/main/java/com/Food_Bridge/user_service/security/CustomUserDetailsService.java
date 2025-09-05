package com.Food_Bridge.user_service.security;

import com.Food_Bridge.user_service.model.User;
import com.Food_Bridge.user_service.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


@Service
public class CustomUserDetailsService implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String emailOrNumber) throws UsernameNotFoundException {
            User user = userRepository.findByEmail(emailOrNumber)
                    .orElseGet(() -> userRepository.findByNumber(emailOrNumber)
                            .orElseThrow(() -> new UsernameNotFoundException("User not found with email/number: " + emailOrNumber)));

            return org.springframework.security.core.userdetails.User
                    .withUsername(user.getEmail()) // always use email as principal internally
                    .password(user.getPassword())
                    .authorities("ROLE_USER") // adjust roles if you add them
                    .build();
    }
}
