package com.tihonov.musicPlayer.DTO;

import com.tihonov.musicPlayer.model.Artist;
import org.springframework.stereotype.Component;

@Component
public class ArtistMapper {

    public Artist toArtist(ArtistDTO artistDTO) {
        return new Artist(artistDTO.getTitle(), artistDTO.getYearOfCreation(), artistDTO.getParticipants(), artistDTO.getImage());
    }
}
