import java.util.Scanner;

abstract class Animal{
   abstract void speak();
}
class Dog extends Animal{
    @Override
    void speak(){
        System.out.println("The dog says 'woof' ");
    }
}
class Cat extends Animal{
    @Override
    void speak(){
        System.out.println("The cat says 'meow'");
    }
}

public class runtimepoly {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        Animal animal;
        System.out.print("Enter your choise 1.dog,2.cat: ");
        int choice= scanner.nextInt();
        if(choice==1){
             animal = new Dog();
             animal.speak();
        }
        else if(choice==2){
            animal = new Cat();
            animal.speak();
        }
    }
}
