class Star{
   public void One(){
        int num = 123;
        int rev = 0;
        while(num != 0){
            int digit = num % 10;
            rev = rev * 10 + digit;
            num = num / 10;
        }
        System.out.println(rev);
    }
    
}
class Star2 extends Star{
    public void Two(){
        int[] a = {1,3,6};
        for(int i =0;i<a.length;i++)
        {
          System.out.println(a[i]+" ");  
        }
    }
}
class Star3 extends Star2{
    public void Three(){
        System.out.println(Thread.currentThread().getName());
        Thread.currentThread().setName("Mani");
        System.out.println(Thread.currentThread().getName());
    }
}
public class Simple{
    public static void main (String [] args){
        Star S = new Star();
        Star2 S2 = new Star2();
        Star3 S3= new Star3();
        S.One();
        S2.Two();
        S3.Three();
    }
}
        
        
