package com.mentormatch.Services.imple;

import com.mentormatch.Entity.Mentores_Profiles;
import com.mentormatch.Repository.MentorProfileRepository;
import com.mentormatch.Services.MentorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MentorServiceImpl implements MentorService {


    private final MentorProfileRepository mentorProfileRepository;

    @Override
    public List<Mentores_Profiles> findAll(String specialty) {
        if(specialty != null && !specialty.isEmpty()){
            return mentorProfileRepository.findBySpecialtyContainingIgnoreCase(specialty);
        }
        return mentorProfileRepository.findAll();
    }
}
