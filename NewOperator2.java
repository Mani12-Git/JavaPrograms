class Employee
{
   int id = 1;
   String name = "john";
   double salary = 1000.0;

   public void work() {
      System.out.println("working..");
   }
}

public class NewOperator2
{
   public static void main(String[] args)
   {
      Employee obj1 = new Employee();
      Employee obj2 = new Employee();
      System.out.println(obj1);  //Employee@hex-dec-no-1
      System.out.println(obj2);  //Employee@hex-dec-no-2
      System.out.println(obj1.id + " - " + obj1.name + " - " + obj1.salary);
      System.out.println(obj2.id + " - " + obj2.name + " - " + obj2.salary);

      obj1.id = 2;
      obj1.name = "ravi";
      obj1.salary = 2000.0;

      System.out.println(obj1.id + " - " + obj1.name + " - " + obj1.salary);
      System.out.println(obj2.id + " - " + obj2.name + " - " + obj2.salary);
   }
}