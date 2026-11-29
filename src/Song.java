/**
 * Represents a singular track with a title, artist, and assigned vibe label.
 */
public class Song {
    private String title;
    private String artist;
    private String vibe;

    /**
     * Creates a new Song with the given title and artist and marks it as unassigned.
     *
     * @param title  the name of the song
     * @param artist the artist of the song
     */
    public Song(String title, String artist) {
        this.title = title;
        this.artist = artist;
        this.vibe = "Unassigned"; // Default status until a vibe tag is assigned
    }

    /**
     * Returns the song title.
     *
     * @return the song's title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Returns the artist name.
     *
     * @return the song's artist
     */
    public String getArtist() {
        return artist;
    }

    /**
     * Returns the current vibe label for this song.
     *
     * @return the assigned vibe tag, or "Unassigned"
     */
    public String getVibe() {
        return vibe;
    }

    /**
     * Updates the vibe label assigned to this song.
     *
     * @param vibe the new vibe tag
     */
    public void setVibe(String vibe) {
        this.vibe = vibe;
    }

    /**
     * Formats the song as "Title - Artist [vibe]" for the output.
     *
     * @return a summary of the song and its vibe tag
     */
    @Override
    public String toString() {
        return title + " - " + artist + " [" + vibe + "]";
    }
}