package com.tihonov.musicPlayer.model;


import jakarta.persistence.*;

@Entity
@Table(name = "artists")
public class Artist {
    @Id
    @GeneratedValue
    private long id;
    private String title;
    @Column(name = "year_of_creation")
    private int yearOfCreation;
    private String participants;
    private String image;

    public Artist() {
    }

    public Artist(String title, int yearOfCreation, String participants, String image) {
        this.title = title;
        this.yearOfCreation = yearOfCreation;
        this.participants = participants;
        this.image = image;
    }

    public Artist(long id, String title, int yearOfCreation, String participants, String image) {
        this.id = id;
        this.title = title;
        this.yearOfCreation = yearOfCreation;
        this.participants = participants;
        this.image = image;
    }

    public long getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getYearOfCreation() {
        return yearOfCreation;
    }

    public void setYearOfCreation(int yearOfCreation) {
        this.yearOfCreation = yearOfCreation;
    }

    public String getParticipants() {
        return participants;
    }

    public void setParticipants(String participants) {
        this.participants = participants;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }
}
