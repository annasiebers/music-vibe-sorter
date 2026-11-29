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
            System.out.println("Could not read " + TRACKS_FILE + ": " + e.getMessage());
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
        ConsoleUI.printHeader("MUSIC VIBE SORTER MENU");
        System.out.println("  1. View all songs");
        System.out.println("  2. Assign a vibe to a song");
        System.out.println("  3. Filter songs by vibe");
        System.out.println("  4. Export filtered list to a .txt file");
        System.out.println("  5. Quit");
        System.out.println("------------------------------------------------------------");
        System.out.print("Enter choice: ");
    }

    public static void viewAllSongs(PlaylistManager manager) {
        List<Song> songs = manager.getSongs();
        if (songs.isEmpty()) {
            System.out.println("No songs in the playlist.");
            return;
        }

        int taggedCount = 0;
        for (int i = 0; i < songs.size(); i++) {
            String vibe = songs.get(i).getVibe();
            if (vibe != null && !vibe.trim().equals("") && !vibe.trim().equalsIgnoreCase("Unassigned")) {
                taggedCount++;
            }
        }

        ConsoleUI.printHeader("ALL TRACKS");
        ConsoleUI.printSummary(songs.size(), taggedCount);
        ConsoleUI.printTrackTable(songs);
    }

    public static void assignVibe(PlaylistManager manager, Scanner scanner) {
        viewAllSongs(manager);
        List<Song> songs = manager.getSongs();
        if (songs.isEmpty()) {
            return;
        }

        System.out.print("Enter song number: ");
        String numberInput = scanner.nextLine().trim();

        try {
            int songNumber = Integer.parseInt(numberInput);
            if (songNumber < 1 || songNumber > songs.size()) {
                System.out.println("Song number out of range.");
                return;
            }

            String suggested = suggestMostCommonVibe(songs);
            System.out.println("Most common vibe so far: " + suggested);
            System.out.print("Enter a vibe for this song (or press Enter to use \"" + suggested + "\"): ");
            String vibe = scanner.nextLine().trim();
            if (vibe.isEmpty()) {
                vibe = suggested;
            }

            if (manager.setVibeAt(songNumber - 1, vibe)) {
                System.out.println("Song #" + songNumber + "'s vibe has been set to " + vibe + ".");
            } else {
                System.out.println("Song number out of range.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid whole number.");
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

        ConsoleUI.printHeader("FILTERED BY VIBE: " + vibe);
        ConsoleUI.printTrackTable(matches);
    }

    private static void exportPlaylist(PlaylistManager manager, Scanner scanner) {
        System.out.print("Enter vibe to export: ");
        String vibe = scanner.nextLine().trim();

        if (vibe.isEmpty()) {
            System.out.println("Vibe cannot be blank.");
            return;
        }
        String makeValid = vibe.toLowerCase().replaceAll("[^a-z0-9_-]+", "_");
        String outputFile = makeValid + ".txt";

        try {
            int exportedCount = manager.exportVibePlaylist(vibe, outputFile);
            System.out.println("Wrote " + exportedCount + " song(s) to " + outputFile + ".");
        } catch (IOException e) {
            System.out.println("Failed to write " + outputFile + ": " + e.getMessage());
        }
    }

    private static String suggestMostCommonVibe(List<Song> songs) {
        String bestVibe = null;
        int bestCount = 0;

        for (int i = 0; i < songs.size(); i++) {
            String currentVibe = songs.get(i).getVibe();
            if (currentVibe != null && !currentVibe.trim().equals("") && !currentVibe.trim().equalsIgnoreCase("Unassigned")) {
                String target = currentVibe.trim();
                int count = 0;

                for (int j = 0; j < songs.size(); j++) {
                    String otherVibe = songs.get(j).getVibe();
                    if (otherVibe != null && otherVibe.trim().equalsIgnoreCase(target)) {
                        count++;
                    }
                }

                if (count > bestCount) {
                    bestCount = count;
                    bestVibe = target;
                }
            }
        }

        if (bestVibe != null) {
            return bestVibe;
        } else {
            return "none";
        }
    }
}