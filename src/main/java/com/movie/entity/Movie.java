package com.movie.entity;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Scope("prototype")
@Getter
@Setter
@Component
public class Movie {
	
	@Id
	private String name;
	
	private int tickets;

}
