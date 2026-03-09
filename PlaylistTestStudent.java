import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class PlaylistTestStudent {

	@Test
    public void testNavigation() {
        Playlist p = new Playlist(" Jams");
        p.addSong(new Song("Song 1", "Artist A"));
        p.addSong(new Song("Song 2", "Artist B"));
        
        assertEquals("Song 1", p.getCurrentSong().getTitle());
        p.nextSong();
        assertEquals("Song 2", p.getCurrentSong().getTitle());
        p.previousSong();
        assertEquals("Song 1", p.getCurrentSong().getTitle());
    }
}
