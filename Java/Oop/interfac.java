interface Prey{
    void flee();
}
interface Predeator{
    void hunt();
}
class Rabit implements Prey{
    @Override
   public void flee(){
        System.out.println("rabit is running");
    }

}
class Hawk implements Predeator{
    @Override
    public void hunt(){
        System.out.println("hawk is hunting");

    }
}
class Fish1 implements Prey,Predeator {
    @Override
    public void flee() {
        System.out.println("fish is Swimming");
    }

    public void hunt() {
        System.out.println("fish is hunting");
    }
}

public class interfac {
    public static void main(String[] args){
        Fish1 fish = new Fish1();
        Hawk hawk=new Hawk();
        Rabit rabit=new Rabit();

        fish.flee();
        fish.hunt();
        rabit.flee();
        hawk.hunt();
    }
}
