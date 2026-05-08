package com.pluralsight.model;

public class Anime {
    private String title;
    private String genre;
    private int episodes;
    private int seasons;

    public Anime(String title, String genre, int episodes, int seasons) {
        this.title = title;
        this.genre = genre;
        this.episodes = episodes;
        this.seasons = seasons;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getEpisodes() {
        return episodes;
    }

    public void setEpisodes(int episodes) {
        this.episodes = episodes;
    }

    public int getSeasons() {
        return seasons;
    }

    public void setSeasons(int seasons) {
        this.seasons = seasons;
    }
}
