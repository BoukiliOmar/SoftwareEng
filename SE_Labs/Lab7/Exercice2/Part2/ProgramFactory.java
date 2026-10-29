public class ProgramFactory{
    public static ProgramInterface createProgram(int n){
        if (n == 1) return new Program1();
        if (n == 2) return new Program2();
        if (n == 3) return new Program3();
        if (n == 4) return new Program4();
        return null;
    }
}