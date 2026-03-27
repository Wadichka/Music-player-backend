package com.tihonov.musicPlayer.service;

import com.tihonov.musicPlayer.model.Album;
import com.tihonov.musicPlayer.model.Artist;
import com.tihonov.musicPlayer.model.Track;
import com.tihonov.musicPlayer.repository.AlbumRepository;
import com.tihonov.musicPlayer.repository.TrackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class AlbumService {

    @Autowired
    private AlbumRepository albumRepository;

    @Autowired
    private TrackRepository trackRepository;

    public Album findById(long id) {
        return albumRepository.findById(id).orElse(null);
    }

    public List<Album> findAll() {
        return albumRepository.findAll();
    }

    public List<Album> getAlbumsOfArtist(Artist artist) {
        return albumRepository.findByArtistId(artist.getId());
    }

    public boolean isTitlePresent(String title) {
        List<Album> albums = findAll();
        for(Album album: albums) {
            if(album.getTitle().equals(title))
                return true;
        }
        return false;
    }

    public Album create(Album album) {
        System.out.println("#########################");
        System.out.println(album.getTitle());
        System.out.println("#########################");
        if(isTitlePresent(album.getTitle()))
            throw new RuntimeException("This album's title already exists");
        return albumRepository.save(album);
    }

    public void delete(Album album) {
        albumRepository.delete(album);
    }
}
