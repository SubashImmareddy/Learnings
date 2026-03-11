import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;

public class Arrlist {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        ArrayList<String> foods = new ArrayList<>();

        System.out.print("How many number of foods u want to store: ");
        int numoffood = scanner.nextInt();
        scanner.nextLine();

        for(int i =1;i<=numoffood;i++){
            System.out.print("Enter the "+i+" food: ");
            String food=scanner.nextLine();
            foods.add(food);
        }
    System.out.println(foods);



        scanner.close();
    }
}
