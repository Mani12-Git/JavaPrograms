/*write a java program to reverse a number*/

public class Reversenumber
{
public static void main(String [] args)
{
   int number = 12345;
   int reversed = 0;

while(number!=0){
reversed = reversed * 10 + number % 10;
number = number / 10;
}
System.out.println("reversed =" + reversed);
}
}