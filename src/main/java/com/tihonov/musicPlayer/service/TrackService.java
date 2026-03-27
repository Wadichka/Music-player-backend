package com.tihonov.musicPlayer.service;

import com.tihonov.musicPlayer.model.Album;
import com.tihonov.musicPlayer.model.Artist;
import com.tihonov.musicPlayer.model.Track;
import com.tihonov.musicPlayer.repository.AlbumRepository;
import com.tihonov.musicPlayer.repository.TrackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TrackService {

    @Autowired
    private TrackRepository trackRepository;

    @Autowired
    private AlbumRepository albumRepository;

    public Track findById(long id) {
        return trackRepository.findById(id).get();
    }

    public List<Track> findAll() {
        return trackRepository.findAll();
    }

    public List<Track> getTracksOfAlbum(Album album) {
        return trackRepository.findByAlbum(album);
    }

    public List<Track> getTracksOfArtist(Artist artist) {
        List<Album> albums = albumRepository.findByArtistId(artist.getId());
        List<Track> tracks = new ArrayList<>();
        for(Album album: albums) {
            List<Track> tracksOfThisAlbum = trackRepository.findByAlbum(album);
            tracks.addAll(tracksOfThisAlbum);
        }
        return tracks;
    }

    public Track addTrack(Track track) {
        return trackRepository.save(track);
    }

    public void removeTrack(Track track) {
        trackRepository.delete(track);
    }

    public Track createTrack(Track track) {
        if(albumRepository.findById(track.getAlbum().getId()).orElse(null) == null)
            throw new RuntimeException();
        return trackRepository.save(track);
    }


}
