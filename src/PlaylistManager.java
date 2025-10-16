import java.io.*;
import java.util.ArrayList;

public class PlaylistManager {
    private static final String FILE_NAME = "playlist.ser";

    // Load existing playlist (if any)
    @SuppressWarnings("unchecked")
    public static ArrayList<Song> loadPlaylist() {
        ArrayList<Song> playlist = new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            playlist = (ArrayList<Song>) ois.readObject();
            System.out.println("✅ Playlist loaded from " + FILE_NAME);
        } catch (FileNotFoundException e) {
            System.out.println("ℹ️ No saved playlist found. Starting a new one.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("⚠️ Error loading playlist: " + e.getMessage());
        }
        return playlist;
    }

    // Save playlist to file
    public static void savePlaylist(ArrayList<Song> playlist) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(playlist);
            System.out.println(" Playlist saved successfully!");
        } catch (IOException e) {
            System.out.println(" Error saving playlist: " + e.getMessage());
        }
    }
}
