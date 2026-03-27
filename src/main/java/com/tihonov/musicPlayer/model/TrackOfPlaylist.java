package com.tihonov.musicPlayer.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "track_of_playlist")
public class TrackOfPlaylist {
    @Id
    @GeneratedValue
    private long id;
    private long track;
    private long playlist;


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getTrack() {
        return track;
    }

    public void setTrack(long track) {
        this.track = track;
    }

    public long getPlaylist() {
        return playlist;
    }

    public void setPlaylist(long playlist) {
        this.playlist = playlist;
    }
}
