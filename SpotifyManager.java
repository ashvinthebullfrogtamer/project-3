import java.io.*;
import java.util.*;

public class SpotifyManager {
    private GenericLinkedList<User> users;

    public SpotifyManager() {
        this.users = new GenericLinkedList<>();
    }
/**
 * 
 * @param filename
 * @throws IOException
 * @throws InvalidUserFormatException
 */
    public void loadUsersFromFile(String filename) throws IOException, InvalidUserFormatException {
        File file = new File(filename);
        if (!file.exists()) {
        	throw new IOException("File not found");
        }

        Scanner sc = new Scanner(file);
        User currentUser = null;
        Playlist currentPlaylist = null;

        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();

            if (line.isEmpty()) {
            	continue;
            }

            if (line.equals("# USER")) {
                currentUser = null;
                currentPlaylist = null;
                
            } else if (line.startsWith("username:")) 
            {
                String uname = line.replace("username:", "").trim();
                String pwd = "";
                if (sc.hasNextLine()) {
                    pwd = sc.nextLine().replace("password:", "").trim();
                }
                
                currentUser = new User(uname, pwd);
                users.addLast(currentUser);
                
            }
            
            else if (line.startsWith("playlist:") && currentUser != null)
            {
                String pName = line.replace("playlist:", "").trim();
                currentPlaylist = new Playlist(pName);
                currentUser.addPlaylist(currentPlaylist);
                
                
            } else if (line.startsWith("song:") && currentPlaylist != null) {
                String content = line.replace("song:", "").trim();
           
                int separator = content.indexOf(" - ");
                if (separator != -1) {
                    String title = content.substring(0, separator);
                    String artist = content.substring(separator + 3);
                    currentPlaylist.addSong(new Song(title, artist));
                }
            }
        }
        sc.close();
    }
/**
 * 
 * @param username
 * @param password
 * @return
 * @throws UserNotFoundException
 * @throws InvalidPasswordException
 */
    public User findUser(String username, String password) throws UserNotFoundException, InvalidPasswordException {
        ListIterator<User> it = users.iterator();
        
        while (it.hasNext()) {
            User current = it.next();
            if (current.getUsername().equals(username)) {
                if (current.getPassword().equals(password)) {
                    return current;
                } else {
                 
                    throw new InvalidPasswordException("Invalid password for user: " + username);
                }
            }
        }
   
        throw new UserNotFoundException("User '" + username + "' not found.");
    }

    public GenericLinkedList<User> getUsers() {
        return users;
    }
}