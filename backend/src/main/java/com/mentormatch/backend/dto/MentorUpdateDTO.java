package com.mentormatch.backend.dto;

import java.math.BigDecimal;



public class  MentorUpdateDTO{
	
	    private String specialty;
   
	    private String bio;

	    private Integer experienceYears;
        
	  
	 
   
	    
	    

		public MentorUpdateDTO() {
			super();
		}

		public MentorUpdateDTO(String specialty, String bio, Integer experienceYears) {
			super();
			this.specialty = specialty;
			this.bio = bio;
			this.experienceYears = experienceYears;
		
			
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


	
		
	    
}
