package com.eya.films.restcontrollers;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.eya.films.entities.Film;
import com.eya.films.entities.Image;
import com.eya.films.service.FilmService;
import com.eya.films.service.ImageService;

@RestController
@RequestMapping("/api/image")
public class ImageRestController {

	@Autowired
	ImageService imageService;

	@Autowired
	FilmService filmService;

	@PostMapping("/upload")
	public Image uploadImage(@RequestParam("image") MultipartFile file) throws IOException {
		return imageService.uplaodImage(file);
	}

	@GetMapping("/get/info/{id}")
	public Image getImageDetails(@PathVariable Long id) throws IOException {
		return imageService.getImageDetails(id);
	}

	@GetMapping("/get/{id}")
	public ResponseEntity<byte[]> getImage(@PathVariable Long id) throws IOException {
		return imageService.getImage(id);
	}

	@PostMapping(value = "/uplaodImageFilm/{idFilm}")
	public Image uploadMultiImages(@RequestParam("image") MultipartFile file, @PathVariable("idFilm") Long idFilm)
			throws IOException {
		return imageService.uplaodImageFilm(file, idFilm);
	}

	@RequestMapping(value = "/getImagesFilm/{idFilm}", method = RequestMethod.GET)
	public List<Image> getImagesFilm(@PathVariable("idFilm") Long idFilm) throws IOException {
		return imageService.getImagesParFilm(idFilm);
	}

	@DeleteMapping("/delete/{id}")
	public void deleteImage(@PathVariable Long id) {
		imageService.deleteImage(id);
	}

	@RequestMapping(value = "/uploadFS/{id}", method = RequestMethod.POST)
	public void uploadImageFS(@RequestParam("image") MultipartFile file, @PathVariable("id") Long id)
			throws IOException {
		Film f = filmService.getFilm(id);
		f.setImagePath(id + ".jpg");
		Files.write(Paths.get(System.getProperty("user.home") + "/images/" + f.getImagePath()), file.getBytes());
		filmService.saveFilm(f);
	}

	@RequestMapping(value = "/loadfromFS/{id}", method = RequestMethod.GET, produces = org.springframework.http.MediaType.IMAGE_JPEG_VALUE)
	public byte[] getImageFS(@PathVariable("id") Long id) throws IOException {
		Film f = filmService.getFilm(id);
		return Files.readAllBytes(Paths.get(System.getProperty("user.home") + "/images/" + f.getImagePath()));
	}

}