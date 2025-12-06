import java.util.ArrayList;
import java.util.List;


class Animal {
    void speak() {
        System.out.println("Animal makes a sound...");
    }
}


class Dog extends Animal {
    @Override
    void speak() {
        System.out.println("Dog says: Woof!");
    }

    void fetch() {
        System.out.println("Dog fetches the ball.");
    }
}


class Bird extends Animal {
    @Override
    void speak() {
        System.out.println("Bird says: Tweet!");
    }
}

public class AnimalDemo {

    public static void main(String[] args) {

        
        List<Animal> animals = new ArrayList<>();
        animals.add(new Dog());
        animals.add(new Bird());
        animals.add(new Dog());

       
        System.out.println("=== Polymorphic speak() ===");
        for (Animal a : animals) {
            a.speak();

            
            if (a instanceof Dog) {
                Dog d = (Dog) a;
                d.fetch();
            }
        }
    }
}
