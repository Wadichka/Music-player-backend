package com.tihonov.musicPlayer.controller;

import com.tihonov.musicPlayer.DTO.ArtistDTO;
import com.tihonov.musicPlayer.DTO.ArtistMapper;
import com.tihonov.musicPlayer.model.Album;
import com.tihonov.musicPlayer.model.Artist;
import com.tihonov.musicPlayer.service.ArtistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class ArtistController {

    @Autowired
    private ArtistService artistService;

    @Autowired
    private ArtistMapper mapper;

    @GetMapping("/artists")
    public ResponseEntity<List<Artist>> getAllArtists() {
        return ResponseEntity.ok().body(artistService.findAll());
    }

    @PostMapping("/artists")
    public ResponseEntity<Artist> createArtist(@RequestBody ArtistDTO artistDTO) {
        if(artistDTO.getTitle().isEmpty() || artistDTO.getTitle() == null)
            return ResponseEntity.status(400).build();
        if(artistDTO.getParticipants().isEmpty() || artistDTO.getParticipants() == null)
            return ResponseEntity.status(400).build();
        if(artistDTO.getYearOfCreation() < 1500 || artistDTO.getYearOfCreation() > 2025)
            return ResponseEntity.status(400).build();
        Artist artist = mapper.toArtist(artistDTO);
        return ResponseEntity.ok().body(artistService.create(artist));
    }

    @DeleteMapping("/artists")
    public ResponseEntity<String> deleteArtist(@RequestBody long id) {
        Artist artist = artistService.findById(id);
        if(artist == null)
            return ResponseEntity.status(400).build();
        artistService.delete(artist);
        return ResponseEntity.ok().body("Deleted successfully");
    }


    @GetMapping("/artist/{id}")
    public ResponseEntity<Artist> getArtist(@PathVariable long id) {
        return ResponseEntity.ok().body(artistService.findById(id));
    }
}
