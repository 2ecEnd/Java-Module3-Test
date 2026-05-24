package com.example.advjavaaltcheckpoint_3.services.implementations;

import com.example.advjavaaltcheckpoint_3.dto.auth.RegisterRequest;
import com.example.advjavaaltcheckpoint_3.entities.User;
import com.example.advjavaaltcheckpoint_3.exceptions.EntityAlreadyExistsException;
import com.example.advjavaaltcheckpoint_3.mappers.UserMapper;
import com.example.advjavaaltcheckpoint_3.repositories.UserRepository;
import com.example.advjavaaltcheckpoint_3.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class DefaultAuthService implements AuthService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public Boolean register(RegisterRequest request) {
        Optional<User> existsUser = userRepository.findByName(request.getName());
        if (existsUser.isPresent()) {
            throw new EntityAlreadyExistsException("User", "name", request.getName());
        }

        User user = userMapper.registerRequestToEntity(request);
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        userRepository.save(user);

        return true;
    }
}