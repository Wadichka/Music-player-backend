package com.tihonov.musicPlayer.model;


import jakarta.persistence.*;

@Entity
@Table(name = "tracks")
public class Track {
    @Id
    @GeneratedValue
    private long id;
    @ManyToOne
    @JoinColumn(name = "album")
    private Album album;
    private String title;
    @Column(name = "explicit")
    private boolean isExplicit;
    private int duration;
    private String audio;
    private String image;

    public Track() {
    }

    public Track(Album album, String title, boolean isExplicit, int duration, String audio, String image) {
        this.album = album;
        this.title = title;
        this.isExplicit = isExplicit;
        this.duration = duration;
        this.audio = audio;
        this.image = image;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Album getAlbum() {
        return album;
    }

    public void setAlbum(Album album) {
        this.album = album;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean getExplicit() {
        return isExplicit;
    }

    public void setExplicit(boolean explicit) {
        isExplicit = explicit;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public String getAudio() {
        return audio;
    }

    public void setAudio(String audio) {
        this.audio = audio;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }
}
