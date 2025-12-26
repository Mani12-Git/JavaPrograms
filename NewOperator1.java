class Employee
{
   int id = 1;
   String name = "john";
   double salary = 1000.0;

   public void work() {
      System.out.println("working..");
   }
}

public class NewOperator1
{
   public static void main(String[] args)
   {
      Employee obj = new Employee();
      System.out.println(obj);  //Employee@hex-dec-no
      System.out.println(obj.id);
      System.out.println(obj.name);
      System.out.println(obj.salary);
      obj.work();
   }
}