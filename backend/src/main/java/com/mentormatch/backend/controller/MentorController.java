package com.mentormatch.backend.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mentormatch.backend.dto.MentorProfileDTO;
import com.mentormatch.backend.dto.MentorSaveDTO;
import com.mentormatch.backend.dto.MentorUserDTO;
import com.mentormatch.backend.dto.MentorUserGetResponseDTO;
import com.mentormatch.backend.dto.UserDTO;
import com.mentormatch.backend.entity.MentorProfile;
import com.mentormatch.backend.service.MentorService;
import com.mentormatch.backend.service.UserService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/mentors")
@RequiredArgsConstructor
public class MentorController {

    private final MentorService mentorService;
    private final UserService userService;

    @GetMapping
    public ResponseEntity<List<MentorProfile>> getAllMentors(
            @RequestParam(required = false) String specialty){
    	System.out.println("Ingresaste al metodo de obtener mentores papu");
        return ResponseEntity.ok(mentorService.findAll(specialty));
    }
    
    @GetMapping("/getMentorByUser/{email}")
    public ResponseEntity<MentorUserGetResponseDTO> buscarMentor(@PathVariable String email){
    	UserDTO user = userService.findByEmail(email);
    	MentorProfileDTO mentor = mentorService.findByIdUser(user.getId());
    	
    	MentorUserGetResponseDTO response = new MentorUserGetResponseDTO();
    	
    	response.setMentor(mentor);
    	response.setUser(user);
    	
    	return ResponseEntity.ok(response);
    	
    }
    
    @PostMapping(value = "/updateMentor/{id}", consumes = "multipart/form-data")
    
    public ResponseEntity<String> updateMentor(@PathVariable Long id, @RequestPart("mentorDto") String mentorDto,  @RequestPart(value="file",required = false) MultipartFile file){
    	try {
    		ObjectMapper mapper = new ObjectMapper();
    		System.out.println(mentorDto);
    		MentorUserDTO mentorDTO = mapper.readValue(mentorDto, MentorUserDTO.class);
        	 mentorService.updateMentor(id, mentorDTO.getMentorProfileDto(),file);
        	userService.updateUser(mentorDTO.getUserDto());
        	return ResponseEntity.status(201).body("Datos actualizado correctamente");
    	}catch (Exception e) {
    		 return ResponseEntity.badRequest().body(e.getMessage());
		}
    	
    }
    
    @PostMapping(value="/saveMentor", consumes = "multipart/form-data")
    public ResponseEntity<String> saveMentorProfile(@RequestPart("datos") String dto,@RequestPart(value = "file",required = false) MultipartFile file){
    	
    	try {
    	 
    	ObjectMapper mapper = new ObjectMapper();
    	MentorSaveDTO mentorDTO = mapper.readValue(dto, MentorSaveDTO.class);
    		
    	Map<String, String> datosImagen = null;
    		if(file !=null && !file.isEmpty()) {
    		try {	
    			
    			datosImagen  = mentorService.generarUrlFoto(file);
    			 
			} catch (IOException e) {
				System.out.println("Error al guardar la imagen el servidor");
			}
    	}
    	
    		 mentorService.saveMentor(mentorDTO, datosImagen);
    		 if(datosImagen !=null) {
    			 return ResponseEntity.status(201).body("Se guardo correctamente los datos con la imagen");
    		 }else
    			 return ResponseEntity.status(201).body("Se guardo correctamente los datos sin imagen");
    	 
    	 
    	}catch (Exception e) {
			return ResponseEntity.status(400).body("Error en los datos enviados: " + e.getMessage());
		}
    }
}
