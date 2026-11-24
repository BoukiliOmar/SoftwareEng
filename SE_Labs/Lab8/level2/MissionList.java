import java.util.ArrayList;
import java.util.List;

public class MissionList implements Mission{
    public List<Mission> list;
    public String name;

    public MissionList(String name){
        this.list = new ArrayList<>();
        this.name = name;
    }

    public void add(Mission mission){
        list.add(mission);
    }

    public void remove (Mission mission){
        list.remove(mission);
    }

    @Override 
    public void display(String indent) {
        System.out.println(indent + "* " + name + " (" + getDuration() + " min)");
        for (Mission mission : list) {
            mission.display(indent + "  ");
        }
    }

    @Override
    public int getDuration(){
        int duration = 0;
        for (Mission m: list){
            duration += m.getDuration();
        }
        return duration;
    }
}