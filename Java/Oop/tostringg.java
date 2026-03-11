class Car{
    String make;
    String model;
    int year;
    String color;
    Car(String make,String model,int year,String color){
        this.make=make;
        this.model=model;
        this.year=year;
        this.color=color;
    }
    @Override
    public String toString(){
        return this.color+" "+this.year+" "+this.make+" "+this.model;
    }
}
public class tostringg {
    public static void main(String[] args){
        Car car=new Car("Audi","A3",2026,"black");
    System.out.println(car);

    }
}
