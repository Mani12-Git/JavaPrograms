class test implements Runnable{
public void run()
{
System.out.println("Prabhas");
}
}
public class MultithreadingEx2{
public static void main(String [] args) {
 test t = new test();
Thread th = new Thread(t);
  th.start();
}
}