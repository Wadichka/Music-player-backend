package com.tihonov.musicPlayer.controller;

import com.tihonov.musicPlayer.DTO.AlbumDTO;
import com.tihonov.musicPlayer.DTO.AlbumMapper;
import com.tihonov.musicPlayer.model.Album;
import com.tihonov.musicPlayer.model.Artist;
import com.tihonov.musicPlayer.model.Track;
import com.tihonov.musicPlayer.service.AlbumService;
import com.tihonov.musicPlayer.service.ArtistService;
import com.tihonov.musicPlayer.service.TrackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class AlbumController {

    @Autowired
    private AlbumService albumService;

    @Autowired
    private AlbumMapper mapper;

    @Autowired
    private ArtistService artistService;

    @GetMapping("/artist/{id}/albums")
    public ResponseEntity<List<Album>> getAlbumsOfArtist(@PathVariable long id) {
        Artist artist = artistService.findById(id);
        return ResponseEntity.ok().body(albumService.getAlbumsOfArtist(artist));
    }

    @PostMapping("/artist/{id}/albums")
    public ResponseEntity<Album> createAlbum(@PathVariable long id, @RequestBody AlbumDTO albumDTO) {
        if(artistService.findById(id) == null || albumDTO.getArtistId() != id)
            return ResponseEntity.status(400).build();
        if(albumDTO.getTitle().isEmpty() || albumDTO.getTitle() == null)
            return ResponseEntity.status(400).build();
        if(albumDTO.getRelease_year() < 1600 || albumDTO.getRelease_year() > 2025)
            return ResponseEntity.status(400).build();
        Album album = mapper.toAlbum(albumDTO);
        return ResponseEntity.ok().body(albumService.create(album));
    }

    @DeleteMapping("/artist/{id}/albums")
    public ResponseEntity<String> deleteAlbum(@PathVariable long id, @RequestBody long albumId) {
        if(artistService.findById(id) == null)
            return ResponseEntity.notFound().build();
        Album album = albumService.findById(albumId);
        if(album == null)
            return ResponseEntity.status(400).build();
        albumService.delete(album);
        return ResponseEntity.ok().body("Deleted successfully");
    }

    @GetMapping("/album/{id}")
    public ResponseEntity<Album> getTracksOfAlbum(@PathVariable long id) {
        return ResponseEntity.ok().body(albumService.findById(id));
    }

}
