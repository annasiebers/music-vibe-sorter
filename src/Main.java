import java.io.IOException;
import java.util.List;
import java.util.Scanner;

/**
 * Loads tracks from a text file and provides a menu to tag vibes,
 * filter songs, and export the filtered playlists.
 */

public class Main {
    private static final String TRACKS_FILE = "tracks.txt";

    public static void main(String[] args) {
        PlaylistManager manager = new PlaylistManager();

        try {
            manager.loadTracks(TRACKS_FILE);
            System.out.println("Loaded " + manager.getSongs().size() + " tracks from " + TRACKS_FILE + ".");
        } catch (IOException e) {
            System.out.println("Could not read" + TRACKS_FILE + ": " + e.getMessage());
            return;
        }

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;

            while (running) {
                printMenu();
                String choice = scanner.nextLine().trim();

                switch (choice) {
                    case "1":
                        viewAllSongs(manager);
                        break;
                    case "2":
                        assignVibe(manager, scanner);
                        break;
                    case "3":
                        filterSongs(manager, scanner);
                        break;
                    case "4":
                        exportPlaylist(manager, scanner);
                        break;
                    case "5":
                        running = false;
                        System.out.println("Exiting.");
                        break;
                    default:
                        System.out.println("Invalid choice. Please enter 1 through 5.");
                        break;
                }
            }
        }
    }

    public static void printMenu() {
        System.out.println("\n--- Music Vibe Sorter Menu ---");
        System.out.println("1. View all songs");
        System.out.println("2. Assign a vibe to a song");
        System.out.println("3. Filter songs by vibe");
        System.out.println("4. Export filtered list to a .txt file");
        System.out.println("5. Quit");
        System.out.print("Enter choice: ");
    }

    public static void viewAllSongs(PlaylistManager manager) {
        List<Song> songs = manager.getSongs();
        if (songs.isEmpty()) {
            System.out.println("No songs in the playlist.");
            return;
        }

        for (int i = 0; i < songs.size(); i++) {
            System.out.println((i + 1) + ". " + songs.get(i));
        }
    }

    public static void assignVibe(PlaylistManager manager, Scanner scanner) {
        viewAllSongs(manager);
        if (manager.getSongs().isEmpty()) {
            return;
        }

        System.out.println("Enter song number: ");
        String numberInput = scanner.nextLine().trim();

        try {
            int songNumber = Integer.parseInt(numberInput);
            System.out.print("Enter a vibe for this song: ");
            String vibe = scanner.nextLine().trim();
            if (vibe.isEmpty()) {
                System.out.println("Vibe cannot be blank.");
                return;
            }

            if (manager.setVibeAt(songNumber - 1, vibe)) {
                System.out.println("Song # " + songNumber + "'s vibe has been set to " + vibe + ".");
            } else {
                System.out.println("Song number out of range.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid whole number");
        }
    }

    private static void filterSongs(PlaylistManager manager, Scanner scanner) {
        System.out.print("Enter vibe to filter by: ");
        String vibe = scanner.nextLine().trim();
        List<Song> matches = manager.filterByVibe(vibe);

        if (matches.isEmpty()) {
            System.out.println("No songs match \"" + vibe + "\".");
            return;
        }

        System.out.println("Matching songs for \"" + vibe + "\":");
        for (Song song : matches) {
            System.out.println("- " + song);
        }
    }

    private static void exportPlaylist(PlaylistManager manager, Scanner scanner) {
        System.out.print("Enter vibe to export: ");
        String vibe = scanner.nextLine().trim();

        if (vibe.isEmpty()) {
            System.out.println("Vibe cannot be blank.");
            return;
        }
        String makeValid = vibe.toLowerCase().replaceAll("[^a-z0-9_-]+", "_"); //gets rid of characters that shouldnt be used in filenames
        String outputFile = makeValid + ".txt";

        try {
            int exportedCount = manager.exportVibePlaylist(vibe, outputFile);
            System.out.println("Wrote " + exportedCount + " song(s) to " + outputFile + ".");
        } catch (IOException e) {
            System.out.println("Failed to write " + outputFile + ": " + e.getMessage());
        }
    }
}