package com.tihonov.musicPlayer.controller;

import com.tihonov.musicPlayer.DTO.TrackDTO;
import com.tihonov.musicPlayer.DTO.TrackMapper;
import com.tihonov.musicPlayer.model.*;
import com.tihonov.musicPlayer.service.AlbumService;
import com.tihonov.musicPlayer.service.ArtistService;
import com.tihonov.musicPlayer.service.TrackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class TrackController {

    @Autowired
    private TrackService trackService;

    @Autowired
    private TrackMapper mapper;

    @Autowired
    private AlbumService albumService;

    @Autowired
    private ArtistService artistService;

    @GetMapping("/tracks")
    public ResponseEntity<List<Track>> getAllTracks() {
        return ResponseEntity.ok().body(trackService.findAll());
    }

    @PostMapping("/tracks")
    public ResponseEntity<Track> createTrack(@RequestBody TrackDTO trackDTO) {
        Track track = mapper.toTrack(trackDTO);
        return ResponseEntity.ok().body(trackService.createTrack(track));
    }


    @GetMapping("/artist/{id}/tracks")
    public ResponseEntity<List<Track>> getTracksOfArtist(@PathVariable long id) {
        Artist artist = artistService.findById(id);
        return ResponseEntity.ok().body(trackService.getTracksOfArtist(artist));
    }

    @GetMapping("/album/{id}/tracks")
    public ResponseEntity<List<Track>> getTracksOfAlbum(@PathVariable long id) {
        Album album = albumService.findById(id);
        return ResponseEntity.ok().body(trackService.getTracksOfAlbum(album));
    }

    @PostMapping("/album/{id}/tracks")
    public ResponseEntity<Track> addTrackToAlbum(@PathVariable long id, @RequestBody TrackDTO trackDTO) {
        Album album = albumService.findById(id);
        if(album == null)
            return ResponseEntity.notFound().build();
        Track track = mapper.toTrack(trackDTO);
        if(!track.getAlbum().equals(album))
            return ResponseEntity.status(400).build();
        if(track.getTitle().isEmpty() || track.getTitle() == null)
            return ResponseEntity.status(400).build();
        if(track.getDuration() < 1)
            return ResponseEntity.status(400).build();
        return ResponseEntity.ok().body(trackService.addTrack(track));
    }

    @DeleteMapping("/album/{id}/tracks")
    public ResponseEntity<String> removeTrackFromAlbum(@PathVariable long id, @RequestBody TrackDTO trackDTO) {
        Album album = albumService.findById(id);
        if(album == null)
            return ResponseEntity.notFound().build();
        Track track = mapper.toTrack(trackDTO);
        if(!track.getAlbum().equals(album))
            return ResponseEntity.status(400).build();
        if(track.getTitle().isEmpty() || track.getTitle() == null)
            return ResponseEntity.status(400).build();
        if(track.getDuration() < 1)
            return ResponseEntity.status(400).build();
        trackService.removeTrack(track);
        return ResponseEntity.ok().body("Track removed successfully");
    }
}
