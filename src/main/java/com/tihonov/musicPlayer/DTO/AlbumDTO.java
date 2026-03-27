package com.tihonov.musicPlayer.DTO;

public class AlbumDTO {

    private long artistId;
    private String title;
    private int release_year;
    private String description;

    public AlbumDTO() {
    }

    public AlbumDTO(long artistId, String title, int release_year, String description) {
        this.artistId = artistId;
        this.title = title;
        this.release_year = release_year;
        this.description = description;
    }

    public long getArtistId() {
        return artistId;
    }

    public void setArtistId(long artistId) {
        this.artistId = artistId;
    }



    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getRelease_year() {
        return release_year;
    }

    public void setRelease_year(int release_year) {
        this.release_year = release_year;
    }
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
