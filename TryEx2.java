class TryEx2{
public static void main (String [] args){
try{
String s = null;
System.out.println(s.length());
}
catch(ArithmeticException e)
{
System.out.println("This is arithmetic exception");
}
catch(NullPointerException e1)
{
System.out.println("This is NullpointerException ");
}
catch(Exception e2)
{
System.out.println("apple");
}



}
}
