package com.mentormatch.backend.service.imple;

import com.mentormatch.backend.entity.Mentores_Profiles;
import com.mentormatch.backend.repository.MentorProfileRepository;
import com.mentormatch.backend.service.MentorService;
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
