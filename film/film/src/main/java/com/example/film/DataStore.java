package com.example.film;

import java.util.ArrayList;
import java.util.List;

public class DataStore {
    public static List<User> users = new ArrayList<>();
    public static List<Film> films = new ArrayList<>();

    static {
        films.add(new Film("Oppenheimer", "The story of American scientist J. Robert Oppenheimer.", 8.4, "Drama/History", "Director: Christopher Nolan"));
        films.add(new Film("Spider-Man: Across the Spider-Verse", "Miles Morales catapults across the Multiverse.", 8.6, "Animation", "Smooth 2D/3D Style"));
        films.add(new Film("Dune: Part Two", "Paul Atreides unites with Chani and the Fremen.", 8.8, "Sci-Fi", "Epic Cinematography"));
        films.add(new Film("The Dark Knight", "Batman faces the Joker in Gotham City.", 9.0, "Action/Crime", "Director: Christopher Nolan"));
        films.add(new Film("Avatar: The Way of Water", "Jake Sully fights for survival in Pandora once again.", 7.7, "Sci-Fi", "Stunning VFX"));
        films.add(new Film("Barbie", "Barbie and Ken explore the real world after leaving Barbieland.", 7.0, "Comedy/Fantasy", "Director: Greta Gerwig"));
        films.add(new Film("John Wick: Chapter 4", "John Wick uncovers a path to defeating the High Table.", 7.8, "Action", "Elite Fight Choreography"));
        films.add(new Film("Guardians of the Galaxy Vol. 3", "The Guardians rally to save Rocket's life.", 8.0, "Action/Sci-Fi", "Marvel Studios"));
        films.add(new Film("Killers of the Flower Moon", "Crime drama about murders of the Osage tribe.", 7.7, "Crime/Drama", "Director: Martin Scorsese"));
        films.add(new Film("Mission: Impossible – Dead Reckoning Part One", "Ethan Hunt battles a powerful AI threat.", 7.7, "Action/Thriller", "Tom Cruise Stunts"));
        films.add(new Film("Poor Things", "A woman brought back to life explores the world.", 8.3, "Drama/Fantasy", "Director: Yorgos Lanthimos"));
        films.add(new Film("Wonka", "Young Willy Wonka pursues his dreams of chocolate greatness.", 7.2, "Adventure/Comedy", "Musical Elements"));
        films.add(new Film("Godzilla Minus One", "Post-war Japan faces the threat of Godzilla.", 8.4, "Action/Monster", "Practical FX"));
        films.add(new Film("The Marvels", "Carol Danvers teams up with Kamala Khan and Monica Rambeau.", 6.0, "Action/Sci-Fi", "Marvel Cinematic Universe"));
        films.add(new Film("Napoleon", "Epic biopic of Napoleon Bonaparte’s rise and fall.", 6.6, "Drama/History", "Director: Ridley Scott"));
        films.add(new Film("Five Nights at Freddy's", "Security guard faces killer animatronics overnight.", 5.5, "Horror", "Video Game Adaptation"));
        films.add(new Film("Elemental", "Fire and water personalities collide in a city of elements.", 7.0, "Animation/Romance", "Pixar"));
        films.add(new Film("The Creator", "A war between humans and AI decides the planet’s fate.", 7.2, "Sci-Fi/Action", "Original Concept"));

    }
}