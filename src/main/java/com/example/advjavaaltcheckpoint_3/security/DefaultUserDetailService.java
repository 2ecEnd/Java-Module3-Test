package com.example.advjavaaltcheckpoint_3.security;

import com.example.advjavaaltcheckpoint_3.entities.user.User;
import com.example.advjavaaltcheckpoint_3.exceptions.EntityNotFoundException;
import com.example.advjavaaltcheckpoint_3.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class DefaultUserDetailService implements UserDetailsService {
    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByName(username)
                .orElseThrow(() -> new EntityNotFoundException("User", "name", username));

        return new UserDetailsImpl(user);
    }
}
