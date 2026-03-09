import java.util.*;

public class Playlist {
	private String name;
	private GenericLinkedList<Song> songs;
	private ListIterator<Song> iterator;
	private Song currentSong;
/**
 * 
 * @param name
 */
	public Playlist(String name) {
		this.name = name;
		this.songs = new GenericLinkedList<>();
	}

	public String getName() {
		return name;
	}

	public Song getCurrentSong() {
		return currentSong;
	}

	public int getSize() {
		return songs.size();
	}

	public boolean isEmpty() {
		return songs.isEmpty();
	}
/**
 * 
 * @return
 */
	public GenericLinkedList<Song> getSongs() {
		return songs;
	}
/**
 * 
 * @param song
 * @return
 */
	public boolean addSong(Song song) {
		songs.addLast(song);
		if (songs.size() == 1) {
			iterator = songs.iterator();
			currentSong = iterator.next();
		}
		return true;
	}
/**
 * 
 * @param song
 * @return
 */
	public boolean removeSong(Song song) {
		boolean removed = songs.remove(song);
		if (removed) {
			iterator = songs.iterator();
			currentSong = songs.isEmpty() ? null : iterator.next();
		}
		return removed;
	}
/**
 * 
 * @return
 */
	public Song nextSong() {
		if (iterator != null && iterator.hasNext()) {
			currentSong = iterator.next();
			return currentSong;
		}
		return currentSong;
	}
/**
 * 
 * @return
 */
	public Song previousSong() {
		if (iterator != null && iterator.hasPrevious()) {
			currentSong = iterator.previous();
			return currentSong;
		}
		return null;
	}

}