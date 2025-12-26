class mani1 {
    public void cat() {
        System.out.println("meow"); 
    }
}

class mani2 extends mani1{
    public void dog() {
        System.out.println("bark");
    }
}

 public class inheritance1 {
    public static void main(String [] args){
        mani2 mn = new mani2();
        mn.cat();
        mn.dog();
    }
}