import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SongandUserTestStudent {

	@Test
    public void testSongCreation() {
        Song s = new Song("Levitating", "Dua Lipa");
        assertEquals("Levitating", s.getTitle());
        assertTrue(s.toString().contains("Dua Lipa"));
    }

    @Test
    public void testUserPlaylists() {
        User u = new User("bob", "password");
        u.addPlaylist(new Playlist("Rock"));
        u.addPlaylist(new Playlist("Jazz"));
        assertEquals(2, u.getPlaylistCount());
    }
}
