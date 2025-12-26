import java.io.*;

class Student implements Serializable {
    int id = 1;
    String name = "Mani";
    double salary = 1000.0;
}
public class SerializableEx {
    public static void main (String[] args) throws Exception  {
        FileOutputStream fos = new FileOutputStream("info1.txt");
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        Student S = new Student();
        oos.writeObject(S);
        System.out.println("id = "+S.id+"name= "+S.name+"salary= "+S.salary);
        oos.close(); 

    }
}