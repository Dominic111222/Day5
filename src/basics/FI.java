package basics;

@FunctionalInterface
interface Animal
{
    void eat();
}

class Cat implements Animal
{
    public void eat()
    {
        System.out.println("eatinggg");
    }
}

public class FI {

    public static void main(String[] args) {

        oopWay();
    }

    private static void oopWay()
    {
        Animal animal = new Cat();
        animal.eat();
    }
}

//        Animal animal = () -> 
//        {
//            System.out.println("Animal eat");
//        };
//
//        animal.eat(); 
//    }
//}