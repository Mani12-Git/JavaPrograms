class test extends Thread{
public void run()
{
System.out.println(Thread.currentThread().getName());
}
}
class test2 extends Thread{
public void run()
{
System.out.println(Thread.currentThread().getName());
}
}
public class Getname2{
public static void main (String[] arg){
test t1 = new test();
test2 t2 = new test2();
t1.start();
t2.start();
}
}