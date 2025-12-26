class TryEx1 {
public static void main (String [] args){
int[] a = new int[4];
a[1]=50;
a[2]=80;
System.out.println(a[1]);
System.out.println(a[2]);

try{
a[9]=45;

System.out.println(a[9]);
}
catch(Exception e ){
System.out.println("a[9] array index is out of range");
}
}
}