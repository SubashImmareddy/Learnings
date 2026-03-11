class Animal1{
    void move(){
        System.out.println("The animal is Runnning");
    }
}
class Dogi extends Animal1{
}
class Cati extends Animal1{

}
class Fish extends Animal1{
    @Override
    void move(){
        System.out.println("This animal is swimming");
    }
}
public class methoverrid {
    public static void main(String[] args){
        Animal1 animal=new Animal1();
        Dogi dog=new Dogi();
        Cati cat=new Cati();
        Fish fish=new Fish();

        dog.move();
        cat.move();
        fish.move();

    }
}
