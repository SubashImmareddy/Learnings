import java.util.InputMismatchException;
import java.util.Scanner;

public class exceptionhandl {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter a number: ");
            int num = scanner.nextInt();
            System.out.println(num);
        }
        catch(InputMismatchException e){
            System.out.println("This is not a number idiot!");

        }
        catch(Exception e){
            System.out.println("Soemthing went wrong!");
        }
        finally {
            System.out.println("Thanks!!");
            scanner.close();
        }
    }
}
