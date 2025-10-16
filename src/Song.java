import java.io.Serializable;

public class Song implements Serializable {
    private static final long serialVersionUID = 1L;
    private String title;
    private String artist;
    private double duration; // in minutes

    public Song(String title, String artist, double duration) {
        this.title = title;
        this.artist = artist;
        this.duration = duration;
    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public double getDuration() {
        return duration;
    }

    @Override
    public String toString() {
        return String.format("%-20s | %-15s | %.2f mins", title, artist, duration);
    }
}

