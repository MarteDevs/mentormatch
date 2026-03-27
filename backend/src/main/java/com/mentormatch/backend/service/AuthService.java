package com.mentormatch.backend.service;

import com.mentormatch.backend.dto.*;

public interface AuthService {

        UserResponseDTO register(RegisterRequestDTO request);

        AuthResponseDTO login(LoginRequestDTO request);

}
