package com.mentormatch.backend.controller;

import com.mentormatch.backend.dto.AuthResponseDTO;
import com.mentormatch.backend.dto.LoginRequestDTO;
import com.mentormatch.backend.dto.RegisterRequestDTO;
import com.mentormatch.backend.dto.UserResponseDTO;
import com.mentormatch.backend.service.AuthService;



import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> register(@RequestBody RegisterRequestDTO request) {
        return ResponseEntity.ok(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@RequestBody LoginRequestDTO request) {
    	System.out.println("Ingresaste al metodo de login papu");

        return ResponseEntity.ok(authService.login(request));
    }

}
