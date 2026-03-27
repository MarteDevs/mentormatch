package com.mentormatch.backend.controller;

import com.mentormatch.backend.entity.Mentores_Profiles;
import com.mentormatch.backend.service.MentorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/mentors")
@RequiredArgsConstructor
public class MentorController {

    private final MentorService mentorService;

    @GetMapping
    public ResponseEntity<List<Mentores_Profiles>> getAllMentors(
            @RequestParam(required = false) String specialty){
        return ResponseEntity.ok(mentorService.findAll(specialty));
    }
}
