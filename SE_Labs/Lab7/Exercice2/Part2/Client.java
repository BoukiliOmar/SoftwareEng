public class Client{
    public static void main1(int choice) {
        ProgramInterface p = ProgramFactory.createProgram(choice);
        System.out.println("I am main1");
        p.go();
    }

    public static void main2(int choice){
        ProgramInterface p = ProgramFactory.createProgram(choice);
        System.out.println("I am main 2");
        p.go();
    }

    public static void main3(int choice){
        ProgramInterface p = ProgramFactory.createProgram(choice);
        System.out.println("I am main 3");
        p.go();
    }
}