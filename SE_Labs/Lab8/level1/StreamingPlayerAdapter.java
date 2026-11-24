public class StreamingPlayerAdapter implements MusicPlayer{
    public LegacyStreamingPlayer legacystreamingPlayer;

    public StreamingPlayerAdapter(){
        this.legacystreamingPlayer = new LegacyStreamingPlayer();
    }

    @Override
    public boolean play(String artist, String title){
        Track track = new Track(artist, title);
        return legacystreamingPlayer.stream(track);
    }
}