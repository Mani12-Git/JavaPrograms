// check palindrome or not//
public class Palindromecheck
{
public static void main(String[]args)
{
int num = 12321s, reversed = 0, original = num;
while (num!=0)
{
reversed=reversed * 10 + num % 10;
num=num/10;
}
if (original==reversed)
System.out.println("Palindrome");
else
System.out.println("Not Palindrome");
}
}