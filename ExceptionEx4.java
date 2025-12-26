class ExceptionEx4{
public static void main(String[] args){
int [] a = new int[5];
a[0]=78;
a[1]=45;
try{
a[9]=65/0;
}
catch(Arithmetic Exception e){
System.out.println("Number cannot divide by zero and Its out of range");

}
System.out.println(a[9]);
}
}