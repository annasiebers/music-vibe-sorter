import java.util.List;

public class ConsoleUI {

    public static void printHeader(String title) {
        String border = "+------------------------------------------------------------+";
        System.out.println("\n" + border);
        System.out.printf("| %-58s |%n", title);
        System.out.println(border);
    }

    public static void printSummary(int totalSongs, int taggedSongs) {
        int untagged = totalSongs - taggedSongs;
        System.out.printf("Tracks: %d total  |  Tagged: %d  |  Untagged: %d%n",
                totalSongs, taggedSongs, untagged);
        System.out.println("------------------------------------------------------------");
    }

    public static void printTrackTable(List<Song> songs) {
        System.out.printf("%-4s | %-24s | %-18s | %-10s%n",
                "#", "Title", "Artist", "Vibe");
        System.out.println("-----+--------------------------+--------------------+-----------");

        for (int i = 0; i < songs.size(); i++) {
            Song s = songs.get(i);
            int songNumber = i + 1;

            String title = s.getTitle();
            if (title == null) {
                title = "";
            }
            if (title.length() > 24) {
                title = title.substring(0, 21) + "...";
            }

            String artist = s.getArtist();
            if (artist == null) {
                artist = "";
            }
            if (artist.length() > 18) {
                artist = artist.substring(0, 15) + "...";
            }

            String vibe = s.getVibe();
            if (vibe == null || vibe.trim().isEmpty()) {
                vibe = "[none]";
            }
            if (vibe.length() > 10) {
                vibe = vibe.substring(0, 7) + "...";
            }

            System.out.printf("%-4d | %-24s | %-18s | %-10s%n",
                    songNumber, title, artist, vibe);
        }
    }

    private static String fit(String text, int width) {
        if (text == null) return "";
        if (text.length() <= width) return text;
        if (width <= 3) return text.substring(0, width);
        return text.substring(0, width - 3) + "...";
    }
}