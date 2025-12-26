class TryEx4{
public static void main (String[]args){
try{
int data = 40/0;
System.out.println(data);
}
catch(Exception e)
{
try{
int [] a= {10,20,30};
System.out.println(a[9]);
}

catch (Exception e1)
{
System.out.println("apple");
}
}
}
}
