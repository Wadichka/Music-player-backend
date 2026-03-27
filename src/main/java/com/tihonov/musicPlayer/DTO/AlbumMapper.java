package com.tihonov.musicPlayer.DTO;

import com.tihonov.musicPlayer.model.Album;
import com.tihonov.musicPlayer.model.Artist;
import com.tihonov.musicPlayer.repository.ArtistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class AlbumMapper {

    @Autowired
    ArtistRepository artistRepository;

    public Album toAlbum(AlbumDTO albumDTO) {
        Artist artist = artistRepository.findById(albumDTO.getArtistId()).orElse(null);
        return new Album(artist, albumDTO.getTitle(), albumDTO.getRelease_year(), albumDTO.getDescription());
    }
}
