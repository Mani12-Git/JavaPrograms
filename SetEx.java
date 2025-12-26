class Test extends Thread{
public void run()
{
System.out.println(Thread.currentThread().getName());
Thread.currentThread().setName("Manikanta");
System.out.println(Thread.currentThread().getName());
}
}
public class SetEx{
public static void main (String[]args) {
Test t = new Test();
t.start();
}
}