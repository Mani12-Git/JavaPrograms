class test extends Thread {
public void run(){
task1();
task2();
task3();
}
void task1(){
int[]a = {10,20};
for(int i:a)
{
System.out.println(a[i]+"  ");
}
}
void task2(){
int b[]={10,30,60};
for(int i:b){
System.out.println(b[i]+"  ");
}}
void task3(){
System.out.println("Task 3 completed");
}
}
public class MultithreadingEx6{
public static void main (String[] args) throws Exception{
test t = new test();
t.start();
}
}
