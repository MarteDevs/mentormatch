package com.mentormatch.backend.repository;


import com.mentormatch.backend.entity.MentorProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MentorProfileRepository extends JpaRepository<MentorProfile, Long> {

    List<MentorProfile> findBySpecialtyContainingIgnoreCase(String specialty);
    
    MentorProfile findByUserId(Long id);

}
