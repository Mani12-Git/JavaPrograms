class ExceptionEx1{
public static void main(String [] args) {
int [] a = new int[5];
a[0]=89;
a[1]=90;
a[4]=87;
System.out.println(a[0]);
System.out.println(a[1]);
System.out.println(a[4]);
try{
a[9]=86;

System.out.println(a[9]);
}
catch(ArrayIndexOutOfBoundsException e){
System.out.println("Index is out of Range");
}
}
}



