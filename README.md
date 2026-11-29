# music-vibe-sorter

A command-line Java program that lets you assign vibes to songs in a master playlist, filter tracks by vibe, and export vibe-specific playlists to `.txt` files.

## The Problem

Finding songs that fit a specific mood or genre inside a large master playlist is tedious when everything is mixed together in one long list.

## How It Works

`music-vibe-sorter` loads tracks from `tracks.txt` into memory and presents a menu where you can view songs, assign vibes (with a prompt that suggests the most common vibe already assigned), filter songs by a chosen vibe, and export matching songs to a new `.txt` file.

<!-- Replace with the path to your system diagram image in the repo -->
![System Diagram](docs/Flowchart.drawio.png)

## Tech Stack

- **Language:** Java
- **Libraries:** Java built-in libraries `Scanner` and `java.io` for reading and writing files
- **External Tools:** Git, GitHub, and IntelliJ IDEA
- **Data Storage:** Plain text files `tracks.txt` for input and exported `.txt` playlist files. No external API or database.

## Setup & Running

### Prerequisites

- **Git** installed to clone the repository
- **Java** installed (`javac` and `java` available in your terminal)

### Clone, Compile, and Run

1. Clone the repo and move into the project folder:
2. Compile the source files into an out folder (adjust the source path if your files are in a package folder): mkdir -p out
javac -d out src/*.java
3. Run Main from the project root so it can locate tracks.txt: java -cp out Main


EXAMPLE INPUT AND OUTPUT

tracks.txt:
Song One | Artist A | Unassigned
Song Two | Artist B | Unassigned

terminal:
Loaded 2 tracks from tracks.txt.

================ MUSIC VIBE SORTER MENU ================
  1. View all songs
  2. Assign a vibe to a song
  3. Filter songs by vibe
  4. Export filtered list to a .txt file
  5. Quit
------------------------------------------------------------
Enter choice: 2
Enter song number: 1
Most common vibe so far: none
Enter a vibe for this song (or press Enter to use "none"): chill
Song #1's vibe has been set to chill.

### Roadmap

[x] Set up the repository and basic project structure

[x] Create a Song model (title, artist, vibe) and playlist management logic

[x] Implement file reading from tracks.txt and the menu loop

[x] Add vibe assignment, filtering by vibe, and exporting filtered .txt playlists

[x] Upgrade the plain text terminal menu to a cleaner console UI

[x] Implement a vibe suggestion feature based on the most commonly assigned vibe so far

[ ] Automatically get a user's playlist or liked songs list from Spotify instead of a manual file export

[ ] Add suggested vibe detection based on artist or tempo

### Demo

https://drive.google.com/file/d/1rNStmBb61xT2AVKN0BnbUpmxsS_TGWG3/view?usp=sharing 

  
