package com.pluralsight.model;

public class Shows {
    private String title;
    private String genre;
    private int episodes;
    private int seasons;

    public Shows(String title, String genre, int episodes, int seasons) {
        this.title = title;
        this.genre = genre;
        this.episodes = episodes;
        this.seasons = seasons;
    }

    public int getSeasons() {
        return seasons;
    }

    public void setSeasons(int seasons) {
        this.seasons = seasons;
    }

    public int getEpisodes() {
        return episodes;
    }

    public void setEpisodes(int episodes) {
        this.episodes = episodes;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
