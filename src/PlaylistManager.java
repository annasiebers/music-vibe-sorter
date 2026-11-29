import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages a collection of Song object by loading tracks from a file,
 * assigning vibe tags, filtering songs, and exporting playlists.
 */
public class PlaylistManager {
    private List<Song> songs;

    /**
     * Creates an empty playlist manager.
     */
    public PlaylistManager() {
        this.songs = new ArrayList<>();
    }

    /**
     * Loads songs from a text file where each non-empty line is formatted as:
     * Title - Artist
     *
     * @param filePath path to the input text file
     * @throws IOException if the file can't be read
     */
    public void loadTracks(String filePath) throws IOException {
        songs.clear();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String trimmed = line.trim();
                if (trimmed.isEmpty()) {
                    continue; // skips blank lines;
                }

                // this make sures it splits into 2 parts after the first hyphen since some songs have a hyphen in the title
                String[] parts = trimmed.split("\\s+-\\s+", 2);
                if (parts.length == 2) {
                    String title = parts[0].trim();
                    String artist = parts[1].trim();
                    songs.add(new Song(title, artist));
                } else {
                    System.out.println("Skipping line (expected 'Title - Artist'): " + trimmed);
                }
            }
        }
    }

    /**
     * Returns all songs currently  in the playlist.
     *
     * @return list of songs
     */
    public List<Song> getSongs() {
        return songs;
    }

    /**
     * Sets the vibe tag for the song at the given index.
     *
     * @param index index in the songs list
     * @param vibe  new vibe label
     * @return true if updated, false if it is out of range
     */
    public boolean setVibeAt(int index, String vibe) {
        if (index < 0 || index >= songs.size()) {
            return false;
        }
        songs.get(index).setVibe(vibe.trim());
        return true;
    }

    /**
     * Returns a list of songs matching the chosen vibe
     *
     * @param targetVibe vibe label to filter by
     * @return matching songs
     */
    public List<Song> filterByVibe(String targetVibe) {
        List<Song> matches = new ArrayList<>();
        String uniformTarget = targetVibe.trim().toLowerCase();

        for (Song song : songs) {
            if (song.getVibe().toLowerCase().equals(uniformTarget)) {
                matches.add(song);
            }
        }
        return matches;
    }

    /**
     * Exports matching song vibes to a text file.
     *
     * @param targetVibe vibe label to export
     * @param outputPath destination file path
     * @return number of songs written to the file
     * @throws IOException if writing the file fails
     */
    public int exportVibePlaylist(String targetVibe, String outputPath) throws IOException {
        List<Song> matches = filterByVibe(targetVibe);

        try (PrintWriter pw = new PrintWriter(new FileWriter(outputPath))) {
            for (Song song : matches) {
                pw.println(song.toString());
            }
        }
        return matches.size();
    }
}