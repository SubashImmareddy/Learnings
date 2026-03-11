class Car1{
    String model;
    int year;
    Engine engine;

    Car1(String model,int year,String engineType){
        this.model=model;
        this.year=year;
        this.engine=new Engine(engineType);

    }

    void start(){
      engine.start();
        System.out.println("The "+this.model+" "+engine.type+" is running");
    }
}
class Engine{
    String type;
    Engine(String type){
        this.type=type;
    }
    void start(){
        System.out.println("You start the engine");

    }

        }

public class composition {
    public static void main(String[] args){
        Car1 car = new Car1("Nexon",2025,"V6");
        car.start();
    }
}
