
public class User {
    private String username;
    private String password;
    private GenericLinkedList<Playlist> playlists;


    public GenericLinkedList<Playlist> getPlaylists() {
        return playlists;
    }
    /**
     * 
     * @param username
     * @param password
     */
    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.playlists = new GenericLinkedList<>();
    }
    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
    /**
     * 
     * @param playlist
     */
    public void addPlaylist(Playlist playlist) {
        playlists.addLast(playlist);
    }

/**
 * 
 * @return
 */
    public int getPlaylistCount() {
        return playlists.size();
    }

   
}