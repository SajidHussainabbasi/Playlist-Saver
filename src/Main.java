/*
🎵 Playlist Saver
Concepts: Object Serialization, Deserialization, ArrayList

Create a Song class with title, artist, and duration.
Allow the user to add multiple songs to a playlist (ArrayList<Song>).
Serialize the playlist into playlist.ser.
On program start, deserialize and show the last saved playlist.

 */

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Song> playlist = PlaylistManager.loadPlaylist();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n🎵 Playlist Manager");
            System.out.println("1. View Playlist");
            System.out.println("2. Add Song");
            System.out.println("3. Save & Exit");
            System.out.print("Choose option: ");

            int choice = -1;

            try {
                choice = sc.nextInt();
                sc.nextLine(); // consume newline
            } catch (InputMismatchException e) {
                System.out.println("⚠️ Invalid input! Please enter a number (1–3).");
                sc.nextLine(); // clear the invalid input
                continue; // restart loop
            }

            switch (choice) {
                case 1:
                    System.out.println("\n--- Current Playlist ---");
                    if (playlist.isEmpty()) {
                        System.out.println("No songs in playlist.");
                    } else {
                        for (int i = 0; i < playlist.size(); i++) {
                            System.out.println((i + 1) + ". " + playlist.get(i));
                        }
                    }
                    break;

                case 2:
                    System.out.print("Enter title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter artist: ");
                    String artist = sc.nextLine();

                    double duration = 0;
                    while (true) {
                        System.out.print("Enter duration (in minutes): ");
                        try {
                            duration = Double.parseDouble(sc.nextLine());
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println(" Please enter a valid number for duration.");
                        }
                    }

                    playlist.add(new Song(title, artist, duration));
                    System.out.println("🎶 Song added!");
                    break;

                case 3:
                    PlaylistManager.savePlaylist(playlist);
                    System.out.println("👋 Goodbye! from Playlist Manager\nMade By Sajid Hussain");
                    sc.close();
                    return;

                default:
                    System.out.println(" Invalid choice! Please select 1, 2, or 3.");
            }
        }
    }
}
