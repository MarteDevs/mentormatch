package com.mentormatch.backend.service.imple;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.mentormatch.backend.controller.MentorExcepcionHandlerController;
import com.mentormatch.backend.dto.MentorProfileDTO;
import com.mentormatch.backend.dto.MentorSaveDTO;
import com.mentormatch.backend.dto.MentorUpdateDTO;
import com.mentormatch.backend.entity.MentorProfile;
import com.mentormatch.backend.entity.User;
import com.mentormatch.backend.excepcion.MentorGlobalExcepcion;
import com.mentormatch.backend.repository.MentorProfileRepository;
import com.mentormatch.backend.repository.UserRepository;
import com.mentormatch.backend.service.MentorService;


import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class MentorServiceImpl implements MentorService {

    private final MentorProfileRepository mentorProfileRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private Cloudinary cloudinary;

    private final long MAX_SIZE = 500 * 1024;// 500KB

    public Map<String, String> generarUrlFoto(MultipartFile file) throws IOException {

        if (file.isEmpty()) {
            throw new RuntimeException("Archivo vacío");
        }

        String type = file.getContentType();

        if (!type.equals("image/png") && !type.equals("image/jpeg")) {
            throw new RuntimeException("Solo se permiten imágenes PNG o JPG");
        }
        if (file.getSize() > MAX_SIZE) {
            throw new RuntimeException("La imagen supera el tamaño permitido (1MB)");
        }


  
        Map uploadResult = cloudinary.uploader().upload(
                file.getBytes(),
                ObjectUtils.asMap(
                        "folder", "perfiles",
                        "resource_type", "image"
                )
        );

        String url = uploadResult.get("secure_url").toString();
        String publicId = uploadResult.get("public_id").toString();

        Map<String, String> lista = new HashMap<>();  
        
        lista.put("urlImagen",url);
        lista.put("ID_IMAGEN",publicId);
        
        return lista;
    }
    
    @Override
	public void deleteProfilePhoto(String idPhoto) {
    	try {
    		cloudinary.uploader().destroy(idPhoto, ObjectUtils.emptyMap());	
    	}catch (Exception e) {
			throw new RuntimeException("Ocurrio un error al eliminar o reemplazar la foto");
		}
    	 
	}
    
    @Override
    public List<MentorProfile> findAll(String specialty) {
        if(specialty != null && !specialty.isEmpty()){
            return mentorProfileRepository.findBySpecialtyContainingIgnoreCase(specialty);
        }
        return mentorProfileRepository.findAll();
    }


	@Override
	public void saveMentor(MentorSaveDTO mentorDto, Map<String, String> datosImg) {
		
		try{
			MentorProfile mentorEntity = new MentorProfile();
			
			mentorEntity.setExperienceYears(mentorDto.getExperienceYears());
			mentorEntity.setBio(mentorDto.getBio());
			mentorEntity.setSpecialty(mentorDto.getSpecialty());
			mentorEntity.setCreatedAt(LocalDateTime.now());
			mentorEntity.setPhotoUrl(datosImg !=null? datosImg.get("urlImagen") : null);
			mentorEntity.setPublicId(datosImg !=null? datosImg.get("ID_IMAGEN"):null);
			
			User usuario = userRepository.findById(mentorDto.getIdUser())
					       .orElseThrow(() -> new RuntimeException("Error al buscar el usuario"));
			
			
			mentorEntity.setUser(usuario);
			mentorProfileRepository.save(mentorEntity);
		}catch (Exception ex) {
			throw new MentorGlobalExcepcion("Ocurrio un problema al guardar los datos en la bd");
		}
		
		
	}

	@Override
	public void updateMentor(Long idMentor, MentorUpdateDTO mentorUpdate, MultipartFile file) {
		MentorProfile mentorEntity = mentorProfileRepository.findById(idMentor)
				                     .orElseThrow(() -> new MentorGlobalExcepcion("Mentor no encontrado"));
		
		Map<String,String> datosImg  = new HashMap<>();
		
		if(mentorEntity !=null && file !=null && !file.isEmpty()) {
			deleteProfilePhoto(mentorEntity.getPublicId());
			
			try {
			
			datosImg = generarUrlFoto(file);
			
			}catch (Exception e) {
				throw new RuntimeException("No se logro guardar la imagen en el servidor");
			}
		}
		
		
		mentorEntity.setExperienceYears(mentorUpdate.getExperienceYears());
		mentorEntity.setSpecialty(mentorUpdate.getSpecialty());
		mentorEntity.setBio(mentorUpdate.getBio());
		mentorEntity.setUpdatedAt(LocalDateTime.now());
		if(datosImg !=null && !datosImg.isEmpty()) {
			mentorEntity.setPhotoUrl(datosImg.get("urlImagen"));
			mentorEntity.setPublicId(datosImg.get("ID_IMAGEN"));
		}
		
		mentorProfileRepository.save(mentorEntity);

		
	}

	@Override
	public MentorProfileDTO findByIdUser(Long idUser) {
		 
		MentorProfileDTO mentorDto = new MentorProfileDTO();
		try {
			MentorProfile mentor = mentorProfileRepository.findByUserId(idUser);
		
			mentorDto.setFotoUrl(mentor.getPhotoUrl());
			mentorDto.setAverageRating(mentor.getAverageRating());
			mentorDto.setBio(mentor.getBio());
			mentorDto.setExperienceYears(mentor.getExperienceYears());
			mentorDto.setSpecialty(mentor.getSpecialty());
			
		}catch (Exception e) {
			throw new MentorGlobalExcepcion("Uy, ocurrio un error!!." + "\n"
		                                    + "mentor no encontrado. Intente nuevamente");
			                                
		}
		
		
		
		return mentorDto;
		   
	    

	}
	
}
