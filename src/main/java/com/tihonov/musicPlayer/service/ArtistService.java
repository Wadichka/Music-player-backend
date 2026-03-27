package com.tihonov.musicPlayer.service;

import com.tihonov.musicPlayer.model.Artist;
import com.tihonov.musicPlayer.repository.ArtistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ArtistService {
    @Autowired
    ArtistRepository artistRepo;

    public ArtistService(){}
    public ArtistService(ArtistRepository bandRepo){
        this.artistRepo = bandRepo;
    }

    public Artist findById(long id) {
        return artistRepo.findById(id).orElse(null);
    }

    public List<Artist> findAll() {
        return artistRepo.findAll();
    }

    public Artist findByTitle(String title) {
        return artistRepo.findByTitle(title);
    }

    public boolean isTitlePresent(String title) {
        List<Artist> artists = findAll();
        for(Artist artist: artists) {
            if(artist.getTitle().equals(title))
                return true;
        }
        return false;
    }

    public Artist create(Artist artist) {
        if(isTitlePresent(artist.getTitle()))
            throw new RuntimeException("This artist's title already exists");
        return artistRepo.save(artist);
    }

    public void delete(Artist artist) {
        artistRepo.delete(artist);
    }
}
