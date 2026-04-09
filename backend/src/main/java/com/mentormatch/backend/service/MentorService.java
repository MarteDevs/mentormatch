package com.mentormatch.backend.service;

import com.mentormatch.backend.dto.MentorProfileDTO;
import com.mentormatch.backend.dto.MentorSaveDTO;
import com.mentormatch.backend.dto.MentorUpdateDTO;
import com.mentormatch.backend.entity.MentorProfile;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.springframework.web.multipart.MultipartFile;

public interface MentorService {
    List<MentorProfile> findAll(String specialty);
  
    public Map<String, String> generarUrlFoto(MultipartFile file) throws IOException;
    public void deleteProfilePhoto(String idPhoto);
    public void saveMentor (MentorSaveDTO mentorDto,Map<String,String> datosImg);
    public void updateMentor(Long idMentor,MentorUpdateDTO mentorUpdate, MultipartFile file);
    
    public MentorProfileDTO findByIdUser(Long idUser);
    
}
