package com.mentormatch.backend.service;

import com.mentormatch.backend.entity.MentorProfile;

import java.util.List;

public interface MentorService {
    List<MentorProfile> findAll(String specialty);


}
