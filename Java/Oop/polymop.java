abstract class Vehicle1{
    abstract void go();
}
class Car1 extends Vehicle1{
    @Override
    void go(){
        System.out.println("The car is moving");
    }
}
class Bike1 extends Vehicle1{
    @Override
    void go(){
        System.out.println("The bike is moving");
    }
}
class Boat extends Vehicle1{
    @Override
    void go(){
        System.out.println("The boat is moving");
    }
}

public class polymop {
    public static void main(String[] args){
        Car1 car = new Car1();
        Bike1 bike=new Bike1();
        Boat boat=new Boat();

        Vehicle1[] vehicles={car,bike,boat};
        for(Vehicle1 vehicle:vehicles){
            vehicle.go();
        }

    }
}
//can aslo do to interface