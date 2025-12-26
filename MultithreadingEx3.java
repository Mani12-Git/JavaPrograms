class test extends Thread{
public void run()
{
int a [] = {12,4,87,90};
for(int i=0;i<a.length;i++)
{
System.out.print(a[i]+"   ");
}
}
}
public class MultithreadingEx3{
public static void main (String [] args){
test t = new test();
t.start();
}
}