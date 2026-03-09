import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SpotifyManagerTestStudent {

	@Test
    public void testUserSearch() throws Exception {
        SpotifyManager manager = new SpotifyManager();
      
        User u = new User("tester", "pass123");
        manager.getUsers().addLast(u);
        
        User found = manager.findUser("tester", "pass123");
        assertNotNull(found);
        assertEquals("tester", found.getUsername());
    }

   
}