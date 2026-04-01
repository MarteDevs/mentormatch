package com.mentormatch.backend.dto;

import lombok.Data;

@Data
public class MentorUserDTO {
	
 private MentorProfileDTO mentorProfileDto;
 private UserDTO userDto;
 
 public MentorUserDTO(MentorProfileDTO mentorProfileDto, UserDTO userDto) {
	super();
	this.mentorProfileDto = mentorProfileDto;
	this.userDto = userDto;
 }

 public MentorUserDTO() {
	super();
 }
 
 
 
 
}
