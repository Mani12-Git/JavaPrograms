class test extends Thread{
  public void run()
{
int a [] = {1,4,7,99};
for(int i =0;i<a.length;i++)
{
System.out.print (a[i]+"  ");
}
System.out.println();
}
}
class test2 extends Thread{
public void run(){
int a[] = {3,5,9,0};
for(int i =0;i<a.length;i++)
{
System.out.print(a[i]+"  ");
}
System.out.println();
}}
class test3 extends Thread{
public void run()
{
int a[]={2,5,8,9};
for(int i = 0;i<a.length;i++)
{
System.out.print(a[i]+"  ");
}
System.out.println();
}}
public class MultithreadingEx4{
public static void main (String[]args){
test t1 = new test();
test2 t2 = new test2();
test3 t3 = new test3();
t1.start();
t2.start();
t3.start();
}
}