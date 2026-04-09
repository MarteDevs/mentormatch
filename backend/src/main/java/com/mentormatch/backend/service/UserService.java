package com.mentormatch.backend.service;

import com.mentormatch.backend.dto.UserDTO;

public interface UserService {
 public void updateUser(UserDTO user);
 public UserDTO findByEmail(String email);
}
