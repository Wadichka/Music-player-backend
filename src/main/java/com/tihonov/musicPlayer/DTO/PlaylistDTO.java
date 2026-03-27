package com.tihonov.musicPlayer.DTO;

public class PlaylistDTO {

    private String title;
    private String description = "whatever";

    public PlaylistDTO() {}

    public PlaylistDTO(String title, String description) {
        this.title = title;
        this.description = description;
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
}
