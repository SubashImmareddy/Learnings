import java.util.Collections;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collection;
public class Arrlist1 {
    public static void main(String[] args){
        ArrayList<String> fruits = new ArrayList<>();

        fruits.add("Apple");
        fruits.add("Orange");
        fruits.add("Pinapple");
        fruits.add("Mango");

        fruits.remove(1);
        fruits.set(0,"grapes");


        System.out.println(fruits);
        System.out.println(fruits.size());

        Collections.sort(fruits);
    }
}
