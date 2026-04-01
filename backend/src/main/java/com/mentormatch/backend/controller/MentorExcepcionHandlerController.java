package com.mentormatch.backend.controller;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.mentormatch.backend.excepcion.MentorGlobalExcepcion;

@RestControllerAdvice
public class MentorExcepcionHandlerController {
	
	@ExceptionHandler(MentorGlobalExcepcion.class)
	public ResponseEntity<String> mentorNotFound(MentorGlobalExcepcion ex){
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ex.getMessage());
	}

}
