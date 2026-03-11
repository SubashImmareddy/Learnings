class Car{
    String make = "Tata";
    String model = "Nexon";
    int year = 2025;
    double price= 2000020.65;
    boolean isRunning=false;

    void start(){
        isRunning=true;
        System.out.println("Your car is Runnning");
    }
    void stop() {
        isRunning = false;
        System.out.println("Your car is stoped");
    }
    void drive(){
        System.out.println("Your driving the car "+model);

    }
    void brake(){
        System.out.println("Your not driving "+model);
    }
}
public class objec {
    public static void main(String[] args){
        Car car=new Car();
        car.drive();
        car.start();
        System.out.println(car.isRunning);
    }
}
