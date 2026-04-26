package com.eya.films.service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.http.MediaType; 
import org.springframework.http.ResponseEntity; 
import org.springframework.stereotype.Service; 
import org.springframework.web.multipart.MultipartFile;

import com.eya.films.entities.Film;
import com.eya.films.entities.Image;
import com.eya.films.repos.FilmRepository;
import com.eya.films.repos.ImageRepository; 

@Service 
public class ImageServiceImpl implements ImageService{ 
 
    @Autowired 
    ImageRepository imageRepository; 
     
    @Autowired 
    FilmRepository filmRepository;
    
    @Autowired 
    FilmService filmService; 
 
    @Override 
    public Image uplaodImage(MultipartFile file) throws IOException { 
   /*Ce code commenté est équivalent au code utilisant le design pattern Builder 
       * Image image = new Image(null, file.getOriginalFilename(),  
                         file.getContentType(), file.getBytes(), null); 
       return imageRepository.save(image);*/ 
 
        return imageRepository.save(Image.builder() 
                .name(file.getOriginalFilename()) 
                .type(file.getContentType()) 
                .image(file.getBytes()).build() ); 
    } 
 
    @Override 
    public Image getImageDetails(Long id) throws IOException{ 
        final Optional<Image> dbImage = imageRepository. findById (id); 
 
        return Image.builder() 
                .idImage(dbImage.get().getIdImage()) 
                .name(dbImage.get().getName()) 
                .type(dbImage.get().getType()) 
                .image(dbImage.get().getImage()).build() ; 
    } 
 
    @Override 
    public ResponseEntity<byte[]> getImage(Long id) throws IOException{ 
        final Optional<Image> dbImage = imageRepository. findById (id); 
 
        return ResponseEntity 
                .ok() 
                .contentType(MediaType.valueOf(dbImage.get().getType())) 
                .body(dbImage.get().getImage()); 
    } 
 
    @Override
    public void deleteImage(Long id) {
        Image img = imageRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Image not found"));

        Film film = img.getFilm();

        if (film != null) {
            film.getImages().remove(img);   // retire de la liste
            filmRepository.save(film);      // orphanRemoval => supprime en DB
        }
    }
    
    @Override
    public Image uploadImageForFilm(MultipartFile file, Long filmId) throws IOException {
        Film film = filmService.getFilm(filmId);

        Image savedImage = Image.builder()
                .name(file.getOriginalFilename())
                .type(file.getContentType())
                .image(file.getBytes())
                .film(film)
                .build();

        savedImage = imageRepository.save(savedImage);

        List<Image> images = film.getImages();
        if (images == null) images = new ArrayList<>();

        images.add(savedImage);
        film.setImages(images);

        filmService.saveFilm(film);

        return savedImage;
    }
    
   
    @Override 
    public Image uplaodImageFilm(MultipartFile file,Long idFilm)  
   throws IOException { 
     Film f = new Film(); 
     f.setIdFilm(idFilm); 
     return imageRepository.save(Image.builder() 
                   .name(file.getOriginalFilename()) 
                   .type(file.getContentType()) 
                   .image(file.getBytes()) 
                   .film(f).build() ); 
    } 
          
    @Override 
    public List<Image> getImagesParFilm(Long filId) { 
	     Film f = filmRepository.findById(filId).get(); 
	     return f.getImages(); 
    } 
 
} 
