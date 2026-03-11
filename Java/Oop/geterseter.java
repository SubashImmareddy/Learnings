class Car{
    private String model;
    private String color;
    private int price;

    Car(String a,String b,int c){
        this.model=a;
        this.color=b;
        this.price=c;
    }
    String getModel(){
        return this.model;
    }
    String getColor(){
        return this.color;
    }
    String getPrice(){

        return "INR"+this.price;
    }
    void setColor(String color){
        this.color=color;
    }
    void setPrice(int price){
        if(price<=0){
            System.out.println("price cant be zero");
        }
        else{
            this.price = price;
        }
    }
}


public class geterseter {
    public static void main(String[] args){
        Car car = new Car("Nexon","White",500000);
        car.setColor("blue");
        car.setPrice(0);
        System.out.println(car.getColor()+" "+car.getModel()+" "+car.getPrice());

    }
}
