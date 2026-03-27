package com.tihonov.musicPlayer.DTO;

public class AddTrackToPlaylistDTO {

    private long trackId;

    public AddTrackToPlaylistDTO(long trackId) {
        this.trackId = trackId;
    }

    public AddTrackToPlaylistDTO() {
    }

    public long getTrackId() {
        return trackId;
    }

    public void setTrackId(long trackId) {
        this.trackId = trackId;
    }
}
