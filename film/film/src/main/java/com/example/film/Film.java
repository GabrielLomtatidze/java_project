package com.example.film;

public class Film {
    private String name, description, genre, info;
    private double rating;

    public Film(String name, String description, double rating, String genre, String info) {
        this.name = name;
        this.description = description;
        this.rating = rating;
        this.genre = genre;
        this.info = info;
    }

    @Override
    public String toString() {
        return name + " (" + rating + " ★)\nGenre: " + genre + " | " + info + "\n" + description;
    }
}