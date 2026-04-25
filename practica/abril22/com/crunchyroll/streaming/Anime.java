package practica.abril22.com.crunchyroll.streaming;

import java.util.Objects;

public class Anime implements Comparable<Anime> {
    private String title;
    private String genre;
    private int priorityLevel;

    public Anime(String title, String genre, int priorityLevel) {
        this.title = title;
        this.genre = genre;
        this.priorityLevel = priorityLevel;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public int getPriorityLevel() {
        return priorityLevel;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setPriorityLevel(int priorityLevel) {
        this.priorityLevel = priorityLevel;
    }

    @Override
    public int compareTo(Anime other) {
        // Prioridad más baja = mayor importancia
        return Integer.compare(this.priorityLevel, other.priorityLevel);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Anime anime = (Anime) obj;
        return Objects.equals(title, anime.title) &&
                Objects.equals(genre, anime.genre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, genre);
    }

    @Override
    public String toString() {
        return title + " (Priority: " + priorityLevel + ")";
    }
}
