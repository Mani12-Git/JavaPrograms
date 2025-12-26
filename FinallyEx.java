class FinallyEx{
public static void main (String[] args){
try{
System.out.println("hello");
String s = "apple";
System.out.println("Inside try block");
System.out.println(s.charAt(9));
}
catch(Exception e)
{
System.out.println("SIOB Exception");
}

finally{
System.out.println("Finally Block Always Executes ");
}
}
}

