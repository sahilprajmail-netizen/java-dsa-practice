//EX_1: Your first try/catch
//First write int a = 10 / 0; System.out.println("Done"); with no try and run it. Then wrap the division in try, and catch (ArithmeticException e) printing Cannot divide by zero. Keep the Done line after the catch.

public class EX_1 {
    public static void main(String[] args) {
       try {
           int a = 10 / 0;

       } catch (ArithmeticException e) {
           System.out.println("Cannot divide by zero");
       }
        System.out.println("Done");

    }
}
