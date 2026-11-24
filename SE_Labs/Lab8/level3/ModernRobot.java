public class ModernRobot implements BattleUnit{
    public String name;
    public int powerLevel;

    public ModernRobot(String name, int powerlevel){
        this.name = name;
        this.powerLevel = powerlevel;
    }

    @Override 
    public void attack(){
        System.out.println("Robot " + this.name+ " attacks: " + this.powerLevel+" DMG");
    }

    @Override
    public int getPower(){
        return this.powerLevel;
    }
}