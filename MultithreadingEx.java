class test extends Thread {
    public void run(){
      System.out.println("prabhas");
}
}
public class MultithreadingEx{
public static void main(String [] args){
 test t = new test();
    t.start();
}
}
