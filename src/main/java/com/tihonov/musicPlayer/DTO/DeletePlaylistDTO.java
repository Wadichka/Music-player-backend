package com.tihonov.musicPlayer.DTO;

public class DeletePlaylistDTO {

    private long playlistId;

    public DeletePlaylistDTO() {
    }

    public DeletePlaylistDTO(long playlistId) {
        this.playlistId = playlistId;
    }

    public long getPlaylistId() {
        return playlistId;
    }

    public void setPlaylistId(long playlistId) {
        this.playlistId = playlistId;
    }
}
