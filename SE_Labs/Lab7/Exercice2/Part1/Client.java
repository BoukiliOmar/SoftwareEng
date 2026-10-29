public class Client{
    public static void main1(int choice) {
        ProgramInterface p = null;
        if (choice == 1) p = new Program1();
        if (choice == 2) p = new Program2();
        if (choice == 3) p = new Program3();
        System.out.println("I am main1");
        p.go();
    }

    public static void main2(int choice){
        ProgramInterface p = null;
        if (choice == 1) p = new Program1();
        if (choice == 2) p = new Program2();
        if (choice == 3) p = new Program3();
        System.out.println("I am main 2");
        p.go();
    }

    public static void main3(int choice){
        ProgramInterface p = null;
        if (choice == 1) p = new Program1();
        if (choice == 2) p = new Program2();
        if (choice == 3) p = new Program3();
        System.out.println("I am main 3");
        p.go();
    }

}