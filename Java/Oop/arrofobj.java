class Car1{
    String model;
    String color;
    Car1(String a,String b){
        this.model=a;
        this.color=b;
    }
    void drive(){
        System.out.println("You drive the "+this.color);
    }

}

public class arrofobj {
    public static void main(String[] args){
        Car1 car1= new Car1("Nexon","black");
        Car1 car2= new Car1("Bolero","white");
        Car1 car3= new Car1("Toofan","silver");

        Car1[] cars ={car1,car2,car3};
        for(int i =0;i<cars.length;i++){
            cars[i].drive();
        }

    }
}
