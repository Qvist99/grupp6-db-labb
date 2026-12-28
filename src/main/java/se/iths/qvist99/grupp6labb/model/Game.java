package se.iths.qvist99.grupp6labb.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "games")
public class Game {

    @Id
    private String id;

    private String title;
    private String genre;
    private Integer releaseYear;
    private Boolean multiplayer;

    public Game() {
    }

    public Game(String title, String genre,
                Integer releaseYear, Boolean multiplayer) {
        this.title = title;
        this.genre = genre;
        this.releaseYear = releaseYear;
        this.multiplayer = multiplayer;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public Integer getReleaseYear() {
        return releaseYear;
    }

    public Boolean getMultiplayer() {
        return multiplayer;
    }
    @Override
    public String toString() {
        return "Game{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", genre='" + genre + '\'' +
                ", releaseYear=" + releaseYear +
                ", multiplayer=" + multiplayer +
                '}';
    }
}