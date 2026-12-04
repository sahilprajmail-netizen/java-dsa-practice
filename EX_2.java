//EX_2: Meet the common exceptions
//Three separate try/catch blocks, each catching its specific type and printing e.getClass().getSimpleName():
//(a) Integer.parseInt("abc")
//(b) int[] a = new int[3]; a[5] = 1;
//(c) String s = null; s.length();

public class EX_2 {
    public static void main(String[] args) {
try{
    Integer.parseInt("abc");
}catch(NumberFormatException e) {
    System.out.println(e.getClass().getSimpleName());
        }
try{
    int[] a = new int[3];
    a[5] = 1;
} catch (ArrayIndexOutOfBoundsException e) {
    System.out.println(e.getClass().getSimpleName());
}
try{
    String s = null;
    s.length();
}catch(NullPointerException e){
    System.out.println(e.getClass().getSimpleName());
}
    }
}
