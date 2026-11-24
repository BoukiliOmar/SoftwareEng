public class Client {
    public static void main(String[] args) {
        Mission checkFuel = new SimpleMission("Check fuel", 5);
        Mission loadRobots = new SimpleMission("Load robots", 10);
        Mission deploy = new SimpleMission("Deploy", 8);

        MissionList preparation = new MissionList("Preparation");
        preparation.add(checkFuel);
        preparation.add(loadRobots);

        MissionList launchOperation = new MissionList("Launch Operation");
        launchOperation.add(preparation);
        launchOperation.add(deploy);

        launchOperation.display("");
        System.out.println("\nTotal duration: " + launchOperation.getDuration() + " minutes");
    }
}