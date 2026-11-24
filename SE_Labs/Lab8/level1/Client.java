public class Client{
    public static void main(String[] args) {
        String artist = "artist";
        String title = "title";

        MusicPlayer legacy = new MusicPlayerAdapter();
        MusicPlayer streaming = new StreamingPlayerAdapter();

        System.out.println("Legacy test: " + legacy.play(artist, title));
        System.out.println("Streaming test: " + streaming.play(artist, title));
    }
}