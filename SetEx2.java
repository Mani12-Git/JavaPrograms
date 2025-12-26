class Test extends Thread {
public void run()
{
for(int i=0;i<3;i++)
{
System.out.println(Thread.currentThread().getName());
Thread.currentThread().setName("RP");
System.out.println(Thread.currentThread().getName());
}
}}
class Test1 extends Thread{
public void run()
{
for(int i =0;i<3;i++){

System.out.println(Thread.currentThread().getName());
Thread.currentThread().setName("OB");
System.out.println(Thread.currentThread().getName());
}}}
public class SetEx2{
public static void main (String[]args){

Test t=new Test();
Test1 t1=new Test1();
t.start();
t1.start();
}
}
 
