class animal {
    void eat()
    {
        System.out.println("cat eats total");
    }
}

class cat extends animal {
    void meow()
    {
        System.out.println("cat meows");
    }
}
class dog extends animal 
{
    void bark()
    {
        System.out.println("dog barks");
    }
}

public class inheritance4 {
    public static void main(String [] args) {
        cat c = new cat();
        dog d = new dog();
        c.eat();
        c.meow();
        d.eat();
        d.bark();
        
    }
}