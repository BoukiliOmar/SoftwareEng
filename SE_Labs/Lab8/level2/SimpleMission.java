public class SimpleMission implements Mission{
    public String name;
    public int duration;

    public SimpleMission(String name, int duration){
        this.name = name;
        this.duration = duration;
    }

    @Override
    public void display(String indent){
        System.out.println(indent + " name: " + this.name + " - " + this.duration + " min");
    }

    @Override 
    public int getDuration(){
        return this.duration;
    }
}