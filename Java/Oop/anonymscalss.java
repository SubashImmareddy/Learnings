class Dog{
    void speak(){
        System.out.println("The dog says 'woh woh");
    }
}
public class anonymscalss {
    public static void main(String[] args){
        Dog dog1 = new Dog();
        Dog dog2=new Dog(){
            @Override
            void speak(){
                System.out.println("The dog goes 'Bow Bow");
            }
        };
        dog1.speak();
        dog2.speak();
    }
}
