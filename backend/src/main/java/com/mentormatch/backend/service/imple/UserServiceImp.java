package com.mentormatch.backend.service.imple;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mentormatch.backend.dto.UserDTO;
import com.mentormatch.backend.entity.User;
import com.mentormatch.backend.repository.UserRepository;
import com.mentormatch.backend.service.UserService;

@Service
public class UserServiceImp implements UserService {
	
	@Autowired
	UserRepository userRepository;

	 
	@Override
	public void updateUser(UserDTO user) {
		User usuario = userRepository.findById(user.getId())
				       .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
		
		
		
		if(verifyExistingContent(user.getEmail())) {
			usuario.setEmail(user.getEmail());
		}
		
		if(verifyExistingContent(user.getName())) {
			usuario.setName(user.getName());
		}
		
		usuario.setUpdatedAt(LocalDateTime.now());
		userRepository.save(usuario);
		
	}
	
	
	private boolean verifyExistingContent(String valor) {
		return valor != null && !valor.trim().isEmpty();
	}


	@Override
	public UserDTO findByEmail(String email) {
		User usuario = userRepository.findByEmail(email)
				       .orElseThrow(()-> new RuntimeException("Usuario nno encontrado con email indicado: " + email));
		
		UserDTO userDto = new UserDTO();
		
		userDto.setEmail(usuario.getEmail());
		userDto.setId(usuario.getId());
		userDto.setName(usuario.getName());
		
		
		return userDto;
	}

}
