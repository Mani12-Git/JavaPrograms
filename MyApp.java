class MyRunnable implements Runnable {
public void run() {
for(int i =1;i<=10;i++)
{
System.out.println("Child thread = " + i);
}
}
}
public class MyApp{
public static void main (String [] args){

Thread t = new Thread();
t.run();
for(int i =1;i<=10;i++)
{
System.out.println("main thread = "+i);
}
}
}


