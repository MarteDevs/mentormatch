package com.mentormatch.backend.dto;



public class MentorSaveDTO {
	    private String specialty;
	   
	    private String bio;

	    private Integer experienceYears;

	    
	     
	    private Long idUser;

		public MentorSaveDTO() {
			super();
		}

		public MentorSaveDTO(String specialty, String bio, Integer experienceYears,
				Long idUser) {
			super();
			this.specialty = specialty;
			this.bio = bio;
			this.experienceYears = experienceYears;
			this.idUser = idUser;
		}

		public String getSpecialty() {
			return specialty;
		}

		public void setSpecialty(String specialty) {
			this.specialty = specialty;
		}

		public String getBio() {
			return bio;
		}

		public void setBio(String bio) {
			this.bio = bio;
		}

		public Integer getExperienceYears() {
			return experienceYears;
		}

		public void setExperienceYears(Integer experienceYears) {
			this.experienceYears = experienceYears;
		}



		public Long getIdUser() {
			return idUser;
		}

		public void setIdUser(Long idUser) {
			this.idUser = idUser;
		}
	    
	    
}
