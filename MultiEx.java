class test extends Thread{
      public void run()
{
String s1 = "Mani";
String s2 = "kanta";
System.out.println("Before swapping valuesz= "+s1+"  "+s2);

s1=s1+s2;
s2=s1.substring(0,s1.length()-s2.length());
s1=s1.substring(s2.length());
System.out.println("After swapping values= "+s1+"  "+s2);
}
}
public class MultiEx{
public static void main (String [] args){
test t1 = new test();
t1.start();
test t2 = new test();
t2.start();
}
} 
