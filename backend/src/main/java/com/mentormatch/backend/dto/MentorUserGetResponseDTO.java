package com.mentormatch.backend.dto;

public class MentorUserGetResponseDTO {
	private UserDTO user;
	private MentorProfileDTO mentor;
	
	
	public MentorUserGetResponseDTO() {
		super();
	}


	public MentorUserGetResponseDTO(UserDTO user, MentorProfileDTO mentor) {
		super();
		this.user = user;
		this.mentor = mentor;
	}


	public UserDTO getUser() {
		return user;
	}


	public void setUser(UserDTO user) {
		this.user = user;
	}


	public MentorProfileDTO getMentor() {
		return mentor;
	}


	public void setMentor(MentorProfileDTO mentor) {
		this.mentor = mentor;
	}
	
	
}
