public class Song {
    private final String title;
    private final Artist artist;
    private final int seconds;
    private int plays;
    private int likes;

    public Song(String title, Artist artist, int seconds){
        this.title = title == null || title.isBlank() ? "Untitled" : title;
        this.artist = artist == null ? new Artist(null, null, 0) : artist;
        this.seconds = seconds < 1 || seconds > 3600 ? 0 : seconds;
    }
    public String getTitle(){
        return title;
    }
    public Artist getArtist(){
        return artist;
    }
    public int getSeconds(){
        return seconds;
    }
    public int getPlays(){
        return plays;
    }
    public int getLikes() {
        return likes;
    }
    public void play(){
        plays++;
    }
    public boolean like(){
        if(likes >= plays){
            return false;
        }else{
            likes++;
            return true;
        }
    }
    public double likeRate(){
        if(plays == 0){
            return 0.0;
        }else{
            return (double) likes /plays;
        }
    }
    public String duration() {
        if (seconds == 0) {
            return "-:--";
        } else {
            int second = seconds % 60;
            int minutes = (int) seconds / 60;
            return String.format("%d:%02d", minutes, second);
        }
    }
    @Override
    public String toString() {
        return title + " - " + artist.getName()
                + " [" + duration() + "]"
                + " | plays: " + plays
                + ", likes: " + likes;
    }
}
