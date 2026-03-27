package com.tihonov.musicPlayer.controller;

import com.tihonov.musicPlayer.DTO.AddTrackToPlaylistDTO;
import com.tihonov.musicPlayer.DTO.DeletePlaylistDTO;
import com.tihonov.musicPlayer.DTO.PlaylistDTO;
import com.tihonov.musicPlayer.DTO.PlaylistMapper;
import com.tihonov.musicPlayer.annotation.UserFromHeaders;
import com.tihonov.musicPlayer.model.Playlist;
import com.tihonov.musicPlayer.model.User;
import com.tihonov.musicPlayer.security.JwtTokenUtil;
import com.tihonov.musicPlayer.service.PlaylistService;
import com.tihonov.musicPlayer.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/user/")
public class PlaylistController {

    @Autowired
    private PlaylistService playlistService;

    @Autowired
    private PlaylistMapper mapper;

    @Autowired
    private UserService userService;

    @Autowired
    private JwtTokenUtil tokenUtil;


    @GetMapping("/playlists")
    public ResponseEntity<List<Playlist>> getAllPlaylists(@UserFromHeaders User user) {
        System.out.println(user);
        if(user == null)
            return ResponseEntity.status(401).build();
        return ResponseEntity.ok().body(playlistService.getPlaylistsOfUser(user));
    }


    @PostMapping("/playlists")
    public ResponseEntity<Playlist> createPlaylist(@RequestHeader("Authorization") String token, @RequestBody PlaylistDTO playlistDTO) {
        if (token.startsWith("Bearer "))
            token = token.substring(7);
        Long userId = tokenUtil.extractUserIdFromToken(token);
        User user = userService.findById(userId);
        if(user == null)
            return ResponseEntity.status(401).build();
        Playlist newPlaylist = mapper.toPlaylist(playlistDTO, user);
        return ResponseEntity.ok().body(playlistService.create(newPlaylist));
    }

    @PostMapping("/playlist")
    public ResponseEntity<String> deletePlaylist(@RequestHeader("Authorization") String token, @RequestBody DeletePlaylistDTO deletePlaylistDTO) {
        long playlistId = deletePlaylistDTO.getPlaylistId();
        if (token.startsWith("Bearer "))
            token = token.substring(7);
        Long userId = tokenUtil.extractUserIdFromToken(token);
        User user = userService.findById(userId);
        Playlist playlist = playlistService.getPlaylist(playlistId);
        if(user == null || playlist == null)
            return ResponseEntity.status(401).build();
        playlistService.delete(playlist);
        return ResponseEntity.ok().body("Deleted successfully");
    }


    @GetMapping("/playlist/{playlist_id}")
    public ResponseEntity<Playlist> getPlaylist(@RequestHeader("Authorization") String token, @PathVariable long playlist_id) {
        if (token.startsWith("Bearer "))
            token = token.substring(7);
        Long userId = tokenUtil.extractUserIdFromToken(token);
        User user = userService.findById(userId);
        if(user == null)
            return ResponseEntity.status(401).build();
        Playlist playlist = playlistService.getPlaylist(playlist_id);
        if(playlist == null) {
            return ResponseEntity.status(400).build();
        }
        return ResponseEntity.ok().body(playlist);
    }

    @PostMapping("/playlist/{playlist_id}")
    public ResponseEntity<Playlist> addToPlaylist(@RequestHeader("Authorization") String token, @PathVariable long playlist_id, @RequestBody AddTrackToPlaylistDTO addTrackToPlaylistDTO) {
        long trackId = addTrackToPlaylistDTO.getTrackId();
        if (token.startsWith("Bearer "))
            token = token.substring(7);
        Long userId = tokenUtil.extractUserIdFromToken(token);
        User user = userService.findById(userId);
        if(user == null)
            return ResponseEntity.status(401).build();
        Playlist playlist = playlistService.getPlaylist(playlist_id);
        if(playlist == null) {
            return ResponseEntity.status(400).build();
        }
        return ResponseEntity.ok().body(playlistService.addToPlaylist(playlist, trackId));
    }

