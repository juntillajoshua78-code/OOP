package MusicLibrary;

public class MusicLibraryMain {
    public static void main(String[] args) {
        MusicLibrary library = new MusicLibrary();

        // Add songs
        library.addSong(new Song("Shape of You", "Ed Sheeran"));
        library.addSong(new Song("Bohemian Rhapsody", "Queen"));
        library.addSong(new Song("Blinding Lights", "The Weeknd"));

        // Display all songs
        library.displaySongs();

        // Play a random song
        library.playRandomSong();

        // Remove a song
        library.removeSong("Bohemian Rhapsody");

        // Attempt to remove a song not in library
        library.removeSong("Yesterday");

        // Display updated library
        library.displaySongs();

        // Play random song again
        library.playRandomSong();
    }
}
