class ExceptionEx2{
public static void main (String [] args){
String s = null;
System.out.println("apple");
System.out.println("Mango");
try{

System.out.println(s.length());
}
catch(NullPointerException e){
System.out.println("String is null");
}
}
}
