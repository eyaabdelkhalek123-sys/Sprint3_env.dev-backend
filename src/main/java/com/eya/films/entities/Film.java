package com.eya.films.entities;

import java.util.Date;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Data
@Entity
public class Film {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idFilm;
	private String nomFilm;
	private Double rateFilm;
	private Date dateSortie;
	
	@ManyToOne 
	private Genre genre; 
	
	public Film() {
		super();
	}
	
	public Film(String nomFilm, Double rateFilm, Date dateSortie) {
		super();
		this.nomFilm = nomFilm;
		this.rateFilm = rateFilm;
		this.dateSortie = dateSortie;
	}
	
	public Long getIdFilm() {
		return idFilm;
	}
	
	public void setIdFilm(Long idFilm) {
		this.idFilm = idFilm;
	}
	
	public String getNomFilm() {
		return nomFilm;
	}
	
	public void setNomFilm(String nomFilm) {
		this.nomFilm = nomFilm;
	}
	
	public Double getRateFilm() {
		return rateFilm;
	}
	
	public void setRateFilm(Double rateFilm) {
		this.rateFilm = rateFilm;
	}
	
	public Date getDateSortie() {
		return dateSortie;
	}
	
	public void setDateSortie(Date dateSortie) {
		this.dateSortie = dateSortie;
	}

	@Override
	public String toString() {
		return "Film [idFilm=" + idFilm + ", nomFilm=" + nomFilm + ", rateFilm=" + rateFilm + ", dateSortie="
				+ dateSortie + "]";
	}

	public Genre getGenre() {
		return genre;
	}

	public void setGenre(Genre genre) {
		this.genre = genre;
	}
	
	@OneToMany(mappedBy = "film", cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
	private List<Image> images;
	
	public List<Image> getImages() { 
		return images; 
	}         
	
    public void setImages(List<Image> images) { 
    	this.images = images; 
    }
    
    private String imagePath; 
	
	
}
