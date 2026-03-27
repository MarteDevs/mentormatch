package com.mentormatch.backend.service;

import com.mentormatch.backend.entity.Mentores_Profiles;

import java.util.List;

public interface MentorService {
    List<Mentores_Profiles> findAll(String specialty);


}
