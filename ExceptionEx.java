class ExceptionEx{
public static void main (String[]args) {
System.out.println("aplle");
System.out.println("Banana");
try{
System.out.println(56/0);
}
catch(ArithmeticException e){
System.out.println("56");
}
System.out.println("Honey");
}
}