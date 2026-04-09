package com.mentormatch.backend.dto;

import lombok.Data;

@Data
public class MentorUserDTO {
	
 private MentorUpdateDTO mentorProfileDto;
 private UserDTO userDto;
 
 public MentorUserDTO(MentorUpdateDTO mentorProfileDto, UserDTO userDto) {
	super();
	this.mentorProfileDto = mentorProfileDto;
	this.userDto = userDto;
 }

 public MentorUserDTO() {
	super();
 }
 
 
 
 
}