    @DeleteMapping("/playlist/{playlist_id}")
    public ResponseEntity<Playlist> removeFromPlaylist(@RequestHeader("Authorization") String token, @PathVariable long playlist_id, @RequestBody AddTrackToPlaylistDTO addTrackToPlaylistDTO) {
        long trackId = addTrackToPlaylistDTO.getTrackId();
        if (token.startsWith("Bearer "))
            token = token.substring(7);
        Long userId = tokenUtil.extractUserIdFromToken(token);
        User user = userService.findById(userId);
        if(user == null)
            return ResponseEntity.status(401).build();
        Playlist playlist = playlistService.getPlaylist(playlist_id);
        if(playlist == null) {
            return ResponseEntity.status(400).build();
        }
        return ResponseEntity.ok().body(playlistService.removeFromPlaylist(playlist, trackId));
    }
    /*
    @PutMapping("/user/{user_id}/playlist/{playlist_id}")
    public ResponseEntity<Playlist> updatePlaylistBody(@PathVariable long user_id, @PathVariable long playlist_id, PlaylistDTO playlistDTO) {
        User user = userService.findById(user_id);
        Playlist playlist = playlistService.getPlaylist(playlist_id);
        if(user == null || playlist == null)
            return ResponseEntity.notFound().build();
        Playlist newPlaylist = mapper.toPlaylist(playlistDTO, user);
        playlistService.updateBody(newPlaylist);
        return ResponseEntity.ok(playlist);
    }
    */
    /*
    @PutMapping("/user/{user_id}/playlist/{playlist_id}")
    public ResponseEntity<Playlist> updatePlaylistTracks(@PathVariable long user_id, @PathVariable long playlist_id, @RequestBody List<Track> tracks) {
        User user = userService.findById(user_id);
        Playlist playlist = playlistService.getPlaylist(playlist_id);
        if(user == null || playlist == null)
            return ResponseEntity.notFound().build();
        playlistService.updateTracks(playlist_id, tracks);
        return ResponseEntity.ok(playlist);
    }
     */

    @GetMapping("/playlist/favorite")
    public ResponseEntity<Playlist> getFavoritePlaylist(@RequestHeader("Authorization") String token) {
        if (token.startsWith("Bearer "))
            token = token.substring(7);
        Long userId = tokenUtil.extractUserIdFromToken(token);
        User user = userService.findById(userId);
        if(user == null)
            return ResponseEntity.status(401).build();
        return ResponseEntity.ok().body(playlistService.getFavoritePlaylist(user));
    }

    @PostMapping("/playlist/favorite")
    public ResponseEntity<Playlist> addToFavorite(@RequestHeader("Authorization") String token, @RequestBody AddTrackToPlaylistDTO addTrackToPlaylistDTO) {
        long trackId = addTrackToPlaylistDTO.getTrackId();
        if (token.startsWith("Bearer "))
            token = token.substring(7);
        Long userId = tokenUtil.extractUserIdFromToken(token);
        User user = userService.findById(userId);
        if(user == null)
            return ResponseEntity.status(401).build();
        Playlist playlist = playlistService.getFavoritePlaylist(user);
        if(playlist == null) {
            return ResponseEntity.status(404).build();
        }
        return ResponseEntity.ok().body(playlistService.addToPlaylist(playlist, trackId));
    }

    @DeleteMapping("/playlist/favorite")
    public ResponseEntity<Playlist> removeFromFavorite(@RequestHeader("Authorization") String token, @RequestBody AddTrackToPlaylistDTO addTrackToPlaylistDTO) {
        long trackId = addTrackToPlaylistDTO.getTrackId();
        if (token.startsWith("Bearer "))
            token = token.substring(7);
        Long userId = tokenUtil.extractUserIdFromToken(token);
        User user = userService.findById(userId);
        if(user == null)
            return ResponseEntity.status(401).build();
        Playlist playlist = playlistService.getFavoritePlaylist(user);
        if(playlist == null) {
            return ResponseEntity.status(404).build();
        }
        return ResponseEntity.ok().body(playlistService.removeFromPlaylist(playlist, trackId));
    }
    /*
    @PutMapping("/user/{user_id}/playlist/favorite")
    public ResponseEntity<Playlist> updateFavoritePlaylistBody(@PathVariable long user_id, PlaylistDTO playlistDTO) {
        User user = userService.findById(user_id);
        Playlist playlist = playlistService.getFavoritePlaylist(user);
        if(user == null || playlist == null)
            return ResponseEntity.notFound().build();
        Playlist newPlaylist = mapper.toPlaylist(playlistDTO, user);
        playlistService.updateBody(newPlaylist);
        return ResponseEntity.ok(playlist);
    }
    */
    /*
    @PutMapping("/user/{user_id}/playlist/favorite")
    public ResponseEntity<Playlist> updateFavoritePlaylistTracks(@PathVariable long user_id, @RequestBody List<Track> tracks) {
        User user = userService.findById(user_id);
        Playlist playlist = playlistService.getFavoritePlaylist(user);
        if(user == null || playlist == null)
            return ResponseEntity.notFound().build();
        playlistService.updateTracks(playlist.getId(), tracks);
        return ResponseEntity.ok(playlist);
    }
    */
}
