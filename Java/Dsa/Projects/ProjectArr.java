import java.util.Scanner;
public class ProjectArr {
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        System.out.print("How many days temperatures: ");
        int numDays = scanner.nextInt();
        int[] temps = new int[numDays];
        int sum=0;
        for(int i=0;i<numDays;i++){
            System.out.print("Day "+(i+1)+"'s high temp: ");
            temps[i]=scanner.nextInt();
            sum+=temps[i];
        }
        double average = sum/numDays;

        int above=0;
        for(int i=0;i< temps.length;i++){
            if(temps[i]>average){
                above++;
            }
        }
        System.out.println();
        System.out.println("Average Temp = "+average);
        System.out.println(above+ " days above average");
        scanner.close();
    }
}
