package com.tihonov.musicPlayer.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "playlists")
public class Playlist {
    @Id
    @GeneratedValue
    private long id;
    @ManyToOne
    @JoinColumn(name = "owner")
    private User owner;
    private String title;
    private String description;
    @Column(name = "favorite")
    private boolean isFavorite;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "playlist_tracks",
               joinColumns = @JoinColumn(name = "playlist_id"),
               inverseJoinColumns = @JoinColumn(name = "track_id"))
    private List<Track> tracks;

    public Playlist() {}

    public Playlist(long id, User owner, String title, String description, boolean isFavorite, List<Track> tracks) {
        this.id = id;
        this.owner = owner;
        this.title = title;
        this.description = description;
        this.isFavorite = isFavorite;
        this.tracks = tracks;
    }

    public Playlist(long id, User owner, String title, String description) {
        this.id = id;
        this.owner = owner;
        this.title = title;
        this.description = description;
    }

    public Playlist(User owner, String title, String description) {
        this.owner = owner;
        this.title = title;
        this.description = description;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public User getOwner() {
        return owner;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean getFavorite() {
        return isFavorite;
    }

    public void setFavorite(boolean favorite) {
        isFavorite = favorite;
    }

    public List<Track> getTracks() {
        return tracks;
    }

    public void setTracks(List<Track> tracks) {
        this.tracks = tracks;
    }

    public void addTrack(Track track) {
        tracks.add(track);
    }

    public void removeTrack(Track track) {
        tracks.remove(track);
    }
}
