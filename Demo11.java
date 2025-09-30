public class Demo11 {
    public static void main(String[] args) {
        try {
            int n = 10;
            int d = 0;
            int r = n / d;
            System.out.println("Result: " + r); 
        } 
        catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero!");
            System.out.println("Exception message: " + e.getMessage());
        }
        System.out.println("Program continues after exception handling.");
    }
}