import java.util.*;
public class Bubble{
    public static void main (String[]args) {
        System.out.println("Enter size of array= ");
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int[] a = new int[n];
       
     System.out.println("Enter array elements ");
     for(int i=0;i<a.length;i++)
     {
         a[i] = sc.nextInt();
     }
        int temp;
        for(int i=0;i<a.length-1;i++)
        {
            for(int j=0;j<a.length-1;j++)
            {
                if(a[j]>a[j+1])
                {
                    temp=a[j];
                    a[j]=a[j+1];
                    a[j+1]=temp;
                }
            }
        }
        System.out.println("Bubble sort= ");
        for(int i =0;i<a.length;i++)
        {
            System.out.print(a[i]+" ");
        }
    }
}