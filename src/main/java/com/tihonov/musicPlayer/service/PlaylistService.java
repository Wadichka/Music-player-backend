package com.tihonov.musicPlayer.service;

import com.tihonov.musicPlayer.model.Playlist;
import com.tihonov.musicPlayer.model.Track;
import com.tihonov.musicPlayer.model.TrackOfPlaylist;
import com.tihonov.musicPlayer.model.User;
import com.tihonov.musicPlayer.repository.PlaylistRepository;
import com.tihonov.musicPlayer.repository.TrackOfPlaylistRepository;
import com.tihonov.musicPlayer.repository.TrackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class PlaylistService {

    @Autowired
    private PlaylistRepository playlistRepository;

    @Autowired
    private TrackRepository trackRepository;

    @Autowired
    private TrackOfPlaylistRepository trackOfPlaylistRepository;

    public List<Playlist> getPlaylistsOfUser(User user) {
        return playlistRepository.findByOwner(user);
    }

    public boolean isFavorite(Playlist playlist) {
        return playlist.getFavorite();
    }

    public Playlist getPlaylist(long id) {
        return playlistRepository.findById(id).orElse(null);
    }

    public Playlist getFavoritePlaylist(User user) {
        List<Playlist> playlists = getPlaylistsOfUser(user);
        Playlist favoritePlaylist = null;
        for(Playlist playlist: playlists) {
            if(isFavorite(playlist))
                favoritePlaylist = playlist;
        }
        return favoritePlaylist;
    }

    public boolean isTitlePresent(User user, String title) {
        List<Playlist> playlists = getPlaylistsOfUser(user);
        for (Playlist playlist: playlists) {
            if(Objects.equals(playlist.getTitle(), title)) return true;
        }
        return false;
    }

    public Playlist create(Playlist playlist) {
        if(Objects.equals(playlist.getTitle(), "") || playlist.getTitle() == null) {
            throw new RuntimeException("Title must be not empty");
        }
        if(isTitlePresent(playlist.getOwner(), playlist.getTitle())) {
            throw new RuntimeException("This playlist's title already exists");
        }
        return playlistRepository.save(playlist);
    }

    public void delete(Playlist playlist) {
        if(isFavorite(playlist))
            throw new RuntimeException("You can't delete your favorite playlist");
        for (int i = playlist.getTracks().size() - 1; i > -1; i--) {
            playlist.removeTrack(playlist.getTracks().get(i));
        }
        playlistRepository.delete(playlist);
    }

//    public void updateBody(Playlist updatedPlaylist) {
//        Long playlistId = updatedPlaylist.getId();
//        Playlist oldPlaylist = playlistRepository.findById(playlistId).orElse(null);
//        if(oldPlaylist == null)
//            throw new RuntimeException("There is no such playlist that you want to update!");
//        oldPlaylist.setTitle(updatedPlaylist.getTitle());
//        oldPlaylist.setDescription(updatedPlaylist.getDescription());
//        playlistRepository.save(oldPlaylist);
//    }
//
//    public void updateTracks(long playlistId, List<Track> updatedTracks) {
//        for(Track track: updatedTracks) {
//            if(trackRepository.findById(track.getId()).orElse(null) == null)
//                throw new RuntimeException("This track does not exist");
//        }
//
//        List<Track> oldTracks = trackOfPlaylistRepository.findByPlaylist(playlistId);
//        if(oldTracks.size() > updatedTracks.size()) {
//            List<Track> tracksForRemove = oldTracks.stream()
//                    .filter(track -> !updatedTracks.contains(track))
//                    .toList();
//            for(Track track: tracksForRemove) {
//                Long entityId = trackOfPlaylistRepository.findByPlaylistAndTrack(playlistId, track.getId());
//                TrackOfPlaylist entity = trackOfPlaylistRepository.findById(entityId).get();
//                trackOfPlaylistRepository.delete(entity);
//            }
//            return;
//        }
//        for (Track updatedTrack : updatedTracks) {
//            long updatedTrackId = updatedTrack.getId();
//            if (!oldTracks.contains(updatedTrack)) {
//                TrackOfPlaylist entity = new TrackOfPlaylist();
//                entity.setPlaylist(playlistId);
//                entity.setTrack(updatedTrackId);
//                trackOfPlaylistRepository.save(entity);
//            }
//        }
//    }

    public void update(Playlist newPlaylist) {
        playlistRepository.save(newPlaylist);
    }

    public Playlist addToPlaylist(Playlist playlist, long trackId) {
        Track track = trackRepository.findById(trackId).orElse(null);
        if(track == null)
            throw new RuntimeException("This track does not exist");
        if(playlist.getTracks().contains(track))
            throw new RuntimeException("This track already exists in your playlist");
        playlist.addTrack(track);
        playlistRepository.save(playlist);
        return playlist;
    }

    public Playlist removeFromPlaylist(Playlist playlist, long trackId) {
        Track track = trackRepository.findById(trackId).orElse(null);
        if(track == null)
            throw new RuntimeException("This track does not exist");
        if(!playlist.getTracks().contains(track))
            throw new RuntimeException("There is no such track in this playlist");
        playlist.removeTrack(track);
        playlistRepository.save(playlist);
        return playlist;
    }
}
