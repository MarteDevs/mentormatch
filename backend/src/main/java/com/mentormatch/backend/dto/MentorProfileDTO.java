package com.mentormatch.backend.dto;

import java.math.BigDecimal;

public class MentorProfileDTO {
	   private String specialty;
	   
	    private String bio;

	    private Integer experienceYears;
	    
	    private BigDecimal averageRating;
	    
	    private String fotoUrl;

		public MentorProfileDTO() {
			super();
		}


	


		public MentorProfileDTO(String specialty, String bio, Integer experienceYears, BigDecimal averageRating,
				String fotoUrl) {
			super();
			this.specialty = specialty;
			this.bio = bio;
			this.experienceYears = experienceYears;
			this.averageRating = averageRating;
			this.fotoUrl = fotoUrl;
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



		public String getFotoUrl() {
			return fotoUrl;
		}



		public void setFotoUrl(String fotoUrl) {
			this.fotoUrl = fotoUrl;
		}
	    
	    
		
}
