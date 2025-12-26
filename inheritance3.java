class mani1{
    int a =100;
}
class mani2 extends mani1 {
    int b = 200;
}
public class inheritance3 {
    public static void main (String [] args){
        mani2 mn = new mani2();
        System.out.println(" Total ="  + (mn.a + mn.b));
    }
}