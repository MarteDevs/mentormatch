package com.mentormatch.backend.service.imple;

import com.mentormatch.backend.dto.AuthResponseDTO;
import com.mentormatch.backend.dto.LoginRequestDTO;
import com.mentormatch.backend.dto.RegisterRequestDTO;
import com.mentormatch.backend.dto.UserResponseDTO;
import com.mentormatch.backend.entity.User;
import com.mentormatch.backend.repository.UserRepository;
import com.mentormatch.backend.service.AuthService;

import java.time.LocalDateTime;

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
        user.setCreatedAt(LocalDateTime.now());
        user.setName(request.getName());
        user.setEmail(request.getEmail());

        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(User.Role.valueOf(request.getRole().toUpperCase()));
        User savedUser = userRepository.save(user);

        return UserResponseDTO.builder()
                .id(savedUser.getId())
                .name(savedUser.getName())
                .email(savedUser.getEmail())
                .role(savedUser.getRole().name())
                .build();
    }

    @Override
    public AuthResponseDTO login(LoginRequestDTO request) {
    	System.out.println("ANTES DE AUTH");
    	System.out.println(request.getEmail());
		System.out.println(request.getPassword());
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                		
                        request.getEmail(),
                        request.getPassword()
                )
        );
        System.out.println("DESPUÉS DE AUTH");
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado post-autenticación"));

        String jwtToken = jwtService.generarToken(user);
System.out.println(jwtToken);
        return AuthResponseDTO.builder()
                .token(jwtToken)
                .build();
    }
}
