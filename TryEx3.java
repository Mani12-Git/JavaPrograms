class TryEx3{
public static void main(String[]args){
String s = "Santa";
System.out.println(s.length());
try{
System.out.println(s.charAt(12));
}
catch(Exception e)
{
System.out.println("ok");
}
catch(ArithmeticException e1)
{
System.out.println("Not ok");
}
catch(NullPointerException e2)
{
System.out.println("Yes");
}
}
}