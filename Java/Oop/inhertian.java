// grandparent
class Organism {
    boolean isAlive;
    Organism() {
        isAlive = true;
    }
}

// child
class Plant extends Organism {
    void photosynthesis() {
        System.out.println("The plant is using sun to make food");
    }
}

// parent
class Animal extends Organism {

    void eat() {
        System.out.println("The animal is eating");
    }

    void move() {
        System.out.println("The animal moves");
    }
}

// child
class Dog extends Animal {
    int lives = 1;

    void speak() {
        System.out.println("The animal sounds 'Bow Bow'");
    }
}

// child
class Cat extends Animal {
    int lives = 9;

    void speak() {
        System.out.println("The animal sounds 'Meow Meow'");
    }
}

public class inhertian {
    public static void main(String[] args) {
        Dog dog = new Dog();
        Cat cat = new Cat();
        Plant plant = new Plant();

        System.out.println(dog.isAlive);
        System.out.println(cat.isAlive);

        plant.photosynthesis();
        dog.speak();
        cat.speak();
    }
}