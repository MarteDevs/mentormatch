package com.mentormatch.backend.dto;

import java.math.BigDecimal;

public class MentorSaveDTO {
	    private String specialty;
	   
	    private String bio;

	    private Integer experienceYears;

	    private BigDecimal averageRating;
	     
	    private Long idUser;

		public MentorSaveDTO() {
			super();
		}

		public MentorSaveDTO(String specialty, String bio, Integer experienceYears, BigDecimal averageRating,
				Long idUser) {
			super();
			this.specialty = specialty;
			this.bio = bio;
			this.experienceYears = experienceYears;
			this.averageRating = averageRating;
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

		public BigDecimal getAverageRating() {
			return averageRating;
		}

		public void setAverageRating(BigDecimal averageRating) {
			this.averageRating = averageRating;
		}

		public Long getIdUser() {
			return idUser;
		}

		public void setIdUser(Long idUser) {
			this.idUser = idUser;
		}
	    
	    
}
