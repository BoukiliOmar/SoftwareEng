public class LegacyStreamingPlayer{
    public boolean stream(Track track){ 
        if (track.artist == null 
        || track.title == null 
        || track.artist.trim().isEmpty() 
        || track.title.trim().isEmpty()){
            return false;
        }
        
        String str = track.artist + " - " + track.title;
        System.out.println("Streaming "+ str);
        return true;
    }
}