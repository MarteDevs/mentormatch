package com.mentormatch.Services;

import com.mentormatch.DTOs.*;

public interface AuthService {

        UserResponseDTO register(RegisterRequestDTO request);

        AuthResponseDTO login(LoginRequestDTO request);

}
