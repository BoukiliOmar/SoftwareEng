public class MusicPlayerAdapter implements MusicPlayer{
    public LegacyMusicPlayer legacyMusicPlayer; 

    public MusicPlayerAdapter(){
        this.legacyMusicPlayer = new LegacyMusicPlayer();
    }

    @Override
    public boolean play(String artist, String title){
        String track = artist + " - " + title ;
        return legacyMusicPlayer.playTrack(track) == 1;

    }
}