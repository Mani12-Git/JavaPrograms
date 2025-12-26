class FinallyEx3{
public static void main (String [] args){
try{
int data = 20/0;
System.out.println (data);
}
catch (Exception e)
{
int [] a = {10,20,30};
System.out.println(a[9]);
}
finally{
   String s = "ManiKanta";
System.out.println(s.charAt(2));
System.out.println(s.charAt(1));
}
}
}
