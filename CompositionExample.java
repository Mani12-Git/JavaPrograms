class One
{
   int i;

   public One(int i) {
      this.i = i;
   }

   public void methodOne() {
      System.out.println("from methodOne");
   }

   public void methodTwo() {
      System.out.println("from methodTwo");
   }
}

class Two
{
   One o;  //creating reference variable of class One as instance variable

   public Two(One o) {
      this.o = o;
   }

   public void methodThree() {
      System.out.println("from methodThree");
      o.methodOne();
   }

   public void methodFour() {
      System.out.println("from methodFour"); 
      o.methodTwo();
      System.out.println(o.i);
   }
}

public class CompositionExample
{
   public static void main(String[] args)
   {
      One o = new One(10);
      Two t = new Two(o);
      t.methodThree();
      t.methodFour();
   }
}
