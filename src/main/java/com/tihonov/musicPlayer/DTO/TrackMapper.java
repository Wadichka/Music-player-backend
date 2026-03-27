package com.tihonov.musicPlayer.DTO;

import com.tihonov.musicPlayer.DTO.TrackDTO;
import com.tihonov.musicPlayer.model.Album;
import com.tihonov.musicPlayer.model.Track;
import com.tihonov.musicPlayer.service.AlbumService;
import com.tihonov.musicPlayer.service.TrackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class TrackMapper {

    @Autowired
    AlbumService albumService;
    public Track toTrack(TrackDTO trackDTO) {
        Album album = albumService.findById(trackDTO.getAlbumId());
        return new Track(album, trackDTO.getTitle(), trackDTO.getExplicit(), trackDTO.getDuration(), trackDTO.getAudio(), trackDTO.getImage());
    }
}
