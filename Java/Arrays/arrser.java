import java.util.Scanner;
public class arrser {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = {1, 2, 9, 5, 4, 6, 4};
        String[] fruits = {"Apple", "Tomato", "Orange"};
        int target1;
        String target2;
        boolean isFound1 = false;
        boolean isFound2 = false;

        System.out.print("Enter a number to search: ");
        target1 = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter a fruit to search: ");
        target2 = scanner.nextLine();

        for (int i = 0; i < numbers.length; i++) {
            if (target1 == numbers[i]) {
                System.out.println("The elemnt found at " + i);
                isFound1=true;
                break;
            }
        }
        for(int j =0;j< fruits.length;j++){
            if(fruits[j].equals(target2)){
                System.out.println("Elemnt found at index: "+ j);
                isFound2=true;
                break;
            }
        }
        if(!isFound1){
            System.out.println("Element not found in the array");
        }
        if(!isFound2){
            System.out.println("Element not found in the array");

        }
            scanner.close();

    }
}
