import java.io.*;

public class DeserializableEx {
public static void main (String[]args) throws Exception{
FileInputStream fis = new FileInputStream("info1.txt");
ObjectInputStream ois = new ObjectInputStream(fis);
       Object o = ois.readObject();
       Student s = (Student) o;

       System.out.println(s.hashCode());
    
      System.out.println(s.id + " - " + s.name + " - " + s.salary);
       ois.close();

    }
}