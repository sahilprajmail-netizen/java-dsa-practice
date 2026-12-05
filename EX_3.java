//EX_3: Multiple catch and order
//Write static void test(String s) with a try that does int n = Integer.parseInt(s); System.out.println(100 / n);. Catch NumberFormatException (print Not a number) and ArithmeticException (print Divide by zero). Call test("5"), test("0"), test("x").

public class EX_3 {
    static void test(String s){
        try{
            int n = Integer.parseInt(s);
            System.out.println(100/n);
        }catch(NumberFormatException e){
            System.out.println("Not a number");
        }
        catch(ArithmeticException e){
            System.out.println("Divide by zero");
        }
    }
    public static void main(String[] args) {
test("5");
test("0");
test("x");
    }
}
