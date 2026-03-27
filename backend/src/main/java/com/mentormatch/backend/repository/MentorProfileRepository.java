package com.mentormatch.backend.repository;


import com.mentormatch.backend.entity.Mentores_Profiles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MentorProfileRepository extends JpaRepository<Mentores_Profiles, Long> {

    List<Mentores_Profiles> findBySpecialtyContainingIgnoreCase(String specialty);

}
