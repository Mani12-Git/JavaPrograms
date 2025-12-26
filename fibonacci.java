import java.util.*;
class fibonacci{
    public static void main (String[]args){
        int a=0,b=1,c;
        System.out.println("fibonacci ="+a+" to "+b);
        for(int i=1;i<=10;i++)
        {
            c=a+b;
            System.out.println(c+"  ");
            a=b;
            b=c;
        }
    }
}