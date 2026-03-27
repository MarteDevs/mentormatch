package com.mentormatch.Services.imple;

import com.mentormatch.DTOs.AuthResponseDTO;
import com.mentormatch.DTOs.LoginRequestDTO;
import com.mentormatch.DTOs.RegisterRequestDTO;
import com.mentormatch.DTOs.UserResponseDTO;
import com.mentormatch.Entity.User;
import com.mentormatch.Repository.UserRepository;
import com.mentormatch.Services.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public UserResponseDTO register(RegisterRequestDTO request) {
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());

        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(User.Role.valueOf(request.getRole().toUpperCase()));
        User savedUser = userRepository.save(user);

        return UserResponseDTO.builder()
                .id(savedUser.getID())
                .name(savedUser.getName())
                .email(savedUser.getEmail())
                .role(savedUser.getRole().name())
                .build();
    }

    @Override
    public AuthResponseDTO login(LoginRequestDTO request) {
        return null;
    }
}
