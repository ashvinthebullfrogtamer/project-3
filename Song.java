public class Song {
    private String title;
    private String artist;
/**
 * 
 * @param title
 * @param artist
 */
    public Song(String title, String artist) {
        this.title = title;
        this.artist = artist;
    }
/**
 * 
 * @return
 */
    public String getTitle() { 
    	return title; }
    /**
     * 
     * @return
     */
    public String getArtist() {
    	return artist;
    }
    /**
     * 
     * @param artist
     */
    public void setArtist(String artist) {
        this.artist = artist;
    }
    /**
     * 
     * @param title
     */
    public void setTitle(String title) {
        this.title = title;
    }
    @Override
    public String toString() {
        return title + " - " + artist;
    }
/**
 * 
 */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Song)) return false;
        Song other = (Song) obj;
        return title.equals(other.title) && artist.equals(other.artist);
    }
}