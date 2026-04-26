package com.eya.films.repos;

import org.springframework.data.jpa.repository.JpaRepository; 
import com.eya.films.entities.Image; 

public interface ImageRepository extends JpaRepository<Image , Long> {
	
} 
