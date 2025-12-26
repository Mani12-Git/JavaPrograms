class mani1{
    public void accenture()
    {
        int salary=60000;
        System.out.println(salary);
    }
}
class mani2 extends mani1
{
    public void room()
    {
        int rent=20000;
        System.out.println(rent);
    }
}
class mani3 extends mani2 {
    public void art()
    {
        int income = 30000;
        System.out.println(income);
    }
}
public class inheritance2 {
    public static void main(String[]args) {
        mani3 mn = new mani3();
        mn.accenture();
        mn.room();
        mn.art();
    }
}