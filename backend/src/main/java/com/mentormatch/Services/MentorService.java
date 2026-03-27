package com.mentormatch.Services;

import com.mentormatch.Entity.Mentores_Profiles;

import java.util.List;

public interface MentorService {
    List<Mentores_Profiles> findAll(String specialty);


}
