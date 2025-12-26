class FinallyEx2{
public static void main (String[] args){
try{
String s = "apple";
System.out.println(s.charAt(7));
}
finally{
String s1 = null;
System.out.println(s1.length());
}
}
}