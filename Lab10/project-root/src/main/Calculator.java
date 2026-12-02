public class Calculator{
    /**
     * Returns the sum of two integers
     */

    public int add(int a, int b){
        return a + b;
    }

    public int sub(int a, int b){
        return a - b;
    }
    public int multiply(int a, int b){
        return a*b;
    }
    public double divide(int a, int b){
        if (b == 0){
            throw new ArithmeticException("Invalid 0 division");
        }
        return (double)a/b;
    }
}