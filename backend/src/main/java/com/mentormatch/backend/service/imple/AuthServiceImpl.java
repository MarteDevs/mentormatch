package com.mentormatch.backend.service.imple;

import com.mentormatch.backend.dto.AuthResponseDTO;
import com.mentormatch.backend.dto.LoginRequestDTO;
import com.mentormatch.backend.dto.RegisterRequestDTO;
import com.mentormatch.backend.dto.UserResponseDTO;
import com.mentormatch.backend.entity.User;
import com.mentormatch.backend.repository.UserRepository;
import com.mentormatch.backend.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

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

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado post-autenticación"));

        String jwtToken = jwtService.generarToken(user);

        return AuthResponseDTO.builder()
                .token(jwtToken)
                .build();
    }
}
