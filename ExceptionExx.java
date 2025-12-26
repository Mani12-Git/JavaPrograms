public class ExceptionExx {
    public static void main (String [] args) {
        methodOne();
    }
    public static void methodOne() 
    {
        methodTwo();
    }
    public static void methodTwo() 
    {
        try{
       int a=10/0;
        }
        catch(ArithmeticException  e){
           System.out.println("Number cannot be divided by zero");
        }
        System.out.println("hello");
    }
}
