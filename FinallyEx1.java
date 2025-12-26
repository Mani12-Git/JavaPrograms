class FinallyEx1{
public static void main(String [] args){
try {
System.out.println("hello");
int a =40;
int b =0;
int c =a/b;
System.out.println(c);
}
catch(Exception e)
{
System.out.println("40 can't be divided by zero");
}
finally{
System.out.println("prabha");

}
System.out.println("Apple");
}
}