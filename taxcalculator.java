import java.util.*;
class taxcalculator{
    public static void main(String [] args){
        System.out.println("enter employee ctc in lakhs:");
        Scanner sc = new Scanner(System.in);
        double ctc = sc.nextDouble();
        double tax =0;
        if(ctc < 3)
        {
            tax=0;
        }
        else if(ctc>=3 && ctc<5)
        {
            tax=ctc*5/100;
        }
         else if(ctc>=5 && ctc<8)
        {
            tax=ctc*10/100;
        }
         else if(ctc>=8&&ctc<10)
        {
            tax=ctc*15/100;
        }
         else if(ctc>=10&&ctc<15)
        {
            tax=ctc*20/100;
        }
         else if(ctc>=15&&ctc<20)
        {
            tax=ctc*25/100;
        }
         else if(ctc>=20&&ctc<25)
        {
            tax=ctc*30/100;
        }
         else if(ctc>=25&&ctc<35)
        {
            tax=ctc*35/100;
        }
        else {
            tax = ctc*40/100;
        }
        System.out.println("employee ctc:"+ctc+"lakhs");
        System.out.println("yearly tax:"+tax+"lakhs");
    }
}