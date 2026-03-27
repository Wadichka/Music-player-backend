package com.tihonov.musicPlayer.model;


import jakarta.persistence.*;

@Entity
@Table(name = "albums")
public class Album {
    @Id
    @GeneratedValue
    private long id;
    @ManyToOne
    @JoinColumn(name = "artist")
    private Artist artist;
    private String title;
    @Column(name = "release_year")
    private int releaseYear;
    private String description;

    public Album() {
    }

    public Album(Artist artist, String title, int releaseYear, String description) {
        this.artist = artist;
        this.title = title;
        this.releaseYear = releaseYear;
        this.description = description;
    }

    public Album(long id, Artist artist, String title, int releaseYear, String description) {
        this.id = id;
        this.artist = artist;
        this.title = title;
        this.releaseYear = releaseYear;
        this.description = description;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Artist getArtist() {
        return artist;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(int releaseYear) {
        this.releaseYear = releaseYear;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Album{" +
                "id=" + id +
                ", artist=" + artist +
                ", title='" + title + '\'' +
                ", releaseYear=" + releaseYear +
                ", description='" + description + '\'' +
                '}';
    }
}
