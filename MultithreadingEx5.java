class Mani extends Thread{
public void run(){
int a[] = {10,70,40,80};
for(int i =0;i<a.length;i++){
System.out.println(a[i]+"  ");
}
System.out.println();
}
}
public class MultithreadingEx5{
public static void main(String[]args){
Mani MK = new Mani();
Mani MK2 = new Mani();
Mani MK3 = new Mani();

MK.start();
MK2.start();
MK3.start();
}
}

