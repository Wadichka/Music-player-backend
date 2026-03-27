package com.tihonov.musicPlayer.DTO;

import com.tihonov.musicPlayer.model.Playlist;
import com.tihonov.musicPlayer.model.User;
import org.springframework.stereotype.Component;

@Component
public class PlaylistMapper {

    public Playlist toPlaylist(PlaylistDTO playlistDTO, User user) {
        return new Playlist(user, playlistDTO.getTitle(), playlistDTO.getDescription());
    }
}
