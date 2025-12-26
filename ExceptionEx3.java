class ExceptionEx3{
public static void main(String[]args){
String s ="apple";
for(int i =2;i<=s.length();i++)
{
try{
System.out.println(s.charAt(i));
}
catch(StringIndexOutOfBoundsException e){
System.out.println("String index is out of range");
}
}
}
}
