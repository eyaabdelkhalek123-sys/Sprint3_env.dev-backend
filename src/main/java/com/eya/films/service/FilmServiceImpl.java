package com.eya.films.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.eya.films.entities.Film;
import com.eya.films.entities.Genre;
import com.eya.films.entities.Image;
import com.eya.films.repos.FilmRepository;
import com.eya.films.repos.ImageRepository;

@Service
public class FilmServiceImpl implements FilmService{
	
	@Autowired
	FilmRepository filmRepository;
	
	@Autowired
	ImageRepository imageRepository;

	@Override
	public Film saveFilm(Film f) {
		return filmRepository.save(f);
	}
	
	@Override
	public Film updateFilm(Film f) {
	    Film existingFilm = filmRepository.findById(f.getIdFilm())
	        .orElseThrow(() -> new RuntimeException("Film not found"));

	    // Mettre à jour SEULEMENT les champs de base
	    existingFilm.setNomFilm(f.getNomFilm());
	    existingFilm.setRateFilm(f.getRateFilm());
	    existingFilm.setDateSortie(f.getDateSortie());
	    existingFilm.setGenre(f.getGenre());
	    // NE JAMAIS modifier les images ici

	    return filmRepository.save(existingFilm);
	}

	@Override
	public void deleteFilm(Film f) {
		filmRepository.delete(f);
	}

	@Override
	public void deleteFilmById(Long id) {
		filmRepository.deleteById(id);
	}
	
	/*@Override
	public void deleteFilmById(Long id) {
	    // Supprimer d'abord les images liées
	    Film film = filmRepository.findById(id).orElseThrow();
	    List<Image> images = film.getImages();
	    if (images != null && !images.isEmpty()) {
	        imageRepository.deleteAll(images);
	    }
	    filmRepository.deleteById(id);
	}*/

	@Override 
	public Film getFilm(Long id) { 
		return filmRepository.findById(id).get(); 
	} 
	 
	@Override 
	public List<Film> getAllFilms() { 
		return filmRepository.findAll(); 
	}

	@Override
	public List<Film> findByNomFilm(String nom) {
		return filmRepository.findByNomFilm(nom);
	}

	@Override
	public List<Film> findByNomFilmContains(String nom) {
		return filmRepository.findByNomFilmContains(nom);
	}

	@Override
	public List<Film> findByNomRate(String nom, Double rate) {
		return filmRepository.findByNomRate(nom,rate);
	}

	@Override
	public List<Film> findByGenre(Genre genre) {
		return filmRepository.findByGenre(genre);
	}

	@Override
	public List<Film> findByGenreIdGen(Long id) {
		return filmRepository.findByGenreIdGen(id);
	}

	@Override 
	public List<Film> findByOrderByNomFilmAsc() {
		return filmRepository.findByOrderByNomFilmAsc();
	}

	@Override
	public List<Film> trierFilmsNomsRate() {
		return filmRepository.trierFilmsNomsRate();
	}
	
	@Override
	public void uploadImageFS(MultipartFile file, Long idFilm) throws IOException {

	    Film film = filmRepository.findById(idFilm)
	            .orElseThrow(() -> new RuntimeException("Film introuvable"));

	    String fileName = file.getOriginalFilename();
	    String uploadDir = System.getProperty("user.home") + "/images/";

	    Path path = Paths.get(uploadDir);
	    if (!Files.exists(path)) {
	        Files.createDirectories(path);
	    }

	    Files.copy(file.getInputStream(),
	            path.resolve(fileName),
	            StandardCopyOption.REPLACE_EXISTING);

	    film.setImagePath(fileName);
	    filmRepository.save(film);
	}
	
}
